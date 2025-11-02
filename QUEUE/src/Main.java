//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        OrderQueue order = new OrderQueue();
        order.enqueue("Coffe");
        order.enqueue("Ice cream");
        order.enqueue("Water");
        order.enqueue("Tea");
        order.dequeue();
        order.printOrder();
        order.peek();



    }
}