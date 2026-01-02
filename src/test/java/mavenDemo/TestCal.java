package mavenDemo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import Junit_Code.Calculator;

public class TestCal {
	@Test
	public void testPositiveNumber()
	{
		Calculator c=new Calculator();	
		int r=c.add(2, 2);
		Assertions.assertEquals(4, r,"result =>");
	}
	@Test
	public void testNeg()
	{
		Calculator c=new Calculator();
		int r=c.add(-1, 10);
		Assertions.assertEquals(9,r);
	}
	

}
