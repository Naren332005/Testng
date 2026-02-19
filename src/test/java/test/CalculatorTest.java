package test;

import org.testng.Assert; 

import org.testng.annotations.Test; 

import app.Calculator; 
 

public class CalculatorTest { 

 

    @Test 

    public void testAdd() { 

        Calculator cal = new Calculator(); 

        int result = cal.add(10, 5); 

        Assert.assertEquals(result, 15, "Add result should be 15"); 

    } 

 

    @Test 

    public void testSubtract() { 

        Calculator cal = new Calculator(); 

        int result = cal.subtract(10, 5); 

        Assert.assertEquals(result, 5, "Subtract result should be 5"); 

    } 

} 