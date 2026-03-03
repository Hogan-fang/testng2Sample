package sample;

import static org.testng.Assert.assertEquals;

import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import org.testng.ITestClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.ITestContext;
import org.testng.ITestNGMethod;
import org.testng.annotations.Test;
import org.testng.xml.XmlClass;

public class DataProviderUppercaseTest extends LifecycleScopedVerificationBase {

  private String providerInput;

  @BeforeClass
  public void setProviderInput(ITestContext context) {
    XmlClass scopedXmlClass = resolveScopedXmlClass(context);
    if (scopedXmlClass != null) {
      providerInput = scopedXmlClass.getLocalParameters().get("providerInput");
    }
    if (providerInput == null) {
      providerInput = context.getCurrentXmlTest().getParameter("providerInput");
    }
  }

  private XmlClass resolveScopedXmlClass(ITestContext context) {
    return Arrays.stream(context.getAllTestMethods())
        .map(ITestNGMethod::getTestClass)
        .filter(Objects::nonNull)
        .filter(testClass -> testClass.getRealClass().equals(getClass()))
        .filter(this::ownsInstance)
        .map(ITestClass::getXmlClass)
        .filter(Objects::nonNull)
        .findFirst()
        .orElse(null);
  }

  private boolean ownsInstance(ITestClass testClass) {
    Object[] instances = testClass.getInstances(false);
    if (instances == null) {
      return false;
    }
    return Arrays.stream(instances).anyMatch(instance -> instance == this);
  }

  @DataProvider(name = "uppercaseFromParameter")
  public Object[][] uppercaseFromParameter() {
    String upper = providerInput == null ? null : providerInput.toUpperCase(Locale.ROOT);
    return new Object[][] {{upper}};
  }

  @Test(dataProvider = "uppercaseFromParameter")
  public void shouldUseUppercaseValueFromDataProvider(String upperValue) {
    System.out.println("[DataProviderUppercaseTest] upperValue=" + upperValue);
    String expected = providerInput == null ? null : providerInput.toUpperCase(Locale.ROOT);
    assertEquals(upperValue, expected);
  }
}
