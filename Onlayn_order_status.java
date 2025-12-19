enum Status { NEW, SHIPPED, DELIVERED }

class Order {
    Status status = Status.NEW;
    void ship() { status = Status.SHIPPED; }
}

public class OrderApp {
    public static void main(String[] args) {
        Order o = new Order();
        o.ship();
        System.out.println(o.status);
    }
}
