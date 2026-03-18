# Cashback Engine

Небольшой backend-проект на Spring Boot 3 (Java 21) для учета покупок и кэшбэка.

## Что реализовано

- Сущности `Account` и `Transaction` со связью `ManyToOne`
- Сервис `FinanceService` с `@Transactional` для покупки и начисления кэшбэка
- Правила кэшбэка:
    - `FOOD` -> 5%
    - `CAFE` -> 10%
    - остальные -> 1%
- Проверка баланса с ошибкой `Недостаточно средств`
- Web-контроллер `FinanceController`
- Страница `index.html` на Thymeleaf + Bootstrap 5
- Таблица последних транзакций и форма создания покупки

## Технологии

- Java 21
- Spring Boot 3
- Spring Web
- Spring Data JPA
- PostgreSQL
- Lombok
- Thymeleaf + Bootstrap 5

## Как запустить

1. Создайте базу:

```sql
CREATE DATABASE finance_db;
```

2. В `src/main/resources/application.properties` задайте логин и пароль PostgreSQL.

3. Запустите проект:

```bash
mvn spring-boot:run
```

4. Откройте в браузере:

`http://localhost:8080`

## Тесты

```bash
mvn test
```

