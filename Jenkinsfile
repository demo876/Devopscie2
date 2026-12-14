
pipeline {
    agent any

    stages {
        stage('Build and Test') {
            steps {
                bat 'mvn clean verify'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube-Local') {
                    withCredentials([string(
                        credentialsId: 'sonar-token-devopscie2',
                        variable: 'SONAR_TOKEN'
                    )]) {
                        bat '''
                            mvn -B sonar:sonar ^
                            -Dsonar.projectKey=Devopscie2-Project ^
                            -Dsonar.projectName=Devopscie2 ^
                            -Dsonar.token=%SONAR_TOKEN%
                        '''
                    }
                }
            }
        }
    }

    post {
        success {
            echo 'Build, tests, and SonarQube analysis completed.'
        }
        failure {
            echo 'Pipeline failed. Check the console output.'
        }
    }
}
