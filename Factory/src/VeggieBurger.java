import java.util.UUID;
class VeggieBurger implements Burger {
    private String orderId;
    private int price;
    public VeggieBurger() {
        this.orderId = UUID.randomUUID().toString().substring(0, 8);
        this.price = 1500;
    }
    @Override
    public void prepare() {
        System.out.println("Order #" + orderId + " | Price: " + price + "₸ -> Preparing Veggie Burger...");
    }
    @Override
    public void pack() {
        System.out.println("Order #" + orderId + " | Price: " + price + "₸ -> Packing Veggie Burger...");
    }
}
