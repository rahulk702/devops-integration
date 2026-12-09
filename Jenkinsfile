pipeline {
    agent any
    tools{
        maven 'maven-3.9.11'
    }
    stages{
        stage('Build Maven'){
            steps{
                checkout([$class: 'GitSCM',
                branches: [[name: '*/main']],
                userRemoteConfigs: [[url: 'https://github.com/rahulk702/devops-integration']]])
                bat 'mvn clean install'
            }
        }
        stage('Build docker image'){
            steps{
                script{
                    bat 'docker build -t rahulk702/devops-integration .'
                }
            }
        }
        stage('Push image to Hub'){
            steps{
                script{
                   withCredentials([usernamePassword(credentialsId: 'docker-hub-creds', passwordVariable: 'DOCKER_PASS', usernameVariable: 'DOCKER_USER')]) {
                   bat 'docker login -u %DOCKER_USER% -p %DOCKER_PASS%'
                   }
                   bat 'docker push rahulk702/devops-integration'
                }
            }
        }
    }
}