# 22 • Display Date Time: Documentation

This file explains the method-level logic and the built-in methods and tags used in the project. For an overview, routes, and how to run it, see the [README](./README.md).

---

## Table of Contents

- [Application.java](#applicationjava)
- [MainController.java](#maincontrollerjava)
- [The JSP templates](#the-jsp-templates)
- [template.js](#templatejs)
- [style.css](#stylecss)
- [Common pitfalls](#common-pitfalls)

---

## Application.java

```java
@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
```

| Item | What it does |
|---|---|
| `@SpringBootApplication` | Combines three annotations: it marks the class as configuration, turns on auto-configuration, and scans this package and its sub-packages for controllers (which is how `MainController` is found) |
| `SpringApplication.run(...)` | Starts the app: it creates the Spring context and launches the embedded Tomcat server on port 8080 |

No `WebMvcConfigurer` is needed. The dashboard is mapped directly to `/`, so nothing has to be redirected.

---

## MainController.java

```java
@Controller
public class MainController {

    @GetMapping("/")
    public String index() {
        return "index.jsp";
    }

    @GetMapping("/date")
    public String displayDate(Model model) {
        model.addAttribute("currentDate", new Date());
        return "date.jsp";
    }

    @GetMapping("/time")
    public String displayTime(Model model) {
        model.addAttribute("currentTime", new Date());
        return "time.jsp";
    }
}
```

### Methods

| Method | Route | Logic |
|---|---|---|
| `index()` | `/` | Returns the `index.jsp` view name. It takes no `Model` because the dashboard needs no data |
| `displayDate(Model)` | `/date` | Stores a fresh `Date` under `currentDate` and returns `date.jsp` |
| `displayTime(Model)` | `/time` | Stores a fresh `Date` under `currentTime` and returns `time.jsp` |

### Built-ins and annotations

| Name | Role |
|---|---|
| `@Controller` | Marks the class as an MVC controller whose return values are **view names**. Use `@RestController` instead when returning text or data |
| `@GetMapping("/path")` | Shortcut for `@RequestMapping(value = "/path", method = RequestMethod.GET)` |
| `Model` | A map Spring passes into the method. Attributes added to it are available to the JSP as `${name}` |
| `model.addAttribute(name, value)` | Stores one value under a key |
| `new Date()` | A `java.util.Date` holding the moment it was created, so each request gets the current time |

### Why `Date` and not `LocalDateTime`

`<fmt:formatDate>` formats `java.util.Date` values. It does not accept the `java.time` classes such as `LocalDateTime`, so handing it one fails. Using `Date` also keeps all formatting in the template, which is the point of the project.

### The attribute names must match

The key in `addAttribute("currentDate", ...)` has to match the name in `${currentDate}`. A mismatch does not throw an error; the page just renders blank.

---

## The JSP templates

### Directives

```jsp
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
```

The `page` directive sets the response type and encoding. The `taglib` directive makes the `fmt:` tags available.

### `<fmt:formatDate>`

```jsp
<fmt:formatDate value="${currentDate}" pattern="EEEE, MMM d, yyyy"/>
<fmt:formatDate value="${currentTime}" pattern="h:mm a"/>
```

| Attribute | Meaning |
|---|---|
| `value` | The `Date` to format, read from the model with Expression Language |
| `pattern` | A `SimpleDateFormat`-style pattern (see the table in the README) |

Two behaviors to know:

- **Locale.** Day and month names follow the server's locale, so a machine set to another language prints the names in that language.
- **Time zone.** The default is the server's time zone. To pin one, add a `timeZone` attribute, for example `timeZone="America/New_York"`.

### Links and assets

All three pages link `/css/style.css` and the Google Fonts stylesheet. `date.jsp` and `time.jsp` also load `/js/template.js` with `defer`, which waits for the HTML to be parsed before running the script.

---

## template.js

```js
const MESSAGES = {
  "/date": "This is the date template",
  "/time": "This is the time template",
};

window.addEventListener("load", () => {
  const message = MESSAGES[window.location.pathname];

  if (message) {
    alert(message);
  }
});
```

| Piece | What it does |
|---|---|
| `MESSAGES` | An object that maps a URL path to the text to alert |
| `window.addEventListener("load", ...)` | Runs the function after the page and its resources finish loading, so the date or time is already visible behind the alert |
| `window.location.pathname` | The path part of the URL, such as `/date` (no host, no query string) |
| `MESSAGES[...]` | Looks up the message for this page. For any other path the result is `undefined` |
| `if (message)` | Skips the alert when there is no message, which is why the dashboard stays quiet |
| `alert(message)` | Shows the browser's alert dialog |

The same behavior written as an `if / else if` chain would compare `pathname` to `"/date"` and `"/time"` directly. The lookup object does the same job and makes adding a page a one-line change.

---

## style.css

### Layout and theme

| Rule | Purpose |
|---|---|
| `:root { --name: value; }` | Defines CSS custom properties (colors and fonts) used everywhere through `var(--name)` |
| `body { display: flex; ... }` | Centers the content both ways. `min-height: 100vh` (with a `100dvh` fallback for mobile browsers) makes the body fill the screen |
| `clamp(min, preferred, max)` | Sizes text that grows with the viewport width but never goes past the min or max |

### Stars

| Rule | Purpose |
|---|---|
| `body::before` and `body::after` | Pseudo-elements used as two star layers. `position: fixed; inset: 0` stretches each over the whole screen, and `z-index: -1` places them behind the content |
| `radial-gradient(1px 1px at 20px 30px, #fff, transparent)` | One star: a tiny white dot at a position inside the tile |
| `background-size` | Repeats the tile of stars across the screen |
| `@keyframes twinkle` | Fades the second layer between low opacities, slowly and back and forth |
| `prefers-reduced-motion` | Turns the animation off for visitors who ask their system for less motion |

### Text and links

| Rule | Purpose |
|---|---|
| `text-shadow` | Layers two blurred shadows in a pale blue to create the glow |
| `.label`, `h2` | Use the Doto pixel font at a heavier weight so the dots stay readable |
| `.links` | A flex row with `flex-wrap: nowrap`, which keeps both links on one line |
| `border-radius: 999px` | Turns each link into a pill |
| `:hover`, `:focus-visible` | Add the glow for mouse and keyboard users alike |
| `@media (max-width: 420px)` | Shrinks the link padding and text so they still fit on one line on narrow phones |

---

## Common pitfalls

| Symptom | Likely cause |
|---|---|
| Whitelabel Error at `/` after adding a prefix and redirect | A class-level `@RequestMapping("/home")` plus a method mapped to `"/"` creates `/home/`, not `/home`. Trailing-slash matching is off by default |
| 500 error on a page with `<fmt:formatDate>` | The value is not a `java.util.Date` (for example a `LocalDateTime` or a `String`) |
| Date or time shows blank | The model attribute name does not match the `${...}` name |
| 500 error from a bad pattern | `SimpleDateFormat` letters are case-sensitive, so `mm` (minutes) and `MM` (months) are different |
| No styling and no alert | The files are not under `src/main/resources/static`, or the old build is cached: rebuild and hard-refresh |
| Alert fires on the dashboard | `template.js` is linked from `index.jsp` and the path has no entry, so it should stay quiet. Check that it is not an old `date.js` or `time.js` |