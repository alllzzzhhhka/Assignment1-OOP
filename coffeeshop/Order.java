package coffeeshop;

public class Order {
    private String productName;
    private int quantity;
    private double unitPrice;
    private boolean paid;

    public Order() {
        this("Coffee", 1, 1000, false);
    }

    public Order(String productName, int quantity, double unitPrice, boolean paid) {
        setProductName(productName);
        setQuantity(quantity);
        setUnitPrice(unitPrice);
        setPaid(paid);
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        this.productName = productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive.");
        }
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        if (!Double.isFinite(unitPrice) || unitPrice <= 0) {
            throw new IllegalArgumentException("Unit price must be positive.");
        }
        this.unitPrice = unitPrice;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public double calculateTotal() {
        return quantity * unitPrice;
    }

    public void pay() {
        paid = true;
    }
}
