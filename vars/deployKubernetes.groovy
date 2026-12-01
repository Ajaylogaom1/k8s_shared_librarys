
def call(Map config = [:]) {

    def backendImage = config.backendImage
    def frontendImage = config.frontendImage
    def imageTag = config.imageTag

    sh '''
        echo "=== Creating namespaces ==="

        kubectl apply -f k8s/backend/namespace.yml
        kubectl apply -f k8s/frontend/namespace.yml
        kubectl apply -f k8s/mysql/namespace.yml

        echo "=== Deploying MySQL ==="

        kubectl apply -f k8s/mysql/stateful.yml
        kubectl apply -f k8s/mysql/service.yml
        kubectl apply -f k8s/mysql/configMap.yml
        kubectl apply -f k8s/mysql/secret.yml
        kubectl apply -f k8s/mysql/persistentVolume.yml
        kubectl apply -f k8s/mysql/persistentVolumeClaim.yml

        echo "=== Deploying Backend ==="

        kubectl apply -f k8s/backend/deployment.yml
        kubectl apply -f k8s/backend/service.yml
        kubectl apply -f k8s/backend/configMap.yml
        kubectl apply -f k8s/backend/secret.yml
        kubectl apply -f k8s/backend/hpa.yml

        echo "=== Deploying Frontend ==="

        kubectl apply -f k8s/frontend/deployment.yml
        kubectl apply -f k8s/frontend/service.yml
        kubectl apply -f k8s/frontend/configMap.yml
        kubectl apply -f k8s/frontend/hpa.yml
    '''

    sh """
        kubectl set image deployment/backend-deployment \
        backend=${backendImage}:${imageTag} -n backend

        kubectl set image deployment/frontend-deploymet \
        nginx=${frontendImage}:${imageTag} -n frontend

        echo "Checking Backend rollout..."

        kubectl rollout status deployment/backend-deployment \
        -n backend --timeout=180s

        echo "Checking Frontend rollout..."

        kubectl rollout status deployment/frontend-deploymet \
        -n frontend --timeout=180s

        kubectl get pods -n backend
        kubectl get pods -n frontend
    """

    echo "Kubernetes deployment completed!"
}
