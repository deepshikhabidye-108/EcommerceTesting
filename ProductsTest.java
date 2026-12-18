import org.testng.Assert;
import org.testng.annotations.*;

public class ProductsTest {

    Products products;

    @BeforeClass
    public void beforeProductsTest() {
        products = new Products();
        System.out.println("\n===== PRODUCTS MODULE STARTED =====");
    }

    @Test(priority = 1)
    public void addProductTest() {
        System.out.println("Available Product: Laptop");

        products.addProduct("Laptop");

        System.out.println("Product Added: Laptop");
        System.out.println("Cart Contents: " + products.getCartSize());

        Assert.assertEquals(products.getCartSize(), 1);
    }

    @Test(priority = 2)
    public void removeProductTest() {
        System.out.println("Removing Product: Laptop");

        products.removeProduct("Laptop");

        System.out.println("Product Removed: Laptop");
        System.out.println("Cart Contents: " + products.getCartSize());

        Assert.assertEquals(products.getCartSize(), 0);
    }

    @AfterClass
    public void afterProductsTest() {
        System.out.println("===== PRODUCTS MODULE COMPLETED =====");
    }
}