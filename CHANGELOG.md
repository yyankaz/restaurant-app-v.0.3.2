___
This project current version is **0.3.2**. Changelog of version presented below.
___

## Changelog(EN)

### [0.0.1] – end of March 2025
- First version of the application, built with pure Java and SQLite without additional frameworks.
- Basic entities were defined and a client database was connected.
- Menu items were not intended to be stored in a database at this stage.
- During development, significant architectural limitations were identified, leading to the decision to rewrite the application from scratch.

### [0.1.1] – early April 2025
- Second version also implemented with pure Java.
- Entities were designed more flexibly using interfaces and abstract classes.
- The overall project structure remained similar to the first version.
- Introduced a behavior system using Dependency Injection.
- It became evident that using plain Java made the codebase overly complex and difficult to maintain.
- A decision was made to adopt Spring for simplification and scalability.

### [0.2.1] – 28.05.2025
- Integrated Spring as the main framework.
- The project was restructured to leverage the Spring application context.
- This version was primarily experimental, serving as practice for working with Spring.

### [0.3.1] – 07.08.2025
- Major architectural overhaul with Spring, Hibernate, and PostgreSQL integration.
- Attempted to design the system architecture using UML diagrams and technical documentation.
- Identified inaccuracies in the MVC (Model-View-Controller) implementation.
- The architecture proved partially incorrect and required substantial rework.
- Decision made to start a new iteration with:
    - properly layered architecture (model, repository, service, controller);
    - correctly structured entities, tables, and relationships;
    - complete CRUD operations and business logic.

## Історія версій(UA)

### [0.0.1] – кінець березня 2025
- Перша версія застосунку, побудована на чистій Java з використанням SQLite без додаткових фреймворків.
- Описані базові сутності та підключена база даних клієнтів.
- Для об’єктів меню база даних не передбачалася.
- У процесі розробки виявлено значні обмеження та незручності архітектури, через що було прийнято рішення переписати застосунок з нуля.

### [0.1.1] – початок квітня 2025
- Друга версія також реалізована на чистій Java.
- Сутності описані більш гнучко за допомогою інтерфейсів та абстрактних класів.
- Загальний каркас проєкту залишився подібним до попередньої версії.
- Додано систему поведінки через впровадження залежностей (Dependency Injection).
- Виявлено, що використання лише Java ускладнює підтримку коду: він стає громіздким і важко читабельним.
- Прийнято рішення перейти на Spring для спрощення та масштабування проєкту.

### [0.2.1] – 28.05.2025
- Додано Spring як основний фреймворк.
- Вперше проєкт побудовано на основі Spring-контексту.
- Версія носила експериментальний характер, адже метою було відпрацювання практичних навичок роботи зі Spring.

### [0.3.1] – 07.08.2025
- Суттєво оновлена архітектура застосунку із використанням Spring, Hibernate та PostgreSQL.
- Зроблена спроба побудови архітектури через UML-діаграми та технічну документацію.
- Виявлено неточності у структурі та реалізації моделі MVC (Model-View-Controller).
- Архітектура виявилась частково некоректною та потребувала суттєвої переробки.
- Прийнято рішення розпочати нову ітерацію:
    - виправити проєктування шарів (model, repository, service, controller);
    - коректно побудувати сутності, таблиці та взаємозв’язки;
    - реалізувати повноцінні CRUD-функції та бізнес-логіку. 


