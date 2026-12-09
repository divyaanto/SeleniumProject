package testngpkg;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterizationPg {
	@Parameters("s")
@Test
public void ParaMethod(String s) {
	System.out.println(s);
}
}
