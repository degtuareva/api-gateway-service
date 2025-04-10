# api-gateway-service

## Swagger

http://localhost:9080/api/doc/swagger-ui/index.html#/

## Задачи по технологиям

- SpringCore
- FeignClient
- Swagger
- Profiles

## Ограничения по ролям

### auth-service (доступен всем)

- POST Создать учетную запись
- POST Войти в систему
- POST Проверить жизнеспособность токена

### user-service

- GET Поиск пользователя по id (USER, ADMIN)
- GET Поиск пользователя по логину (USER, ADMIN)
- GET Проверка существования по id (USER, ADMIN)
- GET Проверка существования по логину (USER, ADMIN)
- GET Вывод всех пользователей с фильтром по адресным данным (USER, ADMIN)
- GET Вывод адресов привязанных к пользователю по его id (USER, ADMIN)
- POST Создание нового пользователя (USER)
- POST Привязка нового адреса к пользователю (USER)
- DELETE Удаление адреса (USER)
- DELETE Удаление пользователя (USER, ADMIN)

### product-service

- GET Поиск категории по id (USER, ADMIN, MANAGER)
- GET Получение всех категорий с фильтрацией по имени (USER, ADMIN, MANAGER)
- POST Создание новой категории (MANAGER)
- PUT Обновление категории (MANAGER)
- DELETE Удаление категории по id (ADMIN, MANAGER)

- GET Поиск товара по id (USER, ADMIN, MANAGER)
- GET Получение всех категорий товара (USER, ADMIN, MANAGER)
- GET Получение всех товаров с фильтрацией (USER, ADMIN, MANAGER)
- POST Создание нового товара (MANAGER)
- POST Прикрепление категории товару (MANAGER)
- PUT Обновление товара (MANAGER)
- PUT Обновление картинки товара (MANAGER)
- PUT Изменение количества товара на складе (MANAGER)
- DELETE Открепление категории от товара (ADMIN, MANAGER)
- DELETE Удаление товара по id (ADMIN, MANAGER)

### order-service

- GET Поиск заказа по id (USER)
- GET Получение всех заказов по id пользователя (USER)
- GET Получение всех заказов с фильтрацией по статусу и пагинацией (MANAGER)
- POST Создание нового заказа (USER)
- PUT Обновление статуса заказа (USER, MANAGER)
- PUT Отмена заказа по id (USER, MANAGER)

### Материал для работы

https://docs.spring.io/spring-cloud-gateway/reference/spring-cloud-gateway-server-mvc/starter.html
https://www.baeldung.com/spring-cloud-gateway-integrate-openapi