package RestaurantOrderManagement;

public class RestuarentDemo {
    static void main() {
        LinkedQueue<RestaurentOrder> orders = new LinkedQueue<>();
        orders.enqueue(new RestaurentOrder(1,"Abdikarim" , "Pasta" , 5));
        orders.enqueue(new RestaurentOrder(2,"Mohamed" , "pizza" , 8));
        orders.enqueue(new RestaurentOrder(3,"Salad" , "chicken" , 3));
        System.out.println("All orders: " + orders.size());
        //display orders
        System.out.println("display orders: ");
        orders.display();
        System.out.println(" ");
        System.out.println("first order: ");
        System.out.println(orders.first());
        System.out.println(" ");
        System.out.println("processed order: ");
        System.out.println(orders.dequeue());
        System.out.println(" ");
        System.out.println("Remaining orders:");
        System.out.println(orders.size());
        System.out.println(" ");
        System.out.println("Next process: ");
        System.out.println(orders.first());
        System.out.println("--------------");
        System.out.println("ast order:");
        System.out.println(orders.last());
        System.out.println(" ");
        System.out.println("Clear orders:");
        orders.clear();
        System.out.println(" ");
        System.out.println("remaining orders:");
        System.out.println(orders.size());

    }
}
