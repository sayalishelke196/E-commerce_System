package products;

public class BookProduct extends product {

    public BookProduct(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public double calculateDiscount() {
        return price * 0.05;
    }
}
