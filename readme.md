# Selenium Java BDD Framework

UI automation for SauceDemo using Java 17, Selenium 4, Cucumber 8 and JUnit Platform.

## Features
- Page Object Model with explicit waits
- Parallel execution with one browser per thread
- Configurable URL and headless mode
- HTML report and GitHub Actions pipeline

## Run
    mvn clean test
    mvn clean test "-Dheadless=true"
    mvn clean test "-Dcucumber.filter.tags=@smoke"