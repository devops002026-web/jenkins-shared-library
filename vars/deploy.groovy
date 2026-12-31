def call() {

  stage("Deploy to JFrog") {
            steps {
                configFileProvider([
                    configFile(
                        fileId: '72e86e8a-151b-49eb-8438-cd41a1e4d646',
                        variable: "MYSETTINGS"
                    )
                ]) {
                    sh 'mvn deploy -s "$MYSETTINGS"'
                }
            }
        }
}
