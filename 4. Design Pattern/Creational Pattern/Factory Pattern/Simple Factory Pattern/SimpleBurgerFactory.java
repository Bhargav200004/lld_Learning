
public class SimpleBurgerFactory {
    public Burger1 createBurger(String request) {
        Burger1 burger = null;
        if ("Chicken".equalsIgnoreCase(request)) {
            burger = new ChickenBurger1();
        } else if ("Veggie".equalsIgnoreCase(request)) {
            burger = new VeggieBurger1();
        }

        return burger;
    }
}
