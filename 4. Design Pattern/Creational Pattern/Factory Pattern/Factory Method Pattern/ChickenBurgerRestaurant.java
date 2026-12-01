public class ChickenBurgerRestaurant extends Restaurant {
    @Override
    protected Burger2 createBurger() {
        return new ChickenBurger2();
    }

}
