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
        stage('Deploy') {
            steps { sh 'docker compose -p projets up -d' }
        }
    }
}
