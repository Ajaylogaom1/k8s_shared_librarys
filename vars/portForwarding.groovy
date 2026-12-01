
def call() {

    sh '''
        echo "=== Applying Ingress ==="

        kubectl apply -f k8s/ingress/ingress.yml

        echo "=== Starting Port Forwarding ==="

        JENKINS_NODE_COOKIE=dontKillMe nohup kubectl port-forward \
        -n ingress-nginx \
        svc/ingress-nginx-controller \
        8081:80 \
        --address 0.0.0.0 \
        > port-forward.log 2>&1 < /dev/null &

        sleep 5

        echo "Port forwarding started"
    '''
}
