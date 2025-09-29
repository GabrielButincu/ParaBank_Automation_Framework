# PARABANK - UI - Automation Framework
## _Setup, Install and Test Running Guide_

This document will provide you the necessary details to install the prerequisites, set up the project and run the tests.

### Pre-requisites
*Follow the steps in the links to download and install the following tools*

1. Git - [download](https://git-scm.com/downloads)
2. Intellij Idea Community Edition - [download latest version](https://www.jetbrains.com/idea/download/)
3. Open JDK 20 - [download](https://www.oracle.com/java/technologies/javase/jdk20-archive-downloads.html)
4. Add JDK to the JAVA_HOME and Path environment variables - [tutorial](https://mkyong.com/java/how-to-set-java_home-on-windows-10/)
5. Download and install Maven - [tutorial](https://phoenixnap.com/kb/install-maven-windows)

**Make sure that you have all the pre-requisites correctly installed before moving on to the next step!**

---

### Project Setup
Go to the folder where you want to save the repo, open cmd or powershell and **clone the project**
```sh
git clone <repo-url to be updated>
```

Open the project in Intellij Idea
- On the right in the Maven tab > Reload All Maven Projects
- In terminal execute ```mvn clean install```
- In File > Settings > Plugins > search for *Cucumber for Java* and install it
- When opening a `.feature` file IntelliJ will suggest installing the *Gherkin* plugin → install it

---

### Running the tests in IntelliJ
##### Create a run configuration
1. In IntelliJ go to Run Configurations > Edit Configurations
2. Add New Configuration > JUnit
3. In the Build and Run category
    - select java 20/Open JDK 20 (if not already set, IntelliJ will notify you in the upper right corner to setup SDK)
    - select *All in Directory* and ```C:\<path to your repo>\src\test\java\runner```

##### Configuring the tests
Running a specific test
- In ```src/test/java/runner/TestRunner.java``` file you can edit the ```tags``` property to include the tests you want to be run.  
  Example `TestRunner.java` configured to run only tests tagged with `@smoke`:

```java
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = "steps",
    tags = "@smoke",
    plugin = {"pretty", "html:target/CucumberReports/CucumberReport.html"}
)
public class TestRunner {
}
```

Changing the test environment and browser
- In ```src/test/java/config/config.properties``` you can edit the following properties
    - ```browser``` -> changes the driver used for the test (e.g. chrome, edge)
    - ```url``` -> changes the root url of the application

Using WebDriver Manager
- The framework uses WebDriver Manager to download and match the browser drivers automatically
- **Note**: The first run will take longer because Maven needs to download all dependencies from the POM and WebDriver Manager will setup the correct driver

##### Running the tests
Using the previously created run configuration **Run**(Shift+F10) the tests

##### Viewing a report
After a test run a Cucumber Report is automatically created in ```target/CucumberReports/CucumberReport.html```
The html report can be opened in any browser to see more details about the test run

---

### Running the tests from CLI
You can also run the tests directly from the command line using Maven.

- Run all tests:
```sh

mvn test
```

- Run all tests and verify reports (commonly used in CI/CD pipelines):

```sh

mvn clean verify
```

- Run only specific tagged tests (e.g. `@smoke`):
```sh

mvn test -Dcucumber.filter.tags="@smoke"
```

Run with profiles:

mvn clean test -P api-tests

mvn clean install -P ui-tests

### Extra Tips
- Always run ```mvn clean install``` before running tests if you added or updated dependencies
- Make sure the correct SDK is configured in the Runner (IntelliJ will notify you if missing)
- Install needed IntelliJ plugins (*Cucumber for Java*, *Gherkin*)
- Add cucumber tags in the Runner if you want to run only specific tests
- First run may take longer because dependencies and WebDriver binaries are downloaded

---

***P.S.** If any information in this document is incorrect or outdated please contact the code owners to modify it or modify it yourself. Thank you!*
