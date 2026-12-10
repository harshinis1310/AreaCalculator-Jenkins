pipeline {
    agent any

    tools {
        jdk 'jdk17'
        maven 'maven3'
    }

    stages {

        stage('Checkout SCM') {
            steps {
                echo 'Starting pipeline'
            }
        }

        stage('Tool Install') {
            steps {
                echo 'JDK and Maven configured'
            }
        }

        stage('Git Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Validate') {
            steps {
                bat 'mvn validate'
            }
        }

        stage('Build and Test') {
            steps {
                bat 'mvn clean test package'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube') {
                     bat 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.0.0.4389:sonar -Dsonar.projectKey=AreaCalculator -Dsonar.projectName=AreaCalculator'

                }
            }
        }
    }

    post {
        success {
            echo 'Area Calculator Pipeline Successful!'
        }
        failure {
            echo 'Area Calculator Pipeline Failed!'
        }
    }
}
