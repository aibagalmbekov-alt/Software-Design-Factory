import java.util.UUID;
class BeefBurger implements Burger {
    private String orderId;
    private int price;
    public BeefBurger() {
        this.orderId = UUID.randomUUID().toString().substring(0, 8);
        this.price = 2000;
    }
    @Override
    public void prepare() {
        System.out.println("Order #" + orderId + " | Price: " + price + "₸ -> Preparing Beef Burger...");
    }
    @Override
    public void pack() {
        System.out.println("Order #" + orderId + " | Price: " + price + "₸ -> Packing Beef Burger...");
    }
}
