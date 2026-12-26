# 23 • Fruity Loops

A small Spring Boot + JSP app that renders a **Fruit Store** page: a table of fruits and prices built from a list of `Item` objects. The controller passes the list through the `Model`, and `<c:forEach>` creates one row per fruit.

The goal was to practice looping over objects with JSTL, reading their fields from a JSP, and reviewing OOP with a model class. Method-level logic and the built-ins used are explained in [`DOCUMENTATION.md`](./DOCUMENTATION.md).

---

## Table of Contents

- [Requirements](#requirements)
- [Routes](#routes)
- [Project Structure](#project-structure)
- [Logic Flow](#logic-flow)
- [Concepts Implemented](#concepts-implemented)
- [Screenshot](#screenshot)
- [Expected Output](#expected-output)
- [Steps to Run](#steps-to-run)

---

## Requirements

| Requirement | Where it is met |
|---|---|
| Display a Fruit Store page with fruits and prices | `index.jsp` |
| Create each fruit with an `Item` class | `models/Item.java` |
| Pass the items to the page with `Model` | `ItemController` |
| Display the data with JSTL tags | `<c:forEach>`, `<c:out>`, `<fmt:formatNumber>` |
| Add custom styling | `static/css/style.css` |
| Ninja bonus: orange text for fruits starting with "G" | `fn:startsWith` and `.g-fruit` |

---

## Routes

| Route | Method | View | Model data |
|---|---|---|---|
| `/` | GET | `index.jsp` | `fruits` (a list of `Item`) |

---

## Project Structure

```
23-fruity-loops/
├── pom.xml
├── README.md
├── DOCUMENTATION.md
├── assets/
└── src/main/
    ├── java/org/learn/fruityloops/
    │   ├── FruityloopsApplication.java
    │   ├── controllers/ItemController.java
    │   └── models/Item.java
    ├── resources/
    │   ├── application.properties
    │   └── static/css/style.css
    └── webapp/WEB-INF/index.jsp
```

---

## Logic Flow

1. A visitor opens `/`, and `ItemController.index()` handles the request.
2. It creates seven `Item` objects in an `ArrayList`.
3. The list is added to the `Model` as `fruits`.
4. `index.jsp` loops over `${fruits}` and writes one table row per item.
5. Each name is printed, and each price is formatted as US currency.
6. Names starting with "G" get the `g-fruit` class, which colors them orange.

---

## Concepts Implemented

**Model classes.** `Item` keeps `name` and `price` private and exposes them through getters and setters.

**JavaBean property access.** `${fruit.name}` in the JSP calls `getName()`, so the private fields stay private.

**Looping in the view.** `<c:forEach>` renders any number of fruits, so adding one only requires a change in the controller.

**Formatting.** `<fmt:formatNumber type="currency">` turns `1.5` into `$1.50`, with the locale set to `en_US`.

**Conditional styling.** `fn:startsWith` picks the rows for the orange class. The check is case-sensitive.

**Package scanning.** The controller lives under `org.learn.fruityloops`, so Spring Boot can find it.

---

## Screenshot

![Fruit Store page with seven fruits and their prices](assets/fruity-loops-demo.png)

---

## Expected Output

At `http://localhost:8080`: the title "Fruit Store", the label "Challenge 23: Fruity Loops", and a table of seven fruits. Goji Berries and Guava appear in orange.

---

## Steps to Run

```bash
cd 03-java-spring/23-fruity-loops
mvn spring-boot:run
```

Then open `http://localhost:8080`.