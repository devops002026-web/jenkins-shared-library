def call() {

    stage('Test') {
        echo 'Running tests...'
        echo "imploeted sonarcub steps"
        sh 'mvn test'
    }
}
