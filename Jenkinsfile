pipeline {
    agent {
        docker {
            // Используем официальный образ Gradle с Java 21
            image 'gradle:8.6.0-jdk21-alpine'
            // Кэшируем зависимости Gradle на хосте
            args '-v /tmp/jenkins/.gradle:/home/gradle/.gradle'
        }
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Получение кода из Git...'
            }
        }

        stage('Run Auto-tests') {
            steps {
                echo 'Запуск автотестов на Java 21...'
                // Даем права на исполнение градл-врапперу и запускаем тесты
                sh 'chmod +x ./gradlew'
                sh './gradlew test --continue'
            }
        }
    }

    post {
        always {
            echo 'Сбор результатов тестирования...'
            junit '**/build/test-results/test/*.xml'
        }
    }
}
