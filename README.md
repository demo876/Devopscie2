# Devopscie2 — Simple Calculator

Maven project for the DevOps laboratory SonarQube experiment.

## Project details

- Maven artifact: `Devopscie2`
- Java package: `com.calculator`
- Main class: `Calculator`
- Test class: `CalculatorTest`
- SonarQube project key: `simple-calculator`
- SonarQube display name: `Simple Calculator`
- SonarQube URL: `http://localhost:9000`

## Requirements

- JDK 17 or later
- Maven
- Docker Desktop with SonarQube Community running on port 9000

## Build and run tests

Open a terminal in the folder containing `pom.xml` and run:

```bash
mvn clean verify
```

## Run SonarQube analysis

Create the SonarQube project using display name `Simple Calculator` and key `simple-calculator`.
Generate an analysis token in SonarQube.

Command Prompt:

```bat
set SONAR_TOKEN=PASTE_YOUR_TOKEN_HERE
mvn sonar:sonar -Dsonar.token=%SONAR_TOKEN%
```

PowerShell:

```powershell
$env:SONAR_TOKEN="PASTE_YOUR_TOKEN_HERE"
mvn clean verify sonar:sonar "-Dsonar.token=$env:SONAR_TOKEN"
```

Do not put the token in `pom.xml`, Java files, `Jenkinsfile`, or GitHub.

## Eclipse

1. Extract the ZIP file.
2. Open Eclipse and choose **File → Import**.
3. Select **Maven → Existing Maven Projects**.
4. Browse to the extracted `Devopscie2` folder.
5. Select its `pom.xml`, then choose **Finish**.
6. Right-click the project → **Run As → Maven test** or **Maven build...** with `clean verify`.

## Jenkins note

The included Jenkinsfile assumes a Windows Jenkins agent and a protected environment variable named `SONAR_TOKEN`.
Configure that variable securely in Jenkins before running the SonarQube stage. The SonarQube server must be reachable
from the Jenkins host at `http://localhost:9000`.
