# 22 • Display Date Time

A small Spring Boot + JSP app that serves three pages: a dashboard with links, a page that shows the current date, and a page that shows the current time. The controller only supplies a raw `java.util.Date`; the JSP templates format it with JSTL, so a front-end developer can change the display format without touching Java. The pages share one external stylesheet (a starry night sky with softly glowing text) and one external script that alerts which template is showing.

The goal of this project was to practice getting data from a controller onto the front end with JSP and JSTL: passing values through the `Model`, formatting them in the template with JSTL, setting up external CSS and JavaScript, and reproducing the layout and behavior shown in the project's wireframe.

Method-level logic and the built-in methods used are explained in [`DOCUMENTATION.md`](./DOCUMENTATION.md).

---

## Table of Contents

- [Requirements](#requirements)
- [Routes](#routes)
- [Project Structure](#project-structure)
- [Logic Flow](#logic-flow)
- [Concepts Implemented](#concepts-implemented)
- [Wireframe](#wireframe)
- [Demo](#screenshot)
- [Expected Output](#expected-output)
- [Steps to Run](#steps-to-run)

---

## Requirements

| Requirement | Where it is met |
|---|---|
| Get the date with `new java.util.Date()` in the controller | `MainController` |
| Render three pages: a dashboard, `/date`, and `/time` | `index.jsp`, `date.jsp`, `time.jsp` |
| Format the date as `Tuesday, Jan 23, 2049` with JSTL | `date.jsp` (`<fmt:formatDate>`) |
| Format the time as `6:26 PM` with JSTL | `time.jsp` (`<fmt:formatDate>`) |
| Link an external JavaScript file that alerts the template name | `static/js/template.js` |
| Link an external CSS file; links on one line | `static/css/style.css` |

> **Design note:** the brief asked for blue date and time text. This version uses a cool white with a pale blue glow instead. The colors are CSS variables at the top of `style.css` (`--cool-white`, `--glow`), so switching to a true blue is a one-line change.

---

## Routes

| Route | Method | View | Model data |
|---|---|---|---|
| `/` | GET | `index.jsp` | none |
| `/date` | GET | `date.jsp` | `currentDate` (a `java.util.Date`) |
| `/time` | GET | `time.jsp` | `currentTime` (a `java.util.Date`) |

Static files are served from `src/main/resources/static`: `/css/style.css` and `/js/template.js`.

---

## Project Structure

```
22-display-date-time/
├── pom.xml
├── README.md
├── DOCUMENTATION.md
├── assets/                          ← screenshots and GIFs for this README
└── src/
    └── main/
        ├── java/org/learn/displaydatetime/
        │   ├── Application.java
        │   └── controllers/
        │       └── MainController.java
        ├── resources/
        │   ├── application.properties
        │   └── static/
        │       ├── css/style.css
        │       └── js/template.js
        └── webapp/WEB-INF/
            ├── index.jsp
            ├── date.jsp
            └── time.jsp
```

---

## Logic Flow

### Dashboard (`/`)
1. `MainController.index()` returns the view name `index.jsp`. No data is needed.
2. `index.jsp` shows the title, a "Challenge 22" label, and two links inside a `<nav class="links">`.

### Date page (`/date`)
1. `displayDate(Model model)` creates `new Date()` and stores it in the model as `currentDate`.
2. It returns `date.jsp`.
3. The JSP prints it with `<fmt:formatDate value="${currentDate}" pattern="EEEE, MMM d, yyyy"/>`.

### Time page (`/time`)
1. `displayTime(Model model)` creates `new Date()` and stores it in the model as `currentTime`.
2. It returns `time.jsp`.
3. The JSP prints it with `<fmt:formatDate value="${currentTime}" pattern="h:mm a"/>`.

### Alert banner
1. `date.jsp` and `time.jsp` both load `/js/template.js` with `defer`.
2. When the page finishes loading, the script looks up `window.location.pathname` in a small message table.
3. `/date` alerts "This is the date template", `/time` alerts "This is the time template", and any other path (like the dashboard) does nothing.

### Styling
1. Every page links `/css/style.css` and the Google Fonts for Electrolize and Doto.
2. The stylesheet centers the content, draws the stars, adds the glow, and keeps the two dashboard links on one line.

---

## Concepts Implemented

**`@Controller` and view names.** Because the app renders JSP pages, `MainController` uses `@Controller` and returns view names like `"date.jsp"`. A `@RestController` would print that string instead of rendering the page. The JSP setup (WAR packaging, `WEB-INF`, the view prefix, Jasper and JSTL) comes from [`notes/07-spring-boot-jsp-setup.md`](../../notes/07-spring-boot-jsp-setup.md).

**The `Model` as the bridge to the view.** Each handler adds one attribute with `model.addAttribute(...)`, and the JSP reads it with `${currentDate}` or `${currentTime}`. The controller supplies data and the view decides how it looks.

**Formatting in the template, not the controller.** The brief wanted the front-end team to be able to edit the format themselves, so the controller passes a raw `Date` and `<fmt:formatDate>` formats it. Changing `EEEE, MMM d, yyyy` to another pattern is a one-line edit in the JSP. The tag works with `java.util.Date`, which is why the controller uses `new Date()` rather than `LocalDateTime`.

| Pattern letters | Meaning | Example |
|---|---|---|
| `EEEE` | Full day name | Tuesday |
| `MMM` | Short month name | Jan |
| `d` | Day of month, no leading zero | 23 |
| `yyyy` | Four-digit year | 2049 |
| `h` | Hour, 1 to 12 | 6 |
| `mm` | Minutes | 26 |
| `a` | AM or PM | PM |

**`@GetMapping` with no redirect.** Each route uses the `@GetMapping` shortcut. An earlier version put the dashboard under a `/home` prefix and redirected `/` to `/home`, which caused a Whitelabel Error: the redirect target was `/home` but the method mapped `/home/`, and current Spring versions treat those as different routes. Mapping the dashboard straight to `/` removed the problem, and with it the need for a `WebMvcConfigurer` redirect.

**Static resources versus `WEB-INF`.** The JSPs sit in `WEB-INF`, so they can only be reached through a controller. The CSS and JavaScript must be reachable by the browser, so they live in `resources/static` and are served at `/css/style.css` and `/js/template.js`.

**One shared script that adapts to the page.** `template.js` keeps a lookup object of path-to-message pairs and checks `window.location.pathname` after the page loads, so one file serves both templates. The tradeoff is that the script depends on the route names.

**CSS techniques.** Colors and fonts are CSS custom properties in `:root`. The stars are two fixed `body::before` and `body::after` layers made of stacked `radial-gradient` dots, and the second layer twinkles with a `@keyframes` animation that turns off for visitors who prefer reduced motion. `text-shadow` makes the glow, flexbox centers everything, and `clamp()` scales the date and time with the screen.

---

## Wireframe

The project brief came with this wireframe: a dashboard with two links, each leading to a page that shows an alert on load and then the formatted date or time.

![Wireframe: a Time Dashboard with Date Template and Time Template links leading to the /date and /time pages](assets/wireframe.png)

| Wireframe element | In this project |
|---|---|
| Dashboard at `localhost:8080` with "Date Template" and "Time Template" links | `index.jsp` at `/`, with both links on one line |
| `/date` page with an alert reading "This is the date template" and a date like `Tuesday, Jan 23, 2049` | `date.jsp` formatted with `<fmt:formatDate>`, plus the alert from `template.js` |
| `/time` page with an alert reading "This is the time template" and a time like `6:26 PM` | `time.jsp` formatted with `<fmt:formatDate>`, plus the alert from `template.js` |

The wireframe only defines the structure and behavior. The visual design (the starry sky, glow, and fonts) is my own addition on top of it.

---

## Demo

![Display Date Time walkthrough](assets/display-demo.GIF)

---

## Expected Output

**Dashboard** at `http://localhost:8080`: the title "Display Date & Time", the label "Challenge 22", and two pill links, "Date Template" and "Time Template", on one line.

**Date page** at `http://localhost:8080/date`: the heading "Current Date" with today's date, such as `Friday, Dec 25, 2026`, and an alert reading "This is the date template".

**Time page** at `http://localhost:8080/time`: the heading "Current Time" with the current time, such as `6:26 PM`, and an alert reading "This is the time template".

---

## Steps to Run

From the module folder:

```bash
cd 03-java-spring/22-display-date-time
mvn spring-boot:run
```

Then open `http://localhost:8080`.

In IntelliJ, use a **Maven** run configuration with `spring-boot:run` as the command line and the module folder as the working directory.