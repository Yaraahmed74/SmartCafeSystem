class Order {
    private String drinkType;
    private int quantity;

    public Order(String drinkType, int quantity) {
        this.drinkType = drinkType;
        this.quantity = quantity;
    }

    public Order clone() {
        return new Order(this.drinkType, this.quantity);
    }

    public void show() {
        System.out.println(quantity + " x " + drinkType);
    }
}