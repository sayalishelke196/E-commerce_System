package products;

public class ClothingProduct extends product {

    public ClothingProduct(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public double calculateDiscount() {
        return price * 0.15;
    }
}
