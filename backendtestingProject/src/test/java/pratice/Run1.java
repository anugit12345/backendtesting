package pratice;

import org.testng.annotations.Test;

import static  com.backend.testing.A.*;//static import
  //import com.backend.testing.A;
public class Run1 {

	//2ways create object ans access
	//As it is statuc instead of creating an object directly access method using class name
		@Test
		public void sampleTest()
		{
			
			a().b().c().d();
			
			
	}


}


