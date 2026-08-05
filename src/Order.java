public class Order {
    private final String id;
    private final String dishName;
    private final int quantity;
    private final OrderStatus status;

    public Order(String id, String dishName, int quantity, OrderStatus status) {
        this.id = id;
        this.dishName = dishName;
        this.quantity = quantity;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getDishName() {
        return dishName;
    }

    public int getQuantity() {
        return quantity;
    }

    public OrderStatus getStatus() {
        return status;
    }
}
