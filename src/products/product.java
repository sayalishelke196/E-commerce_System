package products;

public abstract class product {
    protected String id;
    protected String name;
    protected double price;

    public product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public abstract double calculateDiscount();

    public double finalPrice() {
        return price - calculateDiscount();
    }

    // ✅ ADDED (SAFE)
    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
}
