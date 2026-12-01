
def call(Map config = [:]) {

    def backendImage = config.backendImage
    def frontendImage = config.frontendImage
    def imageTag = config.imageTag

    stage('Backend Build') {
        sh """
            docker build \
            -t ${backendImage}:${imageTag} \
            -f dockerfile .
        """
    }

    stage('Frontend Build') {
        sh """
            docker build \
            -t ${frontendImage}:${imageTag} \
            -f nginx/dockerfile nginx/
        """
    }
}
