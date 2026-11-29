pipeline {
    agent any
    tools {
        maven 'maven3'
    }

    // the push stage is off unless someone ticks PUSH_IMAGE
    parameters {
        booleanParam(name: 'PUSH_IMAGE', defaultValue: false,
                description: 'Push the Docker image to Docker Hub')
    }

    // DOCKERHUB_REPO is set per Jenkins under
    // Manage Jenkins > System > Global properties > Environment variables
    environment {
        DB_URL = 'jdbc:mariadb://127.0.0.1:3306/flashcard_app'
        DB_ACCOUNT = credentials('flashcard-db')
        DB_USER = "${DB_ACCOUNT_USR}"
        DB_PASSWORD = "${DB_ACCOUNT_PSW}"
        SONARQUBE_SERVER = 'SonarQubeServer'
    }

    triggers {
        pollSCM('H/20 * * * *')
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/Sourini/G3-OTP-Project'
            }
        }
        stage('Build') {
            steps {
                bat 'mvn clean install'
            }
        }
        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }
        stage('Code Coverage') {
            steps {
                bat 'mvn jacoco:report'
            }
        }
        stage('Publish Test Results') {
            steps {
                junit '**/target/surefire-reports/*.xml'
            }
        }
        stage('Publish Coverage Report') {
            steps {
                jacoco()

                publishHTML(target: [
                        reportDir: 'target/site/jacoco',
                        reportFiles: 'index.html',
                        reportName: 'JaCoCo HTML Report',
                        keepAll: true,
                        alwaysLinkToLastBuild: true,
                        allowMissing: false
                ])
            }
        }

        stage('Build Docker Image') {
            steps {
                script {
                    if (!env.DOCKERHUB_REPO) {
                        error('DOCKERHUB_REPO is not set. Add it under Manage Jenkins > System > Global properties > Environment variables.')
                    }
                    docker.build("${env.DOCKERHUB_REPO}:${env.BUILD_NUMBER}")
                }
            }
        }

        stage('Push Docker Image to Docker Hub') {
            when { expression { params.PUSH_IMAGE } }
            steps {
                script {
                    docker.withRegistry(
                            'https://index.docker.io/v1/',
                            'dockerhub'
                    ) {
                        def image = docker.image(
                                "${env.DOCKERHUB_REPO}:${env.BUILD_NUMBER}"
                        )

                        image.push()
                        image.push('latest')
                    }
                }
            }
        }

        // Credential ID must be a Secret text credential in Jenkins.
        stage('SonarQube Analysis') {
            steps {
                catchError(buildResult: 'SUCCESS', stageResult: 'FAILURE') {
                    withCredentials([string(credentialsId: 'sqtoken', variable: 'SONAR_TOKEN')]) {
                        withSonarQubeEnv("${env.SONARQUBE_SERVER}") {
                            bat 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.0.0.4389:sonar -Dsonar.projectKey=simply-flashcards "-Dsonar.projectName=Simply Flashcards" -Dsonar.host.url=http://localhost:9000 -Dsonar.token=%SONAR_TOKEN%'
                        }
                    }
                }
            }
        }
    }
}