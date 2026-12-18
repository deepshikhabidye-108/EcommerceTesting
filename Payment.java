public class Payment {

    public boolean makePayment(double amount) {
        if (amount > 0) {
            return true;
        }
        return false;
    }
}