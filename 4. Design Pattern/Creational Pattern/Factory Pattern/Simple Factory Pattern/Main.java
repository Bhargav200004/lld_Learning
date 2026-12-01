
public class Main { // Act as Resturant
    public static void main(String[] args) {
        SimpleBurgerFactory simpleBurgerFactory = new SimpleBurgerFactory();
        Burger1 burger = simpleBurgerFactory.createBurger("Veggie");

        burger.prepare();
    }
}
