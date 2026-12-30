# Phase 03 • Java Spring

The third chapter of the [Java Notebook](../README.md). After fundamentals and OOP, this phase moves into **Spring Boot**: building web applications that respond to requests in the browser, starting with routing and controllers and moving on to rendering pages with JSP.

> **Status:** 🚧 In progress

---

## Projects

| #  | Project                                                  | Package                     | Focus                                                                         |
|----|----------------------------------------------------------|-----------------------------|-------------------------------------------------------------------------------|
| 18 | [Chéngyǔ: Routing Practice](./18-chengyu-routing)        | `org.learn.routingpractice` | Class-level and method-level `@RequestMapping`, plus a root redirect          |
| 19 | [Hello Human](./19-hellohuman)                           | `org.learn.hellohuman`      | `@RequestParam` query string parameters, one route with optional inputs       |
| 20 | [Chéngyǔ: Path Variables](./20-chengyu-path-variables)   | `org.learn.pathvariables`   | `@PathVariable` routes, even/odd logic, and a custom `ErrorController` page   |
| 21 | [Hopper's Receipt](./21-hoppers-receipt)                 | `org.learn.hoppersreceipt`  | `@Controller` and `Model`, JSP/JSTL views, and WAR packaging                  |
| 22 | [Display Date Time](./22-display-datetime)              | `org.learn.displaydatetime` | JSTL date formatting in JSP views, plus external CSS and JavaScript           |
| 23 | [Fruity Loops](./23-fruity-loops)                       | `org.learn.fruityloops`     | Model classes and `<c:forEach>` to render a list of objects                   |
| 24 | [Counter](./24-counter)                                  | `org.learn.counter`         | `HttpSession` to remember a visitor between requests, plus POST and redirect  |

*(This table grows as new projects are added.)*

### 18 Chéngyǔ: Routing Practice

A Spring Boot project for practicing the foundations of RESTful API development, using **chéngyǔ (成语)**, Chinese idioms, as the content. Each URL path returns a line of motivation for yesterday, today, or tomorrow, plus a random pick, and the root URL redirects to the welcome page.

**Routes:** `/chengyu`, `/chengyu/yesterday`, `/chengyu/today`, `/chengyu/tomorrow`, `/chengyu/random`

### 19 Hello Human

A Spring Boot project for practicing query string parameters. A single `/hello` route greets "Human" by default, or a visitor by `name` and `last_name`, and repeats the greeting with a `times` parameter. Every parameter is an optional `@RequestParam`, so one handler covers every combination. The controller logic and the built-in methods it uses are explained in a standalone [`DOCUMENTATION.md`](./19-hellohuman/DOCUMENTATION.md).

**Route:** `/hello` (query parameters: `name`, `last_name`, `times`)

### 20 Chéngyǔ: Path Variables

A Spring Boot project that builds on project 18 by capturing values straight from the URL path. Two new routes take a city (`/chengyu/travel/{city}`) or a whole number (`/chengyu/lotto/{number}`) and return a matching fortune, and a custom error controller replaces the Whitelabel Error page with clear 404 and 400 pages. The new methods and the built-ins they use are explained in a standalone [`DOCUMENTATION.md`](./20-chengyu-path-variables/DOCUMENTATION.md).

**New routes:** `/chengyu/travel/{city}`, `/chengyu/lotto/{number}`, and the `/error` page

### 21 Hopper's Receipt

A Spring Boot project for practicing how a controller renders data in the browser. Instead of returning text, a `@Controller` adds the receipt values (customer, item, price, description, vendor) to a `Model` and returns a view name, and a JSP page built with Expression Language and JSTL tags turns them into HTML. It is the first project that needs WAR packaging, extra dependencies (Jasper and JSTL), and a `webapp/WEB-INF` folder. The controller and the JSP are explained in a standalone [`DOCUMENTATION.md`](./21-hoppers-receipt/DOCUMENTATION.md).

**Route:** `/` (renders the receipt page)

### 22 Display Date Time

A Spring Boot project that follows a wireframe to build three JSP pages: a dashboard with two links, a `/date` page, and a `/time` page. The controller passes a raw `java.util.Date` through the `Model`, and the templates format it with `<fmt:formatDate>`, so a front-end developer can change the display format without touching Java. One external script alerts which template is showing, based on the page path, and one external stylesheet gives all three pages a starry night theme. The controller, the JSP formatting, the script, and the stylesheet are explained in a standalone [`DOCUMENTATION.md`](./22-display-datetime/DOCUMENTATION.md).

**Routes:** `/` (dashboard), `/date`, `/time`

### 23 Fruity Loops

A Spring Boot project that renders a Fruit Store table from a list of `Item` objects. The controller passes the list through the `Model`, `<c:forEach>` builds one row per fruit, and `fn:startsWith` colors the "G" fruits orange. The classes and JSP tags are explained in a standalone [`DOCUMENTATION.md`](./23-fruity-loops/DOCUMENTATION.md).

**Route:** `/` (renders the store page)

### 24 Counter

A Spring Boot project for practicing sessions, styled as a vintage library card called the Reading Archive. Each visit to the front desk is saved in `HttpSession` as a date, and the archive shows the total with the latest date stamps. Visitors can add two visits or reset the log, and each action redirects back to the archive. The controller logic and the built-in methods are explained in a standalone [`DOCUMENTATION.md`](./24-counter/DOCUMENTATION.md).

**Routes:** `/` (front desk), `/counter` (archive), and POST `/double` and `/reset`

---

## How the projects build on each other
- **18:** routing by *path*: mapping URLs to handler methods with class-level and method-level `@RequestMapping`.
- **19:** routing by *input*: reading optional query string values with `@RequestParam` and handling every combination in a single route.
- **20:** routing by *path value*: capturing values inside the URL with `@PathVariable`, and replacing the Whitelabel error page with a custom `ErrorController`.
- **21:** routing to a *view*: returning a view name instead of text, passing data through the `Model`, and rendering it with JSP and JSTL.
- **22:** formatting in the *view*: passing a raw `Date` and letting the JSP format it with JSTL, plus serving external CSS and JavaScript from `static/`. It also shows why trailing slashes matter in route mappings.
- **23:** looping in the *view*: passing a list of objects and rendering it with `<c:forEach>`, reading each field through its getter.
- **24:** remembering the *visitor*: keeping data between requests with `HttpSession`, and changing it with a POST followed by a redirect.

## Reference notes
Plain markdown references from lecture material and project lessons, kept in [`notes/`](../notes):

- [Spring Boot + JSP Setup](../notes/07-spring-boot-jsp-setup.md): JAR vs. WAR, dependency roles, a copy-paste `pom.xml` snippet, `WEB-INF`, view configuration, and a setup checklist

---

## Running a Project

Spring Boot projects start an embedded Tomcat server, so they run differently from the plain Java modules in earlier phases:

```bash
cd 03-java-spring/<project-folder>
mvn spring-boot:run
```

Then open `http://localhost:8080` in a browser. Each project's README lists its routes and exact steps. JSP projects (21 onward) use WAR packaging and run the same way, from the module's own folder.

**Requirements:** JDK 17 or later (developed with JDK 20) and Maven.

---

[← Back to the Java Notebook](../README.md)