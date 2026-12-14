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
                // Configure SONAR_TOKEN as a protected Jenkins environment variable
                // before running this stage. Never commit the token to Git.
                bat 'mvn sonar:sonar -Dsonar.token=%SONAR_TOKEN%'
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
