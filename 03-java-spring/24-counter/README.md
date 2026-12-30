# 24 Counter • The Reading Archive

## Overview

A Spring Boot app that records each visitor's visits in their session and displays them on a vintage library card with date stamps.

## Table of Contents

- [Requirements](#requirements)
- [Routes](#routes)
- [Project Structure](#project-structure)
- [Logic Flow](#logic-flow)
- [Concepts Implemented](#concepts-implemented)
- [Screenshot](#screenshot)
- [Expected Output](#expected-output)
- [Steps to Run](#steps-to-run)

## Requirements

- Count each visit to the home page, starting at zero.
- Show the total and the latest visit dates in the archive.
- Add two visits, or reset the log, from the archive.
- Work without errors whichever page is visited first.

## Routes

| Method | Route | Result |
|---|---|---|
| GET | `/` | Records a visit and shows the front desk |
| GET | `/counter` | Shows the archive |
| POST | `/double` | Adds two visits and redirects to the archive |
| POST | `/reset` | Clears the log and redirects to the archive |

## Project Structure

```
24-counter/
├── src/main/java/org/learn/counter/controllers/MainController.java
├── src/main/webapp/WEB-INF/
│   ├── index.jsp
│   └── counter.jsp
├── src/main/resources/static/css/style.css
├── assets/
├── DOCUMENTATION.md
└── README.md
```

## Logic Flow

**Visit:** opening `/` adds the current date to the visitor's log.

**Archive:** `/counter` reads the log and shows its size and the three latest dates. It changes nothing.

**Add two:** the form posts to `/double`, which adds two dates and redirects.

**Reset:** the form posts to `/reset`, which removes the log and redirects.

Method details are in [DOCUMENTATION.md](./DOCUMENTATION.md).

## Concepts Implemented

**Sessions:** `HttpSession` is passed into each controller method, and `getAttribute`, `setAttribute` and `removeAttribute` manage the `visitDates` list.

**Missing values:** `getVisits` returns an empty list when the session has no log, so a new visitor sees zero.

**Redirect after POST:** `addTwo` and `reset` redirect, so refreshing the archive does not repeat the action.

**JSTL:** `<c:if>` shows the log only when visits exist, `<c:forEach>` prints the stamps and `<fmt:formatDate>` formats each date.

## Screenshot

![The Reading Archive](./assets/screenshot.png)

## Expected Output

A new visitor sees 0 on `/counter`. After one visit to `/` the archive shows 1 with one stamp. **Add 2** raises it to 3, and **Reset** returns it to 0.

## Steps to Run

```bash
cd 03-java-spring/24-counter
mvn spring-boot:run
```

Then open http://localhost:8080.