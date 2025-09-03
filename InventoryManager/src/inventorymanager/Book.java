
package inventorymanager;


public class Book extends Product {
    private String author;
    private String genre;

    public Book(String name, int productId, double price, int quantityInStock, String author, String genre) {
        
        super(name, productId, price, quantityInStock); 
        this.author = author;
        this.genre = genre;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    
    @Override
    public void displayInfo() {
        super.displayInfo(); 
        System.out.println("Author: " + author);
        System.out.println("Genre: " + genre);
        System.out.println("----------------------");
    }
}
    

