package inventorymanager;

import inventorymanager.Book;
import inventorymanager.Electronics;
import inventorymanager.Product;
import java.util.Scanner;

public class InventoryManager {
    @SuppressWarnings("FieldMayBeFinal")
    private Product[] inventory; 
    private int productCount;
    private static final int MAX_PRODUCTS = 10;

    public InventoryManager() {
        this.inventory = new Product[MAX_PRODUCTS];
        this.productCount = 0;
    }

    @SuppressWarnings("ConvertToTryWithResources")
    public void run() {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("Inventory Management System");
            System.out.println("1. Add a New Product");
            System.out.println("2. View All Products");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    addProduct(scanner);
                    break;
                case 2:
                    viewAllProducts();
                    break;
                case 3:
                    System.out.println("Exiting application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 3);

        scanner.close();
    }

    private void addProduct(Scanner scanner) {
        if (productCount >= MAX_PRODUCTS) {
            System.out.println("Inventory is full. Cannot add more products.");
            return;
        }

        System.out.println("Select product type:");
        System.out.println("1. Book");
        System.out.println("2. Electronics");
        System.out.print("Enter your choice: ");
        int typeChoice = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter product name: ");
        String name = scanner.nextLine();
        System.out.print("Enter product ID: ");
        
        int id = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Enter price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();
        
        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        switch (typeChoice) {
            case 1:
                System.out.print("Enter author: ");
                String author = scanner.nextLine();
                System.out.print("Enter genre: ");
                String genre = scanner.nextLine();
                inventory[productCount++] = new Book(name, id, price, quantity, author, genre);
                System.out.println("Book added successfully.");
                break;
            case 2:
                System.out.print("Enter brand: ");
                String brand = scanner.nextLine();
                System.out.print("Enter warranty in months: ");
                int warranty = scanner.nextInt();
                scanner.nextLine();
                inventory[productCount++] = new Electronics(name, id, price, quantity, brand, warranty);
                System.out.println("Electronics added successfully.");
                break;
            default:
                System.out.println("Invalid product type.");
        }
    }

    private void viewAllProducts() {
        if (productCount == 0) {
            System.out.println("No products in inventory.");
            return;
        }
        System.out.println("Current Inventory Report");
        for (int i = 0; i < productCount; i++) {
            inventory[i].displayInfo();
        }
    }

    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();
        manager.run();
    }
}