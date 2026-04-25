package Pro1;
import org.testng.Assert;
import org.testng.annotations.Test;
public class FirstTest {
	@Test
	 public void testPass() {
	 Assert.assertEquals(First.display(55), "pass");
	 }
	 @Test
	 public void testFail() {
	 Assert.assertEquals(First.display(35), "fail");
	 }
	 @Test
	 public void testInvalid() {
	 Assert.assertEquals(First.display(-5), "invalid");
	 }

}
