package test;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class day3 {


	@BeforeMethod
	public void home(){
		System.out.println("Home Loan Through Web Page");
	}

	@Test(groups= {"Smoke"})
	public void homeMOb(){
		System.out.println("Home Loan Through Mob Page");
	}
	@Test
	public void homeLoa(){
		System.out.println("Home Loan Through API web Page");
	}

	@AfterTest
	public void carLoa(){
		System.out.println("car Loan Through API web Page");
	}
}
