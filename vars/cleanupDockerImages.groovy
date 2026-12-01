
def call(Map config = [:]) {

    def backendImage = config.backendImage
    def frontendImage = config.frontendImage
    def imageTag = config.imageTag

    sh """
        echo "Cleaning old backend images..."

        docker images ${backendImage} \
        --format "{{.Tag}}" |
        grep -v "^${imageTag}\$" |
        xargs -r -I {} docker rmi ${backendImage}:{}

        echo "Cleaning old frontend images..."

        docker images ${frontendImage} \
        --format "{{.Tag}}" |
        grep -v "^${imageTag}\$" |
        xargs -r -I {} docker rmi ${frontendImage}:{}

        echo "Docker cleanup completed!"
    """
}
