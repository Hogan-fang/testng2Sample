package sample;

import org.testng.annotations.Test;

public class LifecycleNegativeProbeTest extends LifecycleScopedVerificationBase {

  @Test
  public void probe() {
    System.out.println("[LifecycleNegativeProbeTest] probe executed");
  }
}
