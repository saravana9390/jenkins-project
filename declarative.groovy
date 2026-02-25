pipeline {
    agent any
    stages {
        stage('bulid') {
            steps {
               echo 'buliding'
            }
        }
        stage('testing') {
              steps {
                 echo 'testing'
            }
        }
        stage('deployin') {
             steps {
                echo 'deploying' 
            }
        }
    }
}
