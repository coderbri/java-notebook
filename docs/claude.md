# Project Context: java-notebook

> Paste this file's contents into a new chat to re-establish context quickly.

## What this is
A multi-module Maven repo tracking my Java learning journey — fundamentals
through progressively harder projects. Doubles as a study log and a
portfolio artifact. Full explanation lives in the root `README.md`;
architecture/setup details live in `setup-guide.md`.

## Conventions (established — don't relitigate these)
- Root groupId: `org.learn`
- Root artifactId: `java-notebook`
- Phase folders: `NN-phase-name` (e.g. `01-java-fundamentals`), packaging `pom`, no code
- Topic folders: `NN-topic-name` (e.g. `01-first-java`), packaging `jar`, real code lives here. Exception: Spring Boot projects that render JSP pages use packaging `war` (see `notes/07-spring-boot-jsp-setup.md`)
- Every topic module gets its own `README.md`
- Each phase folder (e.g. `01-java-fundamentals`) gets its own `README.md` that briefly summarizes the phase and links to every topic module and relevant note; the root `README.md` Phases table and structure diagram are updated when a phase finishes or a project is added. Phase README title format: `# Phase 0X • Name`, followed by a `> **Status:**` line and a back-link footer
- Topic README format (sections, in order): Overview → Table of Contents → Logic Flow (per-feature breakdown) → Concepts Implemented (prose explanation per concept, tied to actual code — not just a bullet list of terms) → Expected Output → Steps to Run
- Spring Boot topic READMEs (phase 03) follow the same idea but also include Requirements and Routes sections, and (for view projects) a Project Structure section, a Wireframe section when the project brief includes one (placed before the Screenshot section), and a Screenshot section. The README holds the core information; a standalone `DOCUMENTATION.md` in the project root (no `docs/` folder when it is the only file) explains the method-level logic and built-in methods, and the README links to it. README wireframes, screenshots, and GIFs live in the project's `assets/` folder, never under `src/main`
- Code comments: `/** ... */` block style written as brief complete sentences, not single-line `//`. Class-level block uses `@file` and `@description`; method-level blocks give a short description plus `@param`/`@return` where they add clarity
- Run plain Java modules with `mvn compile exec:java -Dexec.mainClass="<package>.<MainClass>"` from the module directory; run Spring Boot modules with `mvn spring-boot:run` from the module directory
- Spring controllers: `@RestController` when returning text or data, `@Controller` when returning a view name (JSP). Use `produces = MediaType.TEXT_PLAIN_VALUE` on routes that echo user input
- End of every project, in this order:
  1. Add brief JavaDoc comments to the Java classes and methods, following the code comment style above
  2. Write the module `README.md` and `DOCUMENTATION.md`, then update the phase README, root `README.md`, `CHANGELOG.md`, and this file
  3. Draft two separate commit messages. Project (module code, its docs, and assets): `feat(spring): add NN-topic-name ...` (scope follows the phase). Repo docs (phase README, root README, CHANGELOG, CLAUDE.md, notes): `docs: ... for project NN`
- Changelog (`CHANGELOG.md`): "Month DD, YYYY" headings, newest first, entries separated by `---` with a blank line before each `---`; log each completed topic and note any notes/, README, and CLAUDE.md updates
- `notes/` folder at repo root — plain markdown references from lecture notes and project lessons (syntax lookups and setup checklists), NOT a Maven module (no pom.xml inside it, ignored by the reactor build). One file per topic cluster; merge related lecture files into an existing note if they cover the same cluster, only create a new file for a genuinely new topic. Notes carry short "In practice" callouts pointing to the topic modules that use the concept
- New modules created via IntelliJ: **Java + Maven** (NOT "Maven Archetype" generator — caused issues before). Spring Boot modules come from Spring Initializr
- JDK: 20 (Homebrew OpenJDK, aarch64)

