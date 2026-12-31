def call() {

    stage("Build and Test") {
            steps {
                sh "mvn clean install"
            }
        }
}
