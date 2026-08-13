pipeline {
    agent any

    tools {
        jdk   'jdk-25'
        maven 'maven-3.9'
    }

    environment {
        APP_NAME        = 'ebank'
        DOCKER_REGISTRY = 'registry.aninf.ga'
        IMAGE_NAME      = "${DOCKER_REGISTRY}/${APP_NAME}"
        IMAGE_TAG       = "${env.BUILD_NUMBER}"
        REGISTRY_CRED   = 'aninf-docker-registry'
        SONAR_ENV       = 'sonarqube-aninf'
    }

    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '10'))
        timeout(time: 30, unit: 'MINUTES')
        disableConcurrentBuilds()
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh 'mvn -B -ntp clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn -B -ntp test'
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                sh 'mvn -B -ntp package -DskipTests'
            }
            post {
                success {
                    archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
                }
            }
        }

        stage('Code Quality (SonarQube)') {
            when {
                anyOf {
                    branch 'main'
                    branch 'develop'
                }
            }
            steps {
                withSonarQubeEnv("${SONAR_ENV}") {
                    sh 'mvn -B -ntp sonar:sonar -Dsonar.projectKey=${APP_NAME}'
                }
            }
        }

        stage('Quality Gate') {
            when {
                anyOf {
                    branch 'main'
                    branch 'develop'
                }
            }
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Docker Build & Push') {
            when {
                branch 'main'
            }
            steps {
                script {
                    def image = docker.build("${IMAGE_NAME}:${IMAGE_TAG}")
                    docker.withRegistry("https://${DOCKER_REGISTRY}", "${REGISTRY_CRED}") {
                        image.push("${IMAGE_TAG}")
                        image.push('latest')
                    }
                }
            }
        }

        stage('Deploy') {
            when {
                branch 'main'
            }
            steps {
                echo "Déploiement de ${IMAGE_NAME}:${IMAGE_TAG}"
            }
        }
    }

    post {
        success {
            echo "Build ${env.BUILD_NUMBER} réussi pour ${APP_NAME}."
        }
        failure {
            echo "Build ${env.BUILD_NUMBER} en échec pour ${APP_NAME}."
        }
        always {
            cleanWs()
        }
    }
}