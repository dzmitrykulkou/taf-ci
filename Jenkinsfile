pipeline {
    agent none

    stages {
        stage('Run Auto-tests') {
            agent {
                docker {
                    // Используем официальный образ Gradle 9 с поддержкой Java 21 и ARM64
                    image 'gradle:9.0.0-jdk21'
                    args '-v /tmp/jenkins/.gradle:/home/gradle/.gradle'
                }
            }
            steps {
                echo 'Запуск автотестов на Java 21 и Gradle 9...'
                sh 'chmod +x ./gradlew'
                sh './gradlew test --continue'
            }
            post {
                always {
                    echo 'Сбор результатов тестирования...'
                    junit '**/build/test-results/test/*.xml'
                }
            }
        }
    }
}
