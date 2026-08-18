pipeline {
    agent any
    stages {
        stage('Compile') {
            steps {
                sh 'javac HelloWorld.java'
            }
        }
        stage('Run Addition') {
            steps {

                sh 'java HelloWorld 20 30'
            }
        }
    }
}
