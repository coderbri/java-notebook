# 23 • Fruity Loops: Documentation

Method-level logic and built-ins. For the overview and run steps, see the [README](./README.md).

---

## Item.java

| Member | Purpose |
|---|---|
| `Item(String name, double price)` | Sets both fields when the object is created |
| `getName()`, `getPrice()` | Let the JSP read `${fruit.name}` and `${fruit.price}` |
| `setName(...)`, `setPrice(...)` | Follow the JavaBean convention |

`double` is fine for displaying fixed prices. For money calculations, `BigDecimal` avoids rounding errors.

---

## ItemController.java

| Name | Role |
|---|---|
| `@Controller` | Return values are view names |
| `@GetMapping("/")` | Handles GET requests to the root URL |
| `ArrayList<Item>` | Holds the fruits in the order they were added |
| `model.addAttribute("fruits", fruits)` | Makes the list available as `${fruits}` |
| `return "index.jsp"` | Renders the view, found using `spring.mvc.view.prefix=/WEB-INF/` |

---

## index.jsp

| Tag or function | What it does |
|---|---|
| `<c:forEach var="fruit" items="${fruits}">` | Repeats its body once per item, naming the current one `fruit` |
| `<c:out value="${fruit.name}"/>` | Prints the value with HTML characters escaped |
| `<fmt:setLocale value="en_US"/>` | Makes prices show in US dollars |
| `<fmt:formatNumber type="currency">` | Formats the number with a dollar sign and two decimals |
| `fn:startsWith(fruit.name, 'G')` | True when the name begins with a capital "G" |

---

## style.css

| Rule | Purpose |
|---|---|
| `radial-gradient` on `body` | Draws the dotted background |
| `border-radius` | Rounds the panel, title, label, and row pills |
| `border-collapse: separate` with `border-spacing` | Puts space between rows |
| `tr:nth-child(4n+...)` | Cycles four pastel row colors |
| `.g-fruit` | Colors the "G" fruits orange |

---

## Common pitfalls

| Symptom | Likely cause |
|---|---|
| Whitelabel Error at `/` | The controller's package is outside the application class's package |
| Table has headers but no rows | The model attribute name does not match `${fruits}` |
| 500 error reading `fruit.name` | A getter is missing or misspelled |
| Page has no styling | `style.css` is not under `resources/static/css` |