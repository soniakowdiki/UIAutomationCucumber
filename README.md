# UIAutomation

This project contains a minimal setup for Selenium + Cucumber-based UI automation using Maven.

Prerequisites
- Java 17 installed and JAVA_HOME set
- Maven installed (mvn on PATH)
- Google Chrome installed (for the sample test)

What was added
- Selenium Java
- Cucumber (cucumber-java, cucumber-junit)
- JUnit 4
- WebDriverManager to auto-download browser drivers
- A sample feature, step definitions, and a JUnit runner

Run the sample test

Make sure Maven is installed and run:

```bash
mvn test
```

Notes
- The sample test opens https://example.com in Chrome. WebDriverManager will download ChromeDriver automatically.
- If you prefer headless execution, set Chrome options in the step definition.
