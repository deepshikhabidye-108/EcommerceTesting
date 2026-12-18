import org.testng.Assert;
import org.testng.annotations.*;

public class LogoutTest {

    User user;

    @BeforeClass
    public void beforeLogoutTest() {
        user = new User();
        user.setUsername("tuffy");
        user.setPassword("deep");

        user.login(user.getUsername(), user.getPassword());

        System.out.println("\n===== LOGOUT MODULE STARTED =====");
    }

    @Test
    public void successfulLogoutTest() {
        System.out.println("User is logged in.");

        Assert.assertTrue(user.logout());

        System.out.println("Result: Logout Successful!");
    }

    @AfterClass
    public void afterLogoutTest() {
        System.out.println("===== LOGOUT MODULE COMPLETED =====");
    }
}