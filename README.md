# mipt-java
=======
# REST-сервис: PUT/GET в памяти (HashMap)

Необходимо создать REST-сервис, реализующий два эндпоинта:
- `POST` — для добавления записи в хранилище
- `GET` — для получения значения по заданному ключу

Реализовать можно на любом языке. Рекомендуется использовать **Java/Kotlin** со **Spring MVC (Spring Boot MVC)**.  
Для хранения записей следует использовать **HashMap**.

## Эндпоинты

### POST `/put`
Принимает ключ и значение через URL-параметры для сохранения в `map`.

**Пример запроса:**
`/put?key=имя&value=значение`

---

### GET `/get`
Принимает значение ключа через URL-параметр и возвращает соответствующее значение из `map`.

**Пример запроса:**
`/get?key=имя`

## Тестирование

Проверьте работу сервиса с помощью **Postman**, **cURL** или аналогичных инструментов, убедившись, что:
- `PUT`-запрос корректно сохраняет данные
- `GET`-запрос по заданному ключу возвращает соответствующее значение

## Полезные ресурсы

- [Building a RESTful Web Service (Spring)](https://spring.io/guides/gs/rest-service/)
- [Как работать с cURL: синтаксис и основные команды (Skillbox)](https://skillbox.ru/media/code/kak-rabotat-s-curl-sintaksis-i-osnovnye-komandy/)
- [REST API для приложения со Spring Boot, Kotlin и Gradle (Medium)](https://medium.com/nuances-of-programming/rest-api-%D0%B4%D0%BB%D1%8F-%D0%BF%D1%80%D0%B8%D0%BB%D0%BE%D0%B6%D0%B5%D0%BD%D0%B8%D1%8F-%D1%81%D0%BE-spring-boot-kotlin-%D0%B8-gradle-3fed3b56e710)

