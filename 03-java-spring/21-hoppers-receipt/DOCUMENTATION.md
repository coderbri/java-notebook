# Hopper's Receipt • Documentation

A walkthrough of how the controller hands data to the JSP page, and what each piece of the page does. For the project specifications and expected output, see the [README](./README.md). For the project setup (WAR packaging, dependencies, `WEB-INF`), see [`notes/07-spring-boot-jsp-setup.md`](../../notes/07-spring-boot-jsp-setup.md).

---

## Table of Contents

- [The Controller](#the-controller)
- [The JSP Page](#the-jsp-page)
- [Built-in Pieces Quick Reference](#built-in-pieces-quick-reference)
- [How a Value Travels](#how-a-value-travels)
- [Edge Cases](#edge-cases)

---

## The Controller

```java
@Controller
public class ReceiptController {

    @RequestMapping("/")
    public String index(Model model) {
        String name = "Grace Hopper";
        String itemName = "Copper wire";
        double price = 5.25;
        String description = "Metal strips, also an illustration of nanoseconds.";
        String vendor = "Little Things Corner Store";

        model.addAttribute("name", name);
        model.addAttribute("itemName", itemName);
        model.addAttribute("price", price);
        model.addAttribute("description", description);
        model.addAttribute("vendor", vendor);

        return "index.jsp";
    }
}
```

### Line by line

1. **`@Controller`.** Marks the class as a web controller whose methods return **view names**. With `@RestController`, the returned string would be written into the page as text.
2. **`@RequestMapping("/")`.** Maps requests for the root URL to this method.
3. **`Model model`.** Spring creates a `Model` for each request and passes it in. Think of it as a bag of labeled values the page can read.
4. **The local variables.** Plain Java values: four strings and a `double`.
5. **`model.addAttribute("name", name)`.** Stores a value under a **key**. The first argument is the label the JSP will use, and the second is the value. Primitive types like `double` are boxed automatically.
6. **`return "index.jsp"`.** Returns the name of the view. Spring puts the configured prefix in front (`/WEB-INF/`), which gives `/WEB-INF/index.jsp`.

---

## The JSP Page

```jsp
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Hopper's Receipt</title>
</head>
<body>
    <h1>Customer Name: <c:out value="${name}"/></h1>
    <p><strong>Item name:</strong> <c:out value="${itemName}"/></p>
    <p><strong>Price:</strong> $<c:out value="${price}"/></p>
    <p><strong>Description:</strong> <c:out value="${description}"/></p>
    <p><strong>Vendor:</strong> <c:out value="${vendor}"/></p>
</body>
</html>
```

### The directives at the top

1. **`<%@ page ... %>`** sets the content type and character encoding, so special characters display correctly.
2. **`<%@ taglib prefix="c" ... %>`** loads the JSTL core tags and gives them the prefix `c`, which is why tags look like `<c:out>`. Without this line, the tag prints as raw text.
3. **`<%@ taglib prefix="fmt" ... %>`** does the same for the formatting tags (`<fmt:...>`).

### The expressions and tags

1. **`${name}`** is an Expression Language (EL) expression. It looks up the key `name` in the model and inserts the value.
2. **`<c:out value="${name}"/>`** prints the value with HTML special characters escaped, so a value like `<b>` displays as text and is never treated as markup. This matters whenever a value could come from a user.
3. **`<fmt:formatNumber value="${price}" type="currency" currencySymbol="$"/>`** formats `5.25` as `$5.25`. Plain `${price}` would print `5.25` but would show `5.0` for a price of exactly five dollars. The `currencySymbol` attribute keeps the dollar sign from depending on the computer's locale.

---

## Built-in Pieces Quick Reference

| Piece | What it does | Example |
|---|---|---|
| `@Controller` | Marks a class whose methods return view names | `@Controller public class ReceiptController` |
| `Model` | Carries labeled values from the controller to the page | `index(Model model)` |
| `model.addAttribute(key, value)` | Stores one value under a key | `addAttribute("name", name)` |
| `spring.mvc.view.prefix` | Folder Spring adds in front of the view name | `/WEB-INF/` |
| `${key}` | EL: reads a model value in the JSP | `${itemName}` |
| `<c:out value="..."/>` | Prints a value, escaping HTML characters | `<c:out value="${vendor}"/>` |
| `<fmt:formatNumber .../>` | Formats a number | Currency formatting for the price |
| `<%@ taglib ... %>` | Declares a tag library and its prefix | `prefix="c"` |

---

## How a Value Travels

Following the vendor name from start to finish:

```
String vendor = "Little Things Corner Store";            ← local variable
model.addAttribute("vendor", vendor);                    ← stored in the model under "vendor"
return "index.jsp";                                      ← Spring renders WEB-INF/index.jsp
<c:out value="${vendor}"/>                               ← page reads "vendor" from the model
<p>Vendor: Little Things Corner Store</p>                ← HTML the browser receives
```

The key `"vendor"` has to match in both places. It is the only link between the controller and the page.

---

## Edge Cases

| Situation | Result | Why |
|---|---|---|
| Key in `${...}` doesn't match `addAttribute` | The value shows blank | EL returns nothing for an unknown key |
| `addAttribute` is missing for a value | The value shows blank | The page can only see what is in the model |
| `taglib` line is missing | `<c:out ...>` shows as raw text | The `c` prefix isn't defined |
| Value contains `<` or `&` | Shown as text | `<c:out>` escapes it |
| Price is exactly `5.0` | Shows `$5.00` | `fmt:formatNumber` applies currency formatting |
| Controller uses `@RestController` | Browser shows the text `index.jsp` | The return value is written to the page instead of resolved as a view |
| `/WEB-INF/index.jsp` typed into the browser | 404 | Files in `WEB-INF` can't be requested directly |