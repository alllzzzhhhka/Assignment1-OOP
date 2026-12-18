package coffeeshop;

public class Product {
    private String name;
    private double price;
    private int stock;
    private static int productCount = 0;

    public Product() {
        this("Coffee", 1000, 0);
    }

    public Product(String name, double price, int stock) {
        setName(name);
        setPrice(price);
        setStock(stock);
        productCount++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (!Double.isFinite(price) || price <= 0) {
            throw new IllegalArgumentException("Price must be positive.");
        }
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative.");
        }
        this.stock = stock;
    }

    public double calculateStockValue() {
        return price * stock;
    }

    public boolean sell(int quantity) {
        if (quantity <= 0 || quantity > stock) {
            return false;
        }
        stock -= quantity;
        return true;
    }

    public static int getProductCount() {
        return productCount;
    }
}
