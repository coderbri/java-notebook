# 07 — Spring Boot + JSP Setup

A quick-lookup checklist for setting up a Spring Boot project that renders JSP pages, plus answers to the "why" questions that are easy to forget: JAR vs. WAR, what each dependency does, and what `WEB-INF` is for.

> **In practice:** [21 Hopper's Receipt](../03-java-spring/21-hoppers-receipt) is the first project that uses this setup.

---

## Table of Contents

- [Setup Checklist](#setup-checklist)
- [How This Builds on Spring Fundamentals](#how-this-builds-on-spring-fundamentals)
- [JAR vs. WAR](#jar-vs-war)
- [Dependencies and Their Roles](#dependencies-and-their-roles)
- [Copy-Paste `pom.xml` Snippet](#copy-paste-pomxml-snippet)
- [Directory Layout and `WEB-INF`](#directory-layout-and-web-inf)
- [`application.properties`](#applicationproperties)
- [Controller Rules](#controller-rules)
- [JSP and JSTL Quick Syntax](#jsp-and-jstl-quick-syntax)
- [Can JSPs Render React?](#can-jsps-render-react)
- [Running the App](#running-the-app)
- [Common Errors](#common-errors)

---

## Setup Checklist

Follow these in order for any new JSP project:

1. **Create the project** (Spring Initializr or an existing module): Maven, Java, **Packaging: War**, dependency **Spring Web** (DevTools is optional).
2. **Add three dependencies** to `pom.xml`: `tomcat-embed-jasper`, `jakarta.servlet.jsp.jstl-api`, and `org.glassfish.web:jakarta.servlet.jsp.jstl`. If Maven reports a missing version, add one to the two JSTL artifacts. The ready-to-paste block is in [Copy-Paste `pom.xml` Snippet](#copy-paste-pomxml-snippet).
3. **Create the folders** `src/main/webapp/WEB-INF/` and put your `.jsp` files inside.
4. **Set the view prefix** in `application.properties`: `spring.mvc.view.prefix=/WEB-INF/`.
5. **Write the controller** with `@Controller` (not `@RestController`), take a `Model` parameter, and return the view name.
6. **Write the JSP** with the taglib line at the top, `${key}` to read model values, and `<c:out>` to print them.
7. **Run from the module folder** with `mvn spring-boot:run`.

---

## How This Builds on Spring Fundamentals

Projects 18 to 20 returned data directly: a `@RestController` method returned a `String`, and Spring wrote it straight to the browser. Project 21 adds the **View** layer of Spring MVC:

| | Projects 18 to 20 | Project 21 onward |
|---|---|---|
| Controller annotation | `@RestController` | `@Controller` |
| Method returns | The response text | A **view name** |
| Who builds the HTML | The controller | A JSP page |
| How data travels | Directly in the return value | Through the `Model` |

The Spring concepts are the same: routes, annotations, and the request/response cycle. What's new is the **packaging** (WAR), the **directory setup** (`webapp/WEB-INF`), and the **dependencies** (Jasper and JSTL), plus one property that tells Spring where the pages live.

---

## JAR vs. WAR

| | JAR | WAR |
|---|---|---|
| Stands for | Java Archive | Web Archive |
| Contains | Compiled classes and resources | Compiled classes, resources, and the web root (`WEB-INF`, pages) |
| Spring Boot default | Yes | No (set `<packaging>war</packaging>`) |
| Runs with | `java -jar` | `java -jar`, or deploys to an external Tomcat |
| JSP support | **No** | **Yes** |
| Use for | REST APIs, Thymeleaf or other template engines | Apps that render `.jsp` pages |

### Why JSP needs WAR

1. **JSP files are not Java code.** They live in the web root, `src/main/webapp`, and Tomcat compiles them into servlets at runtime.
2. **The JAR plugin only packages `target/classes`.** The `webapp` folder is left out, so a packaged JAR contains no pages and every JSP view returns 404. Spring Boot's documentation lists JSPs as unsupported in executable JARs.
3. **The WAR plugin copies `src/main/webapp` into the archive,** so the pages travel with the app.

### The trap

A JAR can appear to work on your own machine, because `mvn spring-boot:run` finds the `webapp` folder in the working directory. It fails once the app is packaged or deployed somewhere else.

### The rule to remember

> **Am I returning a view name that resolves to a `.jsp` file? Use WAR. Otherwise, keep the default JAR.**

---

## Dependencies and Their Roles

| Dependency | Role | Needed for JSP? |
|---|---|---|
| `spring-boot-starter-webmvc` (called **Spring Web** in Initializr; `spring-boot-starter-web` in older versions) | Spring MVC, the `@Controller` and `@RequestMapping` annotations, and the embedded Tomcat server | Yes |
| `spring-boot-devtools` | Developer conveniences: automatic restart when compiled classes change, and development-friendly defaults. Left out of the packaged app by default | No, but handy |
| `tomcat-embed-jasper` | **Jasper**, the JSP compiler. It turns `.jsp` files into servlets when a page is first requested | Yes |
| `jakarta.servlet.jsp.jstl-api` | The JSTL tag **interfaces**, such as `<c:out>` and `<c:forEach>` | Yes, for JSTL tags |
| `org.glassfish.web:jakarta.servlet.jsp.jstl` | The JSTL **implementation** that actually runs those tags | Yes, for JSTL tags |
| `spring-boot-starter-test` | JUnit, Spring's test tools, and Mockito, in test scope | No |

Notes:

- **The JSTL API and implementation come as a pair.** The API alone has the tag definitions but nothing to execute them.
- **Use the Jakarta artifacts.** The old `javax.servlet:jstl` dependency causes a `ClassNotFoundException` on current Spring Boot versions.
- **Keep Jasper in the default scope** so it works when you run from an IDE.
- **If you pick War in Initializr,** it also generates a `ServletInitializer` class and adds `spring-boot-starter-tomcat` in `provided` scope. These matter only when deploying the WAR to an external Tomcat. `mvn spring-boot:run` works with them present.
- **In IntelliJ,** DevTools restarts happen after you rebuild the project. Editing a `.jsp` only needs a browser refresh.

---

## Copy-Paste `pom.xml` Snippet

Taken from [21 Hopper's Receipt](../03-java-spring/21-hoppers-receipt) (Spring Boot parent `4.2.0`, Java 17). Two things change from the Initializr defaults: the **packaging** and the **three JSP dependencies** at the end of the list.

### 1. Packaging

Set it as a sibling of `<parent>`, never nested inside it:

```xml
<packaging>war</packaging>
```

### 2. Dependencies

Replace the `<dependencies>` block with this one. The first four entries are what Initializr generates when you pick **War** with **Spring Web** and **DevTools**. The last three are the ones you add by hand.

```xml
<dependencies>
    <!-- Generated by Initializr: Spring MVC and embedded Tomcat -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-webmvc</artifactId>
    </dependency>

    <!-- Optional: automatic restart on rebuild -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-devtools</artifactId>
        <scope>runtime</scope>
        <optional>true</optional>
    </dependency>

    <!-- Generated because of War packaging: only matters for an external Tomcat -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-tomcat</artifactId>
        <scope>provided</scope>
    </dependency>

    <!-- Generated by Initializr: test tools -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-webmvc-test</artifactId>
        <scope>test</scope>
    </dependency>

    <!-- Added by hand: JSP compiler (Jasper) -->
    <dependency>
        <groupId>org.apache.tomcat.embed</groupId>
        <artifactId>tomcat-embed-jasper</artifactId>
    </dependency>

    <!-- Added by hand: JSTL API (tag interfaces) -->
    <dependency>
        <groupId>jakarta.servlet.jsp.jstl</groupId>
        <artifactId>jakarta.servlet.jsp.jstl-api</artifactId>
    </dependency>

    <!-- Added by hand: JSTL implementation (runs the tags) -->
    <dependency>
        <groupId>org.glassfish.web</groupId>
        <artifactId>jakarta.servlet.jsp.jstl</artifactId>
    </dependency>
</dependencies>
```

Notes:

- **No `<version>` tags are needed here,** because the Spring Boot parent manages the versions. If a future Spring Boot version stops managing the two JSTL artifacts, Maven will report a missing version, and that is when you add one.
- **If you're copying into an existing module,** only the last three dependencies and the `war` packaging are new. Keep the rest of your `pom.xml` (parent, `groupId`, `artifactId`, properties, build plugin) as it is.
- **After editing,** reload Maven in IntelliJ so the new dependencies download before you run.

---

## Directory Layout and `WEB-INF`

```
21-hoppers-receipt/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── org/learn/.../
        │       ├── Application.java
        │       └── controllers/
        ├── resources/
        │   ├── application.properties
        │   └── static/              ← CSS, JS, images served to the browser
        └── webapp/                  ← the web root (WAR layout)
            └── WEB-INF/
                └── index.jsp        ← pages reachable only through a controller
```

### What `WEB-INF` is

`WEB-INF` is part of the standard Java web application (WAR) layout defined by the Servlet specification. It lives inside the web root, which Maven expects at `src/main/webapp`.

### Why pages go inside it

The server **never serves files in `WEB-INF` directly**. A visitor cannot type `localhost:8080/WEB-INF/index.jsp` and get the page. It can only be rendered when a controller returns its view name. That keeps pages that need data from the controller from being opened with missing data.

### Naming

- `webapp` and `WEB-INF` must be spelled exactly this way, since the tools look for those names.
- Sub-folders inside `WEB-INF` are your choice: `WEB-INF/jsp/` and `WEB-INF/views/` are common. If you add one, include it in the prefix (for example `/WEB-INF/jsp/`).

### What does not go in `WEB-INF`

CSS, JavaScript, and images must be reachable by the browser, so they go in `src/main/resources/static/`. A file at `static/css/style.css` is served at `/css/style.css`.

---

## `application.properties`

Two equivalent styles. Pick one and match the controller's return value:

```properties
# Style 1: return "index.jsp" (include the extension)
spring.mvc.view.prefix=/WEB-INF/
```

```properties
# Style 2: return "index" (no extension)
spring.mvc.view.prefix=/WEB-INF/
spring.mvc.view.suffix=.jsp
```

The final path is **prefix + view name + suffix**.

---

## Controller Rules

```java
@Controller
public class ReceiptController {

    @RequestMapping("/")
    public String index(Model model) {
        model.addAttribute("name", "Grace Hopper");
        return "index.jsp";
    }
}
```

1. **`@Controller`, not `@RestController`.** `@RestController` writes the returned string into the page, so the browser would display the text `index.jsp`.
2. **`Model` carries data to the page.** `addAttribute("key", value)` stores it, and the JSP reads it with `${key}`.
3. **The return value is a view name,** which Spring resolves with the prefix and suffix.
4. **`redirect:/somewhere`** as a return value only works in a `@Controller`.

---

## JSP and JSTL Quick Syntax

```jsp
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
```

| Syntax | Meaning |
|---|---|
| `${name}` | Expression Language (EL): reads `name` from the model |
| `<c:out value="${name}"/>` | Prints a value with HTML characters escaped (safe for user input) |
| `<c:forEach items="${list}" var="item">...</c:forEach>` | Loops over a collection |
| `<c:if test="${price > 5}">...</c:if>` | Shows content only when the condition is true |
| `<fmt:formatNumber value="${price}" type="currency" currencySymbol="$"/>` | Formats a number as currency |

The older URI `http://java.sun.com/jsp/jstl/core` still works. JSTL 3.0 also accepts `jakarta.tags.core`.

---

## Can JSPs Render React?

JSP is **server-side rendering**: the server fills in a template and sends finished HTML to the browser. That leaves you several options:

| Tool | Works with JSP? |
|---|---|
| Plain CSS and custom styles | Yes |
| Bootstrap, Tailwind (CDN or file) | Yes, link them in the page |
| Vanilla JavaScript, jQuery | Yes |
| React | Possible, but awkward |

A JSP can load a React bundle with a `<script>` tag and include a mount point such as `<div id="root"></div>`. React then renders in the browser, and the JSP's only job is to deliver the shell. JSP does **not** render React components itself.

### What the common setup looks like in practice

- **React + a Spring Boot REST API.** React is a separate front end that calls your `@RestController` endpoints for JSON. This is how projects 18 to 20 are structured, and it is the usual choice for new full-stack apps.
- **Server-rendered pages.** The view lives in the Spring Boot app. Spring's own documentation recommends Thymeleaf over JSP for new projects, and JSP is mostly found in older codebases.

Learning JSP is still useful: it teaches the Model/View/Controller flow that Thymeleaf and other template engines share.

---

## Running the App

From the module's own folder:

```bash
mvn spring-boot:run
```

In IntelliJ, create a **Maven** run configuration with the module folder as the working directory and `spring-boot:run` as the command line. Running the main class with the green arrow also works if its working directory is set to the module folder.

---

## Common Errors

| Symptom | Likely cause |
|---|---|
| Page shows the text `index.jsp` | Controller uses `@RestController` instead of `@Controller` |
| 404 on every JSP route | Packaging is `jar`, `webapp/WEB-INF` is misplaced, or the prefix has a typo |
| Values show blank | The key in `addAttribute` doesn't match the name in `${...}` |
| Tags print as raw text | Missing `taglib` line, or JSTL dependencies didn't download (reload Maven) |
| `ClassNotFoundException` for `jakarta.servlet.jsp.jstl...` | Old `javax` JSTL dependency, or the Jakarta ones are missing |
| Maven says a dependency version is missing | Add a `<version>` to the two JSTL artifacts |
| Works with Maven, 404s from the IDE | Run configuration's working directory isn't the module folder |
| IntelliJ tries to run Gradle | The folder is linked as a Gradle project: unlink it and reload as Maven |