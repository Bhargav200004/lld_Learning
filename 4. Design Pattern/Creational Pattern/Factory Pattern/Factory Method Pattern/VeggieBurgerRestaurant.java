public class VeggieBurgerRestaurant extends Restaurant {
    @Override
    protected Burger2 createBurger() {
        return new VeggieBurger2();
    }
}
