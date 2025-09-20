class BeefBurgerFactory extends BurgerFactory {
    @Override
    public Burger createBurger() {
        return new BeefBurger();
    }
}

class VeggieBurgerFactory extends BurgerFactory {
    @Override
    public Burger createBurger() {
        return new VeggieBurger();
    }
}
