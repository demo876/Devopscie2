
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
                withCredentials([string(credentialsId: 'sonar-token', variable: 'SONAR_TOKEN')]) {
                    bat 'mvn sonar:sonar -Dsonar.token=%SONAR_TOKEN%'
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
