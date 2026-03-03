package sample;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParamPrintTest extends LifecycleScopedVerificationBase {

  @Test
  @Parameters({"env", "user", "timeout"})
  public void printParameters(String env, String user, String timeout) {
    System.out.println(
        "[ParamPrintTest] instance="
            + System.identityHashCode(this)
            + ", env="
            + env
            + ", user="
            + user
            + ", timeout="
            + timeout);
  }
}
