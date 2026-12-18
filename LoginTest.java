import org.testng.Assert;
import org.testng.annotations.*;

public class LoginTest {

    User user;

    @BeforeClass
    public void beforeLoginTest() {
        user = new User();
        System.out.println("\n===== LOGIN MODULE STARTED =====");
    }

    @Test(priority = 1)
    public void invalidUsernameTest() {
        user.setUsername("wrong");
        user.setPassword("deep");

        System.out.println("Testing Invalid Username");

        Assert.assertFalse(user.login(user.getUsername(), user.getPassword()));
    }

    @Test(priority = 2)
    public void invalidPasswordTest() {
        user.setUsername("tuffy");
        user.setPassword("wrong");

        System.out.println("Testing Invalid Password");

        Assert.assertFalse(user.login(user.getUsername(), user.getPassword()));
    }

    @Test(priority = 3)
    public void validLoginTest() {
        user.setUsername("tuffy");
        user.setPassword("deep");

        System.out.println("Testing Valid Login");

        Assert.assertTrue(user.login(user.getUsername(), user.getPassword()));
    }

    @AfterClass
    public void afterLoginTest() {
        System.out.println("===== LOGIN MODULE COMPLETED =====");
    }
}