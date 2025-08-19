package test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class day4 {

	
	@Test(groups= {"Smoke"})
	public void Home(){
		System.out.println("Personal Loan Through Web Page");
	}
	
	@Test
	public void HomeLoan(){
		System.out.println("Personal Loan Through Mob Page");
	}
	@BeforeTest
	public void HomeLoa(){
		System.out.println(" before Personal Loan Through API web Page");
	}
}
