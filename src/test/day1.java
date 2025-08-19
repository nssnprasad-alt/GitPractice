package test;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class day1 {
	@Test
	public void demo() {
		System.out.println("Include this app");
	}
	
	@Test(groups= {"Smoke"})
	public void secondTest() {
		System.out.println("Through Mobile app");
	}

}
