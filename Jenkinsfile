pipeline {
    agent any

    tools {
        maven 'maven-jenkins'
    }

    stages {
        stage('Checkout del repositorio') {
            steps {
                checkout scm
            }
        }

        stage('Build del proyecto') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Análisis con SonarQube') {
            steps {
                // El nombre 'SonarLocal' debe ser exactamente el que pusiste en el Paso 2
                withSonarQubeEnv('SonarLocal') {
                    sh 'mvn sonar:sonar -Dsonar.projectKey=calculadora-sonar -Dsonar.projectName=Calculadora'
                }
            }
        }

        stage('Validación del Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }
    }
}