# Сайт Знайомств — Spring Boot

Курсовий проєкт: Сайт знайомств на платформі Java Spring Boot.

## Стек технологій

| Шар | Технологія |
|-----|-----------|
| Backend | Java 17, Spring Boot 3.2 |
| Security | Spring Security (BCrypt) |
| ORM | Spring Data JPA + Hibernate |
| База даних | H2 (in-memory, для розробки) |
| Шаблони | Thymeleaf + Thymeleaf Security |
| Валідація | Jakarta Validation |
| CSS/JS | Vanilla CSS + JS |
| Збірка | Maven |

---

## Структура проєкту

```
src/main/java/com/dating/
├── DatingSiteApplication.java       ← Точка входу
├── model/
│   ├── User.java                    ← Сутність користувача
│   ├── Profile.java                 ← Анкета (відкрита + закрита інформація)
│   └── Invitation.java              ← Запрошення
├── repository/
│   ├── UserRepository.java
│   ├── ProfileRepository.java       ← JPQL пошук за ключовими словами
│   └── InvitationRepository.java
├── service/
│   ├── UserService.java
│   ├── ProfileService.java
│   └── InvitationService.java
├── controller/
│   ├── AuthController.java          ← Реєстрація / вхід
│   ├── ProfileController.java       ← CRUD анкет, пошук
│   ├── InvitationController.java    ← Надсилання / відповідь
│   └── HomeController.java
├── dto/
│   ├── RegisterDto.java
│   └── ProfileDto.java
├── security/
│   └── CustomUserDetailsService.java
└── config/
    ├── SecurityConfig.java
    └── DataInitializer.java         ← Тестові дані

src/main/resources/
├── templates/
│   ├── auth/login.html
│   ├── auth/register.html
│   ├── profile/list.html            ← Перегляд + пошук
│   ├── profile/view.html            ← Деталі + закрита інформація
│   ├── profile/edit.html            ← Редагування анкети
│   ├── profile/my.html              ← Власна анкета
│   └── invitation/list.html         ← Управління запрошеннями
├── static/
│   ├── css/main.css
│   └── js/main.js
└── application.properties
```

---

## Як запустити

### Передумови
- Java 17+
- Maven 3.8+

### Запуск

```bash
cd dating-site
mvn spring-boot:run
```

Відкрийте браузер: **http://localhost:8080**

---

## Тестові акаунти

| Логін | Пароль | Профіль |
|-------|--------|---------|
| anna | password | Анна Петренко, Київ |
| mykola | password | Микола Іваненко, Львів |
| oksana | password | Оксана Коваль, Харків |
| ivan | password | Іван Мельник, Одеса |

---

## Сутності та функціонал

### Сутності (за завданням)
| Сутність | Клас | Опис |
|----------|------|------|
| **Анкета** | `Profile` | Основна сутність профілю |
| **Ключові слова** | `Profile.keywords` | Рядок через кому, пошук JPQL |
| **Відкрита інформація** | `Profile` | firstName, lastName, age, gender, city, bio, photoUrl |
| **Закрита інформація** | `Profile` | phone, socialMedia, privateNotes |
| **Запрошення** | `Invitation` | sender, receiver, message, status |

### Сценарії використання (за завданням)
| Сценарій | Реалізація |
|----------|-----------|
| Редагування власної анкети | `GET/POST /profiles/my/edit` |
| Перегляд анкет | `GET /profiles` |
| Пошук за ключовими словами | `GET /profiles?search=...` (JPQL LIKE) |
| Відправка запрошення | `POST /invitations/send/{userId}` |
| Перегляд закритої інформації | Перевірка взаємного `ACCEPTED` статусу |

### Бізнес-логіка: доступ до закритої інформації
```
Закрита інформація видна коли:
  areMutuallyConnected(viewer, target) = true

Тобто коли є запрошення зі статусом ACCEPTED між будь-яким
напрямком (viewer→target або target→viewer)
```

---

## H2 Console (для перегляду БД)

URL: http://localhost:8080/h2-console  
JDBC URL: `jdbc:h2:mem:datingdb`  
User: `sa` | Password: (порожньо)

---

## Діаграма взаємозв'язків

```
User (1) ──── (1) Profile
  │
  ├── (sender) Invitation (receiver) ──── User
  │
  └── Spring Security: username/password/role
```
