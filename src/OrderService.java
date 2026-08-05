import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private static final List<String> DISHES = List.of(
            "Festivalburger",
            "Sprøde fritter",
            "Vegansk bowl"
    );
    private static final int MAX_ORDERS = 10;

    private final List<Order> orders = new ArrayList<>();
    private int nextOrderId = 1;

    public List<String> getDishes() {
        return DISHES;
    }

    public boolean canAcceptMoreOrders() {
        return orders.size() < MAX_ORDERS;
    }

    public Order createOrder(int dishChoice, int quantity) {
        if (!canAcceptMoreOrders()) {
            throw new IllegalStateException("Der kan højst gemmes ti bestillinger.");
        }

        if (dishChoice < 1 || dishChoice > DISHES.size()) {
            throw new IllegalArgumentException("Ugyldig ret. Vælg 1, 2 eller 3.");
        }

        if (quantity < 1) {
            throw new IllegalArgumentException("Ugyldigt antal. Indtast et positivt heltal.");
        }

        Order order = new Order(
                String.format("ORD-%03d", nextOrderId++),
                DISHES.get(dishChoice - 1),
                quantity,
                OrderStatus.MODTAGET
        );
        orders.add(order);
        return order;
    }

    public List<Order> getOrders() {
        return List.copyOf(orders);
    }
}
