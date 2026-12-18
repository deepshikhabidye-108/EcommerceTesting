import org.testng.Assert;
import org.testng.annotations.*;

public class RegistrationTest {

    User user;

    @BeforeClass
    public void beforeRegistrationTest() {
        user = new User();
        System.out.println("\n===== REGISTRATION MODULE STARTED =====");
    }

    @Test(priority = 1)
    public void validRegistrationTest() {
        user.setUsername("student");
        user.setPassword("12345");

        System.out.println("Registering User: student");

        Assert.assertTrue(user.register(user.getUsername(), user.getPassword()));

        System.out.println("Registration Successful!");
    }

    @Test(priority = 2)
    public void blankRegistrationTest() {
        user.setUsername("");
        user.setPassword("");

        System.out.println("Testing Blank Registration");

        Assert.assertFalse(user.register(user.getUsername(), user.getPassword()));

        System.out.println("Registration Failed: Fields cannot be blank!");
    }

    @AfterClass
    public void afterRegistrationTest() {
        System.out.println("===== REGISTRATION MODULE COMPLETED =====");
    }
}