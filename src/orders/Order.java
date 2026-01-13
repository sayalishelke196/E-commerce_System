package orders;

import java.util.Date;
import cart.shoppingcart;

public class Order {

    private static int counter = 1000;
    private String orderId;
    private Date orderDate;

    public Order() {
        this.orderId = "ORD" + counter++;
        this.orderDate = new Date();
    }

    public double generateBill(shoppingcart cart) {
        return cart.getTotal() * 1.18;
    }

    public String getOrderId() {
        return orderId;
    }

    public Date getOrderDate() {
        return orderDate;
    }
}
