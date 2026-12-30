# 24 Counter: Documentation

## Contents

1. [Current logic](#current-logic)
2. [Built-in methods](#built-in-methods)
3. [From the original to the current version](#from-the-original-to-the-current-version)

## Current logic

The session holds a list of visit dates under `visitDates`. The count is the size of that list.

| Method | Route | Behavior |
|---|---|---|
| `index` | `GET /` | Adds one visit and shows the front desk |
| `displayCount` | `GET /counter` | Reads the log and shows the archive |
| `addTwo` | `POST /double` | Adds two visits, then redirects to `/counter` |
| `reset` | `POST /reset` | Removes the log, then redirects to `/counter` |
| `getVisits` | helper | Returns the saved log, or an empty list |
| `addVisits` | helper | Adds the current date `amount` times and saves the log |

The archive shows the full total but only the three latest date stamps.

## Built-in methods

| Method | Purpose |
|---|---|
| `session.getAttribute(key)` | Reads a stored value, or returns `null` |
| `session.setAttribute(key, value)` | Saves a value for this visitor |
| `session.removeAttribute(key)` | Deletes a stored value |
| `model.addAttribute(name, value)` | Passes data to the JSP |
| `list.add(item)` / `list.size()` | Adds a visit / counts the visits |
| `new Date()` | Captures the current date and time |
| `<fmt:formatDate>` | Formats a date for a stamp |
| `<c:forEach>` / `<c:if>` | Loops over stamps / shows the log only when visits exist |

## From the original to the current version

The first version followed the challenge with a simple number. It was later redesigned around a literary archive theme, which needs a date for every visit. Only the current version is in the source code.

### What changed

| Area | Original | Current |
|---|---|---|
| Stored data | `Integer visitCount` | `List<Date> visitDates` |
| Null checks | Repeated in each route | One place, `getVisits` |
| Adding two | `GET /double` with its own page | `POST /double`, then redirect |
| Reset | Planned, commented out | `POST /reset` |
| Display | Count in a sentence | Count and date stamps |

### Recording a visit: `GET /`

Original:

```java
@GetMapping("/")
public String index(HttpSession session) {
    Integer count = (Integer) session.getAttribute("visitCount");

    if (count == null) {
        count = 1;
    } else {
        count++;
    }
    session.setAttribute("visitCount", count);
    return "index.jsp";
}
```

Current:

```java
@GetMapping("/")
public String index(HttpSession session) {
    addVisits(session, 1);
    return "index.jsp";
}
```

### Showing the count: `GET /counter`

Original:

```java
@GetMapping("/counter")
public String displayCount(HttpSession session, Model model) {
    Integer count = (Integer) session.getAttribute("visitCount");

    if (count == null) count = 0;

    model.addAttribute("count", count);
    return "counter.jsp";
}
```

Current:

```java
@GetMapping("/counter")
public String displayCount(HttpSession session, Model model) {
    List<Date> visits = getVisits(session);
    model.addAttribute("visits", visits);
    model.addAttribute("count", visits.size());
    return "counter.jsp";
}
```

### Adding two: `/double`

Original:

```java
@GetMapping("/double")
public String doubledCount(HttpSession session, Model model) {
    Integer count = (Integer) session.getAttribute("visitCount");

    if (count == null) {
        count = 2;
    } else {
        count += 2;
    }
    session.setAttribute("visitCount", count);
    return "double.jsp";
}
```

Current:

```java
@PostMapping("/double")
public String addTwo(HttpSession session) {
    addVisits(session, 2);
    return "redirect:/counter";
}
```

The redirect means refreshing the archive does not add visits again.

### Trade-offs

The original is shorter and easier to follow. The current version supports date stamps and keeps the session logic in two helpers, but it stores more data as visits grow.