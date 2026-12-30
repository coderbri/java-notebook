# Java Notebook • Changelog

## December 29, 2026

- Completed `03-java-spring/24-counter` (`org.learn.counter`):
  - Built `MainController` to record visit dates in `HttpSession`, with routes to view, add two, and reset
  - Built `index.jsp` as a front desk and `counter.jsp` as the Reading Archive, with date stamps via `<c:forEach>` and `<fmt:formatDate>`
  - Added a vintage literary `style.css`
  - Added a module `README.md` and a standalone `DOCUMENTATION.md`
- Updated the phase 03 `README.md`: added project 24
- Updated the root `README.md`: added project 24 and session tracking to the phase 03 focus
- Updated `CLAUDE.md`: refreshed the current state and added session notes to the known issues

---

## December 26, 2026

- Completed `03-java-spring/23-fruity-loops` (`org.learn.fruityloops`):
  - Built an `Item` model and an `ItemController` that passes a list of fruits through the `Model`
  - Rendered the Fruit Store table with `<c:forEach>`, `<c:out>`, and `<fmt:formatNumber>`
  - Colored fruits starting with "G" orange using `fn:startsWith`
  - Styled the page with an island-inspired pastel theme
  - Added a module `README.md` and a standalone `DOCUMENTATION.md`
- Updated the phase 03 `README.md`: added project 23 and fixed the project 22 folder links
- Updated the root `README.md`: added project 23 and broadened the phase 03 focus
- Updated `CLAUDE.md`: refreshed the current state, added two known issues, and added the end-of-project checklist (JavaDoc, docs, and commit messages)

---

## December 25, 2026

- Completed `03-java-spring/22-display-datetime` (`org.learn.displaydatetime`):
  - Built `MainController` with `@GetMapping` routes for `/`, `/date`, and `/time`, passing a raw `java.util.Date` through the `Model`
  - Formatted the date and time in the JSPs with `<fmt:formatDate>`
  - Added a shared `template.js` for the page alerts and a `style.css` with a starry night theme (Electrolize and Doto fonts)
  - Added a module `README.md` with wireframe and screenshot sections and a standalone `DOCUMENTATION.md`
- Updated `notes/07-spring-boot-jsp-setup.md`: added a copy-paste `pom.xml` snippet with the `war` packaging and the full dependencies block
- Updated the phase 03 `README.md`: added project 22 with a summary, extended "How the projects build on each other," and updated the note 07 description in "Reference notes"
- Updated the root `README.md`: added project 22 to the structure tree and broadened the phase 03 focus
- Updated `CLAUDE.md`: refreshed the current state through project 22 and added the wireframe section to the Spring Boot README convention and the trailing-slash mapping, `fmt:formatDate`, and static resource lessons to the known issues
- 
---

## December 15, 2026