## Current state
*(update this section as you go — this is the part that goes stale fastest)*
- Last completed: `03-java-spring/24-counter` (December 29, 2026)
- Phase 01 topics done (phase complete): `01-first-java`, `02-cafe-java`, `03-alfred-bot`, `04-cafe-business-logic`, `05-puzzling`, `06-map-of-hashmatique`, `07-list-of-exceptions`, `08-numbers-game`
- Phase 02 projects done: `09-orders-and-items` (`com.learn.ordersitems`), `10-baristas-challenge` (`com.learn.baristachallenge`), `11-bankaccount` (`com.learn.bankaccount`). `12 Coffeedore 64` is listed as upcoming; phase 02 is paused while I work through phase 03
- Phase 03 projects done: `18-chengyu-routing` (`org.learn.routingpractice`), `19-hellohuman` (`org.learn.hellohuman`), `20-chengyu-path-variables` (`org.learn.pathvariables`), `21-hoppers-receipt` (`org.learn.hoppersreceipt`), `22-display-datetime` (`org.learn.displaydatetime`), `23-fruity-loops` (`org.learn.fruityloops`), `24-counter` (`org.learn.counter`)
- Notes folder: `01-variables-and-datatypes.md`, `02-modularization.md`, `03-loops-and-data-structures.md`, `04-exceptions.md`, `05-input-and-control-flow.md`, `06-encapsulation-and-access-modifiers.md`, `07-spring-boot-jsp-setup.md`
- Currently working on: Phase 03 (`03-java-spring`)
- Next planned topic/phase: the next Phase 03 project, then return to the remaining Phase 02 projects

## Known issues / things to remember
- `<packaging>` must be a sibling of `<parent>` in a module's pom.xml, never nested inside `<parent>`
- `System.console()` returns `null` when run from IntelliJ (NullPointerException on `.readLine()`); use `Scanner(System.in)` for console input instead
- If IntelliJ generates `archetype-resources`/`App.java`/weird structure, the archetype generator was used by mistake — delete and recreate as plain Java+Maven module
- Several methods mapped to the same path and HTTP method cause an "Ambiguous mapping" error at startup; query parameters don't make routes distinct, so use one handler with optional `@RequestParam`s
- A class-level `@RequestMapping("/x")` plus a method mapped to `"/"` creates `/x/`, which is a different route from `/x`; trailing-slash matching is off by default, so a redirect to `/x` ends in a Whitelabel Error. Map the page to the path you actually redirect to, or skip the redirect when the page can live at `/`
- JSP needs `war` packaging, a `@Controller` (not `@RestController`), `src/main/webapp/WEB-INF/`, and `spring.mvc.view.prefix=/WEB-INF/`; the full checklist (and a copy-paste `pom.xml` snippet) is in `notes/07-spring-boot-jsp-setup.md`
- `<fmt:formatDate>` only accepts `java.util.Date` (not `LocalDateTime`), so pass `new Date()` through the `Model` when a JSP formats dates
- CSS, JavaScript, and images go in `src/main/resources/static` (served from `/css/...` and `/js/...`), not in `WEB-INF`
- If IntelliJ tries to run a Maven module with Gradle ("does not contain a Gradle build"), unlink the Gradle project in the Gradle tool window and use a Maven run configuration (`spring-boot:run`, working directory = the module folder)
- This repo's Spring Boot version uses `org.springframework.boot.webmvc.error.ErrorController` (the Spring Boot 4 package location); older tutorials show a different import
- Controllers must sit in the application class's package or below it; otherwise they are not scanned and the route shows a Whitelabel Error
- A model attribute name that does not match the JSP's `${...}` renders nothing and throws no error
- `session.getAttribute` returns `null` for a new visitor; handle that before using the value
- Link to routes, not to JSP files: the browser cannot request anything inside `WEB-INF`
- Change session data with a POST and then redirect, so a refresh does not repeat the action

## Open questions / not yet decided
*(things you're still figuring out — delete once resolved)*
-