<<<<<<< HEAD

=======
>>>>>>> a65d871fadae49dfdbe39e7572c7891fcdf93437
pipeline {
    agent any

    tools {
        jdk 'jdk17'
        maven 'maven3'
    }

    stages {

<<<<<<< HEAD
        stage('Git Checkout') {
            steps {
                echo 'Checking out Perimeter Calculator project'
=======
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
>>>>>>> a65d871fadae49dfdbe39e7572c7891fcdf93437
                checkout scm
            }
        }

        stage('Validate') {
            steps {
<<<<<<< HEAD
                echo 'Validating Maven project'
=======
>>>>>>> a65d871fadae49dfdbe39e7572c7891fcdf93437
                bat 'mvn validate'
            }
        }

        stage('Build and Test') {
            steps {
<<<<<<< HEAD
                echo 'Building project and running JUnit tests'
=======
>>>>>>> a65d871fadae49dfdbe39e7572c7891fcdf93437
                bat 'mvn clean test package'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube') {
<<<<<<< HEAD
                    bat 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:3.11.0.3922:sonar -Dsonar.projectKey=AreaCalculator'
=======
                     bat 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.0.0.4389:sonar -Dsonar.projectKey=AreaCalculator -Dsonar.projectName=AreaCalculator'

>>>>>>> a65d871fadae49dfdbe39e7572c7891fcdf93437
                }
            }
        }
    }

    post {
<<<<<<< HEAD
        always {
            junit '**/target/surefire-reports/*.xml'
        }

        success {
            echo 'Perimeter Calculator Pipeline Successful!'
        }

        failure {
            echo 'Perimeter Calculator Pipeline Failed!'
=======
        success {
            echo 'Area Calculator Pipeline Successful!'
        }
        failure {
            echo 'Area Calculator Pipeline Failed!'
>>>>>>> a65d871fadae49dfdbe39e7572c7891fcdf93437
        }
    }
}
