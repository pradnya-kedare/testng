package Maven_Testng.Maven_Testng;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;

public class NewTest {
  @Test
  public void f() {
	  
	  System.out.println("This is my test area");
  }
  
  @Test
  public void g() {
	System.out.println("This is my test area 2");  
  }
  @BeforeClass
  public void beforeClass() {
	  System.out.println("This is my precondition area");
  }

  @AfterClass
  public void afterClass() {
	  System.out.println("This is my postconditions area");
  }
  
  @BeforeMethod
  public void beforemethod() {
	  System.out.println("I need a valid application url");
  }
  
  @AfterMethod
  public void aftermethod()
  {
	  System.out.println("close the application url");
  }

}
