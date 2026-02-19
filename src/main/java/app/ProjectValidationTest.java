package app;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ProjectValidationTest {
   @Test
	public void additionTest() {
	   int a=10;
	   int b=6;
	    
	   int actual =a+b;
	   int expected =16;
	   Assert.assertEquals(actual, expected,"Addtion failed");
	   Assert.assertTrue(expected>0,"Expected should be positive");
	   Assert.assertNotNull("TestNG","Value should not be null");
	   
	   System.out.println("additionTest PASSED");
	   
   }
}
