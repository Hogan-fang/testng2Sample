# testng2Sample

Sample project to validate custom TestNG (`org.testng:testng:7.13.0-customize-SNAPSHOT`) behavior around:

- duplicate `<class>` entries in `testng.xml`
- scoped parameter resolution
- DataProvider parameter transformation
- lifecycle consistency checks (`@Before*` / `@After*`)
- negative suites that intentionally fail

## Prerequisites

- JDK 11+
- Maven 3.8+
- Custom TestNG jar installed to local Maven repository (`~/.m2`)

## Dependency

`pom.xml` uses:

- `org.testng:testng:7.13.0-customize-SNAPSHOT`

## Run

Run default suite (`testng.xml`):

```bash
mvn -q clean test -U
```

Run negative suite (missing params):

```bash
mvn -q -DskipTests=false -Dsurefire.suiteXmlFiles=testng-negative.xml test
```

Run negative suite (cross-mix probe):

```bash
mvn -q -DskipTests=false -Dsurefire.suiteXmlFiles=testng-negative-crossmix.xml test
```

## Suite Files

- `testng.xml`: main positive scenarios (including multiple `<test>` and parallel settings)
- `testng-negative.xml`: intentionally fails when required scoped values are absent
- `testng-negative-crossmix.xml`: intentionally fails when provided values do not match expected scoped values

## Notes

- Negative suites are expected to fail by design.
- Positive suite should pass when the custom TestNG artifact is correctly installed.
