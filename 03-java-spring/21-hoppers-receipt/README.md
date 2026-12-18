# 21 Hopper's Receipt

A Spring Boot project for practicing how a controller **renders data in the browser**. Instead of returning text directly, the controller puts values into a `Model` and hands them to a **JSP** page, which builds the HTML for a single-item purchase receipt. It introduces the View layer of Spring MVC along with JSP and JSTL.

> **Phase:** `03-java-spring` • **Package:** `org.learn.hoppersreceipt` • **Stack:** Java, Spring Boot, Maven (WAR), Spring Web, JSP, JSTL

For a line-by-line explanation of the controller and the JSP, see [`DOCUMENTATION.md`](./DOCUMENTATION.md). For the setup checklist (WAR packaging, dependencies, `WEB-INF`), see [`notes/07-spring-boot-jsp-setup.md`](../../notes/07-spring-boot-jsp-setup.md).

---

## Table of Contents

- [Scenario](#scenario)
- [Requirements](#requirements)
- [Routes](#routes)
- [Logic Flow](#logic-flow)
- [Concepts Implemented](#concepts-implemented)
- [Project Structure](#project-structure)
- [Expected Output](#expected-output)
- [Screenshot](#screenshot)
- [Steps to Run](#steps-to-run)

---

## Scenario

Grace Hopper is giving a talk at MIT, but first she needs to order some thin metal wires to **represent nanoseconds** and help her audience understand the speed of signals. Market2, a third-party purchasing app, has everything she needs, so the app shows her a receipt for a single item purchase.

---

## Requirements

Take the data from the controller and render it as a receipt.

- [x] Add the customer name, item name, price, description, and vendor to the view model.
- [x] Render the values in a JSP page.
- [x] Include the JSP and JSTL dependencies in the `pom.xml`.
- [x] Create a `WEB-INF` folder inside the `webapp` folder and configure it in `application.properties`.

---

## Routes

| Path | Method | Description |
|---|---|---|
| `/` | GET | Renders the receipt page from the values in the model |

---

## Logic Flow

1. **Request.** The browser sends a GET request to `localhost:8080/`.
2. **Routing.** Spring matches the path to the controller's `index` method, which receives a `Model`.
3. **Model.** The method creates the receipt values and adds each one to the model under its own key.
4. **View name.** The method returns the view name `"index.jsp"` instead of text.
5. **View resolution.** Spring adds the configured prefix (`/WEB-INF/`) to the view name and finds `WEB-INF/index.jsp`.
6. **Rendering.** The JSP engine compiles the page, replaces each `${key}` expression with the matching model value, and produces plain HTML.
7. **Response.** The browser receives and displays the finished HTML.

```
Browser → Spring MVC → Controller.index(Model) → view name → JSP → HTML → Browser
```

---

## Concepts Implemented

### Model-View-Controller

The controller decides *what* data to show, the JSP decides *how* it looks, and the `Model` carries the data between them. Earlier projects returned text straight from the controller. This project separates the data from the presentation.

### `@Controller` vs. `@RestController`

`@RestController` writes the returned value into the response, so a method returning `"index.jsp"` would display that text. `@Controller` treats the returned string as a **view name** to resolve, which is what a JSP page needs.

### The `Model`

`model.addAttribute("name", name)` stores a value under a key. The JSP can only see what was added to the model, so each value on the receipt needs its own `addAttribute` call, and the key must match the name used in the page.

### View resolution

The property `spring.mvc.view.prefix=/WEB-INF/` tells Spring where the pages live. The final location is the prefix plus the returned view name. Pages inside `WEB-INF` can't be opened directly from the browser, only through a controller.

### JSP, Expression Language, and JSTL

A JSP file is an HTML page with expressions and tags in it:

- `${name}` is an Expression Language (EL) expression that reads a value from the model.
- `<c:out>` prints a value with HTML characters escaped.
- `<fmt:formatNumber>` formats the price as currency.

### WAR packaging and the `webapp` folder

JSP pages need the web root (`src/main/webapp`) to be part of the packaged app, which Spring Boot's default JAR packaging leaves out. The project therefore uses `<packaging>war</packaging>`, and three added dependencies (Jasper plus the two JSTL artifacts) compile and run the pages. The full explanation is in [`notes/07-spring-boot-jsp-setup.md`](../../notes/07-spring-boot-jsp-setup.md).

> Line-by-line explanations of the controller and the JSP are in [`DOCUMENTATION.md`](./DOCUMENTATION.md).

---

## Project Structure

```
21-hoppers-receipt/
├── assets/                      ← README screenshots and GIFs
│   └── receipt.png
├── src/
│   └── main/
│       ├── java/org/learn/hoppersreceipt/
│       │   ├── Application.java
│       │   └── controllers/
│       │       └── ReceiptController.java
│       ├── resources/
│       │   └── application.properties
│       └── webapp/
│           └── WEB-INF/
│               └── index.jsp
├── DOCUMENTATION.md
├── README.md
└── pom.xml
```

---

## Expected Output

**`localhost:8080/`**

```
Customer Name: Grace Hopper
Item Name: Copper wire
Price: $5.25
Description: Metal strips, also an illustration of nanoseconds.
Vendor: Little Things Corner Store
```

The customer name appears as a large heading, and the other four lines appear as paragraphs.

---

## Screenshot

![Hopper's Receipt rendered in the browser](./assets/receipt.png)

---

## Steps to Run

1. Make sure JDK 17 or later and Maven are installed.
2. From this project's directory, start the app:

   ```bash
   mvn spring-boot:run
   ```

3. Wait for the console to show that Tomcat has started on port `8080`.
4. Open `http://localhost:8080` in a browser.
5. Press `Ctrl + C` in the terminal to stop the server.

> **Note:** Run this project with Maven from its own folder. The pages are served from `src/main/webapp`, so the working directory matters. In IntelliJ, a Maven run configuration with `spring-boot:run` does the same thing as the terminal command.