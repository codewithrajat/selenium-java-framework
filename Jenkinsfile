pipeline {
    agent any

    tools {
        jdk 'jdk-17'
        maven 'maven-3.9'
    }

    parameters {
        string(name: 'BASE_URL', defaultValue: 'https://the-internet.herokuapp.com',
               description: 'Application URL to run the suite against')
        choice(name: 'SUITE', choices: ['testng.xml', 'testng-smoke.xml'],
               description: 'TestNG suite to execute')
    }

    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '20'))
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Build') {
            steps {
                sh 'mvn -B clean test-compile'
            }
        }
        stage('UI Tests') {
            steps {
                sh "mvn -B test -DbaseUrl=${params.BASE_URL} -Dsuite=${params.SUITE} -Dheadless=true"
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
            archiveArtifacts artifacts: 'target/surefire-reports/**', allowEmptyArchive: true
        }
    }
}
