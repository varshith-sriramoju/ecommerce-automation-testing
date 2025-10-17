pipeline {
  agent any
  stages {
    stage('Checkout') {
      steps { checkout(scm) }
    }
    stage('Build & Test') {
      steps {
        sh 'mvn clean test -Dbrowser=chrome'
      }
    }
    stage('Allure Report') {
      steps {
        // requires Allure CLI on Jenkins or use Allure plugin
        sh 'mvn allure:report'
      }
      post {
        always {
          archiveArtifacts artifacts: 'target/*.xml, target/screenshots/**', fingerprint: true
        }
      }
    }
  }
  post {
    always {
      junit 'target/surefire-reports/*.xml'
    }
  }
}
