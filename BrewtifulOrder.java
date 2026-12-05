public class BrewtifulOrder {
    public static void main(String[] args) {
        // 1. Basic Black Coffee
        Coffee order1 = new BlackCoffee();
        System.out.printf("Order 1: %s | Total: ₱%.2f%n", order1.getDescription(), order1.getCost());

        // 2. Black Coffee + Milk
        Coffee order2 = new Milk(new BlackCoffee());
        System.out.printf("Order 2: %s | Total: ₱%.2f%n", order2.getDescription(), order2.getCost());

        // 3. Black Coffee + Milk + Caramel Syrup
        Coffee order3 = new CaramelSyrup(new Milk(new BlackCoffee()));
        System.out.printf("Order 3: %s | Total: ₱%.2f%n", order3.getDescription(), order3.getCost());
    }
}
