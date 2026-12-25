/**
 * @file: static/js/template.js
 * @description: Alerts which template is showing, based on the current page path.
 */

/*  Maps each page path to the message its template should alert. */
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
