package sample;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LifecycleCrossMixNegativeProbeTest extends LifecycleScopedVerificationBase {

  @BeforeMethod(alwaysRun = true)
  @Parameters({"providerInput", "expectedInput"})
  public void failOnUnexpectedScopedValue(
      @Optional String providerInput, @Optional String expectedInput) {
    assertEquals(
        providerInput,
        expectedInput,
        "Negative probe expected scoped value mismatch, used to detect cross-scope mix-ups");
  }

  @Test
  public void probe() {
    System.out.println("[LifecycleCrossMixNegativeProbeTest] probe executed");
  }
}
