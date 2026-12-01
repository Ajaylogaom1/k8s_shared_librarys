
def call(Map config = [:]) {

    def backendImage = config.backendImage
    def frontendImage = config.frontendImage
    def imageTag = config.imageTag

    withCredentials([usernamePassword(
        credentialsId: 'dockerhub-credentials',
        usernameVariable: 'DOCKER_USERNAME',
        passwordVariable: 'DOCKER_PASSWORD'
    )]) {

        sh """
            echo "\$DOCKER_PASSWORD" | docker login \
            -u "\$DOCKER_USERNAME" --password-stdin

            docker push ${backendImage}:${imageTag}
            docker push ${frontendImage}:${imageTag}

            docker logout
        """
    }
}
