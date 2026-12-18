 import java.util.ArrayList;

public class Products {

    private ArrayList<String> cart = new ArrayList<>();

    public void addProduct(String product) {
        cart.add(product);
    }

    public boolean removeProduct(String product) {
        return cart.remove(product);
    }

    public int getCartSize() {
        return cart.size();
    }
}