public class BigRestaurant {
    public static void main(String[] args) {
        Restaurant chickenRestaurant = new ChickenBurgerRestaurant();
        chickenRestaurant.orderBurger();

        Restaurant veggieRestaurant = new VeggieBurgerRestaurant();
        veggieRestaurant.orderBurger();

    }
}
