public abstract class Restaurant {
    public void orderBurger() {
        Burger2 burger2 = createBurger();
        burger2.prepare();
    }

    protected abstract Burger2 createBurger();
}