- Completed `03-java-spring/21-hoppers-receipt` (`org.learn.hoppersreceipt`):
  - Switched the module to `war` packaging and added `tomcat-embed-jasper` plus the two Jakarta JSTL artifacts so Spring Boot can render JSP pages
  - Created `src/main/webapp/WEB-INF/` and set `spring.mvc.view.prefix=/WEB-INF/` in `application.properties`
  - Built a `@Controller` that adds the customer name, item name, price, description, and vendor to the `Model` and returns the `index.jsp` view
  - Rendered the receipt in `index.jsp` with Expression Language, `<c:out>`, and `<fmt:formatNumber>` to show the price as currency
  - Ran the app with a Maven run configuration (`spring-boot:run`) and fixed IntelliJ trying to run the module as a Gradle project
  - Added a module `README.md` with a screenshot spot (images live in the project's `assets/` folder) and a standalone `DOCUMENTATION.md` explaining the controller, the model, and the JSP
- Added `notes/07-spring-boot-jsp-setup.md` covering the JSP setup checklist, JAR vs. WAR, dependency roles, the `WEB-INF` folder, view configuration, and how JSP relates to React
- Updated the phase 03 `README.md`: added project 21 with a summary, added a "Reference notes" section, extended "How the projects build on each other," and fixed the project 19 documentation link
- Updated the root `README.md`: added project 21 and `notes/07-spring-boot-jsp-setup.md` to the structure tree, broadened the phase 03 focus, and noted that JSP projects use `war` packaging
- Updated `CLAUDE.md`: refreshed the current state through project 21 and added the Spring Boot conventions (packaging, documentation layout, run command)

---

## November 16, 2026

- Completed `03-java-spring/19-hellohuman` (`org.learn.hellohuman`):
  - Built `GreetingController` as a `@RestController` with a class-level `@RequestMapping("/hello")` and a single GET route that takes optional `@RequestParam` values for `name`, `last_name`, and `times`
  - Handled the default, name, last name, and repeat requirements in one handler, since query parameters don't make routes distinct and separate methods on the same path cause an ambiguous mapping error
  - Added a private `buildName` helper that falls back to "Human" and ignores blank input
  - Repeated the greeting with `Collections.nCopies` and `String.join`, defaulting `times` to 1 and capping it at 100 with `MAX_TIMES`
  - Returned plain text with `produces = MediaType.TEXT_PLAIN_VALUE`
  - Redirected `/` to `/hello` with `setKeepQueryParams(true)` so query strings survive the redirect
  - Added a module `README.md` with requirements, routes, logic flow, and concepts, plus a standalone `DOCUMENTATION.md` explaining the controller logic and built-in methods
- Completed `03-java-spring/20-chengyu-path-variables` (`org.learn.pathvariables`):
  - Copied the project 18 `MainController` as a base and added two `@PathVariable` routes: `/chengyu/travel/{city}` and `/chengyu/lotto/{number}`
  - Returned an even or odd fortune from `number % 2 == 0`, with the number bound as an `int`
  - Set `produces = MediaType.TEXT_PLAIN_VALUE` on both new routes, since the city is echoed back from the URL
  - Added `CustomErrorController` implementing `ErrorController` to replace the Whitelabel Error page, reading `RequestDispatcher.ERROR_STATUS_CODE` and returning 404, 400, and default pages
  - Used a `switch` expression to pick the page and a `ResponseEntity` so the real HTTP status code is kept
  - Added a module `README.md` and a standalone `DOCUMENTATION.md` explaining the new routes, the error controller, and the built-in methods
- Updated the phase 03 `README.md`: added projects 19 and 20 with summaries, added a "How the projects build on each other" section, made the run command generic, and reworded the project 18 summary around RESTful API practice
- Updated the root `README.md`: added projects 19 and 20 to the structure tree and broadened the phase 03 focus

---

## October 26, 2026

- Started phase `03-java-spring` and completed `03-java-spring/18-chengyu-routing` (`org.learn.routingpractice`):
  - Created a Spring Boot + Maven project with Spring Web as the only dependency
  - Built `MainController` as a `@RestController` with a class-level `@RequestMapping("/chengyu")` and method-level `@RequestMapping` routes for the welcome page, `/yesterday`, `/today`, and `/tomorrow`
  - Set `method = RequestMethod.GET` on each route and `produces = MediaType.TEXT_HTML_VALUE` on the HTML welcome page
  - Wrote a chéngyǔ line for each day in the format: Chinese idiom, pīnyīn, translation, and a modern encouraging meaning
  - Added a `/chengyu/random` route that picks from a `List.of(...)` pool using `Random.nextInt(list.size())`
  - Redirected `/` to `/chengyu` by implementing `WebMvcConfigurer` in the Application class, so the root URL never shows an error page
  - Added a module `README.md` with routes, logic flow, and expected output
- Added phase READMEs for `02-java-oop` and `03-java-spring`, following the `01-java-fundamentals` format (project table, how projects build on each other, reference notes, run instructions)
- Updated the phase 01 README to the same `Phase 0X •` title format, with a status line and a back-link footer
- Updated the root `README.md`: added phase 03 to the structure tree and phases table, added `notes/06-encapsulation-and-access-modifiers.md` to the tree, and added a Spring Boot run command alongside the plain Java one
- Listed `12 Coffeedore 64` in the phase 02 project table as an upcoming project
---

## October 23, 2026

- Completed `02-java-oop/11-bank-account` (`com.learn.bankaccount`):
  - Built `BankAccount` with private checking/savings balances, a `final` random ten-digit account number, and private static trackers for account count and total money
  - Added `deposit` and `withdraw` with validation for account type, amount, and sufficient funds, using a shared `isInvalidTransaction` helper
  - Added `getCombinedBalance()` and a boxed `displayAccountBalance()`
  - Built `TestBankAccount` covering every method plus edge cases and a tracker cross-check
  - Added a module `README.md` with expected output and JavaDoc comments across both classes
- Added `notes/06-encapsulation-and-access-modifiers.md` covering when to use `private` vs `public` for fields, static members, and methods

---

## October 22, 2026
- Started phase `02-java-oop`
- Completed `02-java-oop/09-orders-and-items` — first object-oriented project (`Item`, `Order`, and the `TestOrders` driver)
- Updated `README.md`, `setup-guide.md`, and `CLAUDE.md` to use the Phase 02 folder name `02-java-oop`
- Completed `02-java-oop/10-baristas-challenge` (`com.learn.baristachallenge`):
  - Refactored `Item` and `Order` to use private member variables, constructors, and getters/setters
  - Added an overloaded `Order` constructor (`"Guest"` default) and moved the business logic into `addItem`, `getStatusMessage`, `getOrderTotal`, and `displayReceipt`
  - Removed the stored `total` field in favor of a calculated `getOrderTotal()`
  - Added a module `README.md` with expected output and JavaDoc comments across all three classes

---

## October 20, 2026
- Completed `01-java-fundamentals/08-numbers-game`
- Completed phase `01-java-fundamentals`
- Added `notes/05-input-and-control-flow.md` — `Scanner` vs `System.console()`, `static final` constants, extracting methods, input validation, and ordering conditionals
- Updated `notes/04-exceptions.md` to include a reference to the project `08-numbers-game` (`try/catch` around `Integer.parseInt`)
- Added `01-java-fundamentals/README.md` — phase overview linking each project with a brief and its key concepts
- Updated root `README.md` — full Phase 01 structure, all five notes, phase status table, and a corrected run command

---

## October 19, 2026
- Completed `01-java-fundamentals/06-map-of-hashmatique`
- Completed `01-java-fundamentals/07-list-of-exceptions`
- Updated documentation
  - Updated `notes/03-loops-and-data-structures.md` to include a reference to the project `06-map-of-hashmatique` (HashMap iteration with `entrySet()` and unordered iteration)
  - Added `notes/04-exceptions.md` — try/catch, checked vs unchecked exceptions, and when to prefer `instanceof`

---

## October 18, 2026
- Completed `01-java-fundamentals/05-puzzling`

---

## July 27, 2026
- Completed `01-java-fundamentals/04-cafe-business-logic`
- Updated `notes/03-loops-and-data-structures.md` to include references to the project `04-cafe-business-logic`

---

## July 27, 2026
- Updated `claude.md`
- Started `notes/` — plain markdown syntax reference, separate from Maven modules
  - `01-variables-and-datatypes.md`
  - `02-modularization.md`
  - `03-loops-and-data-structures.md`

---

## July 23, 2026
- Completed `01-java-fundamentals/03-alfred-bot`
- Updated `claude.md`

---

## July 21, 2026
- Completed `01-java-fundamentals/02-cafe-java`

---

## July 20, 2026
- Set up multi-module Maven structure (java-notebook root, phase/topic pattern)
- Completed `01-java-fundamentals/01-first-java`
- Fixed archetype-generator mistake in module creation