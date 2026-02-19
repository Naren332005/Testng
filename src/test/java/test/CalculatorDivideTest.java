package test;

import org.testng.annotations.Test;

import org.testng.Assert;

import app.Calculator;

public class CalculatorDivideTest {
	@Test
public void testDivide() { 



    Calculator cal = new Calculator(); 

    int result = cal.divide(10, 5); 

    Assert.assertEquals(result, 2, "Divide result should be 2"); 

} 

}
