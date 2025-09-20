public class Main {
    public static void main(String[] args) {
        BurgerFactory beefFactory = new BeefBurgerFactory();
        BurgerFactory veggieFactory = new VeggieBurgerFactory();
        Burger beefBurger = beefFactory.createBurger();
        Burger veggieBurger = veggieFactory.createBurger();
        beefBurger.prepare();
        beefBurger.pack();
        veggieBurger.prepare();
        veggieBurger.pack();
    }
}