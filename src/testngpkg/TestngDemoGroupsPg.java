package testngpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestngDemoGroupsPg {
	@BeforeTest
	public void setUp() {
		System.out.println("browser open");
	}
@BeforeMethod
public void urlLaoding(){
System.out.println("url opening");	
}
@Test(priority=2, enabled = true)//first priority 0 will test,then 1,2//disabled-enabled=false
public void test1() {
	System.out.println("Test 1");
}
@Test(priority=1, invocationCount = 3, groups = "sanity")//3 times tested
public void test2() {
	System.out.println("Test 2");
}
//@Test(dependsOnMethods = "test1")
@Test( groups = {"smoke","sanity"})//depends on test1
public void test3() {
	System.out.println("Test 3");
}
@Test(groups = "smoke")
public void test4() {
	System.out.println("Test 4");
}
@AfterMethod
public void aftMthd() {
	System.out.println("Report & Proof");
}
@AfterTest
public void tearDown() {
	System.out.println("close browser");
}
}
