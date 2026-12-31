def call() {

    stage("Checkout") {
            steps {
                checkout([
                    $class: "GitSCM",
                    branches: [[name: "*/main"]],
                    userRemoteConfigs: [[
                        url: "https://github.com/devops002026-web/SampleWebApplication.git",
                        credentialsId: "github_token"
                    ]]
                ])
            }
        }
}
