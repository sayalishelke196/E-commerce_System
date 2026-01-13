package products;

public class ElectronicProduct extends product {

    public ElectronicProduct(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public double calculateDiscount() {
        return price * 0.10;
    }
}
