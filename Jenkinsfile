pipeline {
    agent any

    tools {
        jdk 'jdk25'
        maven 'maven3'
    }
    stages {

        stage('Git Checkout') {
            steps {
                echo 'Getting project from GitHub'
                checkout scm
            }
        }

        stage('Validate') {
            steps {
                echo 'Validating Maven project'
                bat 'mvn validate'
            }
        }

        stage('Build and Test') {
            steps {
                echo 'Building and testing Area Calculator'
                bat 'mvn clean package'
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }
    }

    post {
        success {
            echo 'Area Calculator Pipeline Successful!'
        }
        failure {
            echo 'Pipeline Failed!'
        }
    }
}
