import org.testng.Assert;
import org.testng.annotations.*;

public class PaymentTest {

    Payment payment;

    @BeforeClass
    public void beforePaymentTest() {
        payment = new Payment();
        System.out.println("\n===== PAYMENT MODULE STARTED =====");
    }

    @Test(priority = 1)
    public void validPaymentTest() {
        System.out.println("Product Amount: Rs. 15000");
        Assert.assertTrue(payment.makePayment(15000));
        System.out.println("Payment Successful!");
    }

    @Test(priority = 2)
    public void invalidPaymentTest() {
        System.out.println("Testing invalid payment amount...");
        Assert.assertFalse(payment.makePayment(0));
        System.out.println("Payment Failed: Invalid Amount!");
    }

    @AfterClass
    public void afterPaymentTest() {
        System.out.println("===== PAYMENT MODULE COMPLETED =====");
    }
}