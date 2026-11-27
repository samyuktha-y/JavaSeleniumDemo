# selenium-pom-demo

Selenium + TestNG + Maven project using the Page Object Model, against the dummy site https://www.saucedemo.com

## Structure
- `base/BasePage` - driver, explicit wait, click/type/getText helpers (parent of all pages)
- `pages/` - LoginPage, InventoryPage, CartPage (locators + actions only, no assertions)
- `test/.../BaseTest` - browser setup/teardown (Firefox)
- `tests/` - LoginTest, CartTest (assertions only, no locators)

## Run
    mvn clean test                 # headed Firefox
    mvn clean test -Dheadless=true # headless

Valid login: standard_user / secret_sauce
