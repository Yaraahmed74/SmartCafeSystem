public class Main {
    public static void main(String[] args) {

        // Singleton
        CafeManager manager = CafeManager.getInstance();
        manager.manage();

        System.out.println("-----");

        // Factory
        DrinkFactory coffeeFactory = new CoffeeFactory();
        Drink coffee = coffeeFactory.createDrink();
        coffee.prepare();

        DrinkFactory teaFactory = new TeaFactory();
        Drink tea = teaFactory.createDrink();
        tea.prepare();

        System.out.println("-----");

        // Prototype
        Order order1 = new Order("Juice", 3);
        Order order2 = order1.clone();

        order1.show();
        order2.show();
    }
}