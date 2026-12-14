package RestaurantOrderManagement;

public class RestaurentOrder {
    private int orderId;
    private String customerName , food;
    private double price;

    public RestaurentOrder(int orderId, String customerName, String food, double price) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.food = food;
        this.price = price;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getFood() {
        return food;
    }

    public void setFood(String food) {
        this.food = food;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Order[ "+ orderId  +" " + customerName  + " " + food  + " " +  price + " ]";
    }
}
