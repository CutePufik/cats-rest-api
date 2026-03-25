# REST-сервис “rest” (Out cats API)

Это Spring Boot REST-приложение, ориентированное на работу с сущностью “кот” и демонстрацию типовых компонентов бэкенда: контроллеров, доступа к данным через JPA, миграций через Liquibase, OpenAPI/Swagger и отправки email.

## Стек технологий

- Java 17
- Spring Boot 3.1.x
- Spring Web (REST API)
- Spring Data JPA / Hibernate
- PostgreSQL (основная БД; для тестов используется H2)
- Liquibase (миграции БД)
- Spring Mail (отправка email через SMTP)
- springdoc-openapi (генерация OpenAPI и Swagger UI)
- Lombok (упрощение моделей/DTO)
- Maven (сборка проекта)
- Docker-артефакты (Dockerfile и docker-compose) присутствуют в репозитории

## Основные возможности приложения

### Работа с котами (CRUD)

В проекте реализован REST-контроллер `MainController`, который предоставляет CRUD-операции для сущности `Cat`.

- `POST /api/add`
  - Тело: `CatDTO` (`name`, `age`, `weight`)
  - Действие: создаёт сущность `Cat` и сохраняет её в БД
- `GET /api/all`
  - Действие: возвращает список всех котов из репозитория
- `GET /api?id=...`
  - Действие: возвращает кота по `id`
- `DELETE /api?id=...`
  - Действие: удаляет кота по `id`
- `PUT /api`
  - Тело: `Cat` (включая `id`)
  - Действие: если запись не существует — возвращает строку `No such row`, иначе сохраняет обновлённую сущность

### Отправка email

Контроллер содержит эндпоинт `GET /hello?id=...`, который:

- находит кота по `id` в базе
- формирует текст письма на основе имени кота
- отправляет email через сервис `MailSenderService`

`MailSenderService` использует `JavaMailSender` и отправку через SMTP с параметрами, заданными в конфигурации приложения (в `application.properties` / `application-secrets.properties`).

### OpenAPI / Swagger

Swagger/OpenAPI настраивается через `SwaggerConfig` и springdoc-openapi. В контроллере используются аннотации OpenAPI (`@Tag`, `@Operation`) для описания эндпоинтов и метаданных.

## Хранение данных и миграции

### JPA-модель “Cat”

Сущность `Cat`:

- таблица: `cats`
- поля: `id` (генерация через `IDENTITY`), `name` (уникальный), `age`, `weight`
- используется `CatRepository`, расширяющий `JpaRepository<Cat, Integer>`

Маппинг на JSON обеспечивается стандартными Jackson аннотациями (например, `@JsonProperty`).

### Liquibase-манифесты

В `src/main/resources/db/changelog` подключается `master.yaml`, который включает:

- `db.changelog-1.yaml` (создание таблицы `pig`)
- `db.changelog-2.yaml` (вставка тестовых данных в `pig`)

Таким образом, Liquibase в проекте используется для демонстрации миграций/схемы, отдельной от основной JPA-сущности `Cat`.

## Заготовки для интеграций (не включены в текущей сборке)

В коде присутствуют закомментированные заготовки для:

- OAuth2 Resource Server / Keycloak и преобразования ролей из JWT (`SecurityConfig`, `AuthoritiesConverter`, `AuthController`)
- Kafka-продакшена (конфигурация Kafka и отправка сообщений)

Они не активны в текущем состоянии, но отражают задуманный в проекте расширяемый функционал.

## Тесты

В проекте есть базовые тесты:

- `RestApplicationTests` — проверка загрузки контекста
- `ControllerTest` — тест эндпоинта `POST /api/add` через `MockMvc`
- `MainControllerTest` — юнит-тест логики `changeCat` с моками репозитория (`Mockito`)

