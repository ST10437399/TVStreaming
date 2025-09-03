
package inventorymanager;


public class Electronics extends Product {
     private String brand;
    private int warrantyInMonths;

    public Electronics(String name, int productId, double price, int quantityInStock, String brand, int warrantyInMonths) {
        
        super(name, productId, price, quantityInStock);
        this.brand = brand;
        this.warrantyInMonths = warrantyInMonths;
    }

    public String getBrand() {
        return brand;
    }

    public int getWarrantyInMonths() {
        return warrantyInMonths;
    }

    
    public void displayInfo() {
        super.displayInfo(); 
        System.out.println("Brand: " + brand);
        System.out.println("Warranty (months): " + warrantyInMonths);
        System.out.println("----------------------");
    }
}
    

