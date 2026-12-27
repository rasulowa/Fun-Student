# Fun Student 🎓

Веб-приложение для управления студентами и пользователями (учебный проект).
Проект включает в себя полноценный бэкенд на Spring Boot и фронтенд, размещенный в статических ресурсах.

## 🛠 Технологический стек:

* **Backend:** Java 21, Spring Boot 4.0.8, Spring Security (JWT), Spring Data JPA, Hibernate.
* **Frontend:** HTML5, CSS3, Vanilla JavaScript.
* **База данных:** PostgreSQL (Docker) / H2 (локально, в памяти).
* **Миграции:** Flyway (`src/main/resources/db/migration`).
* **Логирование:** SLF4J + Logback (`logback-spring.xml`).
* **Docker:** Dockerfile + docker-compose.
* **Сборка:** Maven (с использованием Maven Wrapper).
* **Библиотеки:** Lombok, JJWT.

## 🚀 Как запустить проект локально

Так как проект использует встроенную базу данных H2, вам **не нужно** ничего дополнительно устанавливать или настраивать. База данных создается в оперативной памяти при каждом запуске.


### 1. Клонируйте репозиторий::

git clone https://github.com/rasulowa/Fun-Student.git


### 2. Перейдите в папку с проектом:

cd Fun-Student


### 3. Запустите проект с помощью Maven Wrapper:

Для Windows (Git Bash / CMD):

./mvnw.cmd spring-boot:run



Для Linux / macOS:

./mvnw spring-boot:run


### 4. После появления надписи Started StudentApplication... в консоли, откройте браузер и перейдите по адресу:

http://localhost:8080



## 🐳 Запуск в Docker (PostgreSQL + миграции)

```bash
cp .env.example .env     # опционально, иначе используются значения по умолчанию
docker compose up --build
```

Приложение: http://localhost:8080. При старте Flyway сам применяет миграции к пустой базе.
Логи: `docker compose logs -f app`, файлы — в volume `applogs` (`/app/logs`).
Остановить: `docker compose down` (добавьте `-v`, чтобы удалить данные БД).

## 📘 Swagger

После запуска откройте http://localhost:8080/swagger-ui.html.

1. Выполните `POST /api/v1/auth/login`.
2. Скопируйте `token` из ответа.
3. Нажмите **Authorize** и вставьте его (без слова `Bearer`).

Описание API в JSON: http://localhost:8080/v3/api-docs.

## 🗄 Миграции

Файлы лежат в `src/main/resources/db/migration` и называются `V<версия>__<описание>.sql`.
Применённые миграции **нельзя править** — для изменений схемы создавайте новый файл (`V3__...sql`).
Hibernate схему не меняет (`ddl-auto: none`).


## 📝 Логирование

SLF4J + Logback, настройки в `src/main/resources/logback-spring.xml` и `logging.level.*` в `application.yml`.

* Формат строки: `дата уровень [поток] [requestId] класс - сообщение`.
* `RequestLoggingFilter` пишет по строке на каждый запрос к `/api/**` (метод, адрес, статус, время) и добавляет заголовок `X-Request-Id`; тот же `requestId` попадает во все логи этого запроса.
* Логируются: вход (успешный и неудачный), отклонённый JWT, создание/изменение/удаление студентов и пользователей, ошибки «не найдено», применение миграций Flyway.
* Пароли, токены и тела запросов в лог не попадают.
* Локально — вывод в консоль; в Docker (профиль `docker`) — консоль и файл `/app/logs/student.log` с ротацией (10 МБ, 14 дней, всего до 500 МБ).
* Уровни: локально `com.example.student: DEBUG`, в Docker — `INFO`.
