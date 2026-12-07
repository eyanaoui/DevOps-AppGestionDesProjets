pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Build Backend Image') {
            steps { sh 'docker build -t projets-backend:1.0 ./backend' }
        }
        stage('Build Frontend Image') {
            steps { sh 'docker build -t projets-frontend:1.0 ./frontend' }
        }
        stage('Push to Docker Hub') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub', usernameVariable: 'DH_USER', passwordVariable: 'DH_TOKEN')]) {
                    sh '''
                        echo "$DH_TOKEN" | docker login -u "$DH_USER" --password-stdin
                        docker tag projets-backend:1.0 $DH_USER/projets-backend:1.0
                        docker tag projets-frontend:1.0 $DH_USER/projets-frontend:1.0
                        docker push $DH_USER/projets-backend:1.0
                        docker push $DH_USER/projets-frontend:1.0
                        docker logout
                    '''
                }
            }
        }
        stage('Deploy') {
            steps { sh 'docker compose -p projets up -d' }
        }
    }
}
