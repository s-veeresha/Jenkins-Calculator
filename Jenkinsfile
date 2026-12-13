
pipeline {
    agent any

    tools {
        jdk 'JDK25'
        maven 'Maven3'
    }

    stages {

        stage('Git Checkout') {
            steps {
                echo 'Downloading source code from GitHub'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Building Java project'
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Running JUnit test cases'
                bat 'mvn test'
            }
        }

        stage('Package') {
            steps {
                echo 'Creating JAR file'
                bat 'mvn package'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'Analyzing code quality'
                withSonarQubeEnv('SonarQube') {
                    bat 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.0.0.4389:sonar -Dsonar.projectKey=Jenkins-Calculator'
                }
            }
        }

        stage('Check Docker Access') {
            steps {
                echo 'Checking Docker installation and connection'
                bat '''
                    "C:/Users/sveer/AppData/Local/Programs/DockerDesktop/resources/bin/docker.exe" --version
                    if errorlevel 1 exit /b 1

                    "C:/Users/sveer/AppData/Local/Programs/DockerDesktop/resources/bin/docker.exe" info
                    if errorlevel 1 exit /b 1
                '''
            }
        }

        stage('Docker Build and Push') {
            steps {
                echo 'Building and pushing Docker image'

                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub-credentials',
                        usernameVariable: 'veeresha22',
                        passwordVariable: 'dckr_pat_IchGfVR-8Jh-Dgq7cuJePCG5tJA'
                    )
                ]) {
                    bat '''
                        echo %DOCKERHUB_TOKEN% | "C:/Users/sveer/AppData/Local/Programs/DockerDesktop/resources/bin/docker.exe" login -u %DOCKERHUB_USER% --password-stdin
                        if errorlevel 1 exit /b 1

                        "C:/Users/sveer/AppData/Local/Programs/DockerDesktop/resources/bin/docker.exe" build -t %DOCKERHUB_USER%/jenkins-calculator:%BUILD_NUMBER% .
                        if errorlevel 1 exit /b 1

                        "C:/Users/sveer/AppData/Local/Programs/DockerDesktop/resources/bin/docker.exe" tag %DOCKERHUB_USER%/jenkins-calculator:%BUILD_NUMBER% %DOCKERHUB_USER%/jenkins-calculator:latest
                        if errorlevel 1 exit /b 1

                        "C:/Users/sveer/AppData/Local/Programs/DockerDesktop/resources/bin/docker.exe" push %DOCKERHUB_USER%/jenkins-calculator:%BUILD_NUMBER%
                        if errorlevel 1 exit /b 1

                        "C:/Users/sveer/AppData/Local/Programs/DockerDesktop/resources/bin/docker.exe" push %DOCKERHUB_USER%/jenkins-calculator:latest
                        if errorlevel 1 exit /b 1

                        "C:/Users/sveer/AppData/Local/Programs/DockerDesktop/resources/bin/docker.exe" logout
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Pipeline, SonarQube analysis and Docker publishing completed!'
        }
        failure {
            echo 'Pipeline execution failed!'
        }
    }
}
