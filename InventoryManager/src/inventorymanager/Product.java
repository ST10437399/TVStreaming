
package inventorymanager;


public class Product {
    private String name;
    private final int productId;
    private double price;
    private int quantityInStock;

    public Product(String name, int productId, double price, int quantityInStock) {
        this.name = name;
        this.productId = productId;
        this.price = price;
        this.quantityInStock = quantityInStock;
    }

    // Getters and Setters 
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getProductId() {
        return productId;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantityInStock() {
        return quantityInStock;
    }

    public void setQuantityInStock(int quantityInStock) {
        this.quantityInStock = quantityInStock;
    }

    // Method to display product information
    public void displayInfo() {
        System.out.println("Product Report");
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: $" + price);
        System.out.println("Quantity in Stock: " + quantityInStock);
    }
}
    

