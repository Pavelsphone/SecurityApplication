Описание структуры
1. Корневой класс
   SecurityApplication.java — точка входа.
2. Конфигурация
   SecurityConfig.java — настройка аутентификации и авторизации (Spring Security).
3. Контроллеры
   AuthController.java — регистрация и логин.
   BookController.java — доступ к общим страницам (например, список книг).
   AdminController.java — управление книгами (только для LIBRARIAN).
4. Модели
   User.java — пользователь.
   Book.java — книга.
   Role.java — enum: READER, LIBRARIAN.
5. Репозитории
   UserRepository.java — работа с пользователями.
   BookRepository.java — работа с книгами.
6. Сервисы
   UserService.java — регистрация, сохранение пользователей.
   BookService.java — логика работы с книгами.
   UserDetailsServiceImpl.java — загрузка пользователя для Spring Security.
7. Payload (DTO)
   SignupRequest.java — данные для регистрации.
   MessageResponse.java — ответ сервера.
8. Ресурсы
   application.properties — настройки БД, безопасности и т.д.
   templates/ — HTML-шаблоны (Thymeleaf).
   static/css/ — стили.
9. Тесты
   SecurityApplicationTests.java — базовый тест.
10. Конфигурационные файлы
    pom.xml — зависимости Maven.
    README.md — описание проекта.