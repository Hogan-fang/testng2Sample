package sample;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.xml.XmlClass;

public abstract class LifecycleScopedVerificationBase {

  private static final Set<String> KNOWN_KEYS = Set.of("env", "user", "timeout", "providerInput");

  @BeforeClass(alwaysRun = true)
  @Parameters({"env", "user", "timeout", "providerInput"})
  public void verifyBeforeClass(
      ITestContext context,
      @Optional String env,
      @Optional String user,
      @Optional String timeout,
      @Optional String providerInput) {
    assertInjectedMatches(context, env, user, timeout, providerInput, "BeforeClass");
  }

  @BeforeMethod(alwaysRun = true)
  @Parameters({"env", "user", "timeout", "providerInput"})
  public void verifyBeforeMethod(
      ITestContext context,
      @Optional String env,
      @Optional String user,
      @Optional String timeout,
      @Optional String providerInput) {
    assertInjectedMatches(context, env, user, timeout, providerInput, "BeforeMethod");
  }

  @AfterMethod(alwaysRun = true)
  @Parameters({"env", "user", "timeout", "providerInput"})
  public void verifyAfterMethod(
      ITestContext context,
      @Optional String env,
      @Optional String user,
      @Optional String timeout,
      @Optional String providerInput) {
    assertInjectedMatches(context, env, user, timeout, providerInput, "AfterMethod");
  }

  @AfterClass(alwaysRun = true)
  @Parameters({"env", "user", "timeout", "providerInput"})
  public void verifyAfterClass(
      ITestContext context,
      @Optional String env,
      @Optional String user,
      @Optional String timeout,
      @Optional String providerInput) {
    assertInjectedMatches(context, env, user, timeout, providerInput, "AfterClass");
  }

  private void assertInjectedMatches(
      ITestContext context,
      String env,
      String user,
      String timeout,
      String providerInput,
      String phase) {
    Map<String, String> actual = asParameterMap(env, user, timeout, providerInput);
    assertEquals(
        actual.isEmpty(),
        false,
        "No lifecycle parameters injected at phase " + phase + " for " + getClass().getName());

    List<Map<String, String>> candidates = candidateParameterMaps(context);
    assertTrue(
        !candidates.isEmpty(),
        "No class-level parameter candidates found for "
            + getClass().getName()
            + " at phase "
            + phase);
    assertTrue(
        candidates.contains(actual),
        "Lifecycle parameter mismatch at "
            + phase
            + " for "
            + getClass().getName()
            + ". actual="
            + actual
            + ", candidates="
            + candidates);
  }

  private Map<String, String> asParameterMap(
      String env, String user, String timeout, String providerInput) {
    Map<String, String> actual = new LinkedHashMap<>();
    if (env != null) {
      actual.put("env", env);
    }
    if (user != null) {
      actual.put("user", user);
    }
    if (timeout != null) {
      actual.put("timeout", timeout);
    }
    if (providerInput != null) {
      actual.put("providerInput", providerInput);
    }
    return actual;
  }

  private List<Map<String, String>> candidateParameterMaps(ITestContext context) {
    List<Map<String, String>> values =
        context.getCurrentXmlTest().getXmlClasses().stream()
            .filter(xmlClass -> xmlClass.getName().equals(getClass().getName()))
            .map(XmlClass::getLocalParameters)
            .map(this::filterKnownKeys)
            .collect(Collectors.toCollection(ArrayList::new));

    Map<String, String> testLevelFallback =
        filterKnownKeys(context.getCurrentXmlTest().getAllParameters());
    if (!testLevelFallback.isEmpty()) {
      values.add(testLevelFallback);
    }
    return values;
  }

  private Map<String, String> filterKnownKeys(Map<String, String> source) {
    Map<String, String> filtered = new LinkedHashMap<>();
    for (String key : KNOWN_KEYS) {
      String value = source.get(key);
      if (value != null) {
        filtered.put(key, value);
      }
    }
    return filtered;
  }
}
