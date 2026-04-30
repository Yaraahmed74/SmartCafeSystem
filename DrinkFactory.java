interface Drink {
    void prepare();
}

class Coffee implements Drink {
    public void prepare() {
        System.out.println("Preparing Coffee");
    }
}

class Tea implements Drink {
    public void prepare() {
        System.out.println("Preparing Tea");
    }
}

class Juice implements Drink {
    public void prepare() {
        System.out.println("Preparing Juice");
    }
}

interface DrinkFactory {
    Drink createDrink();
}

class CoffeeFactory implements DrinkFactory {
    public Drink createDrink() {
        return new Coffee();
    }
}

class TeaFactory implements DrinkFactory {
    public Drink createDrink() {
        return new Tea();
    }
}

class JuiceFactory implements DrinkFactory {
    public Drink createDrink() {
        return new Juice();
    }
}