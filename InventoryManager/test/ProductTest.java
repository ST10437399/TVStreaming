import inventorymanager.Book;
import inventorymanager.Electronics;
import inventorymanager.Product;
import org.junit.Assert;
import org.junit.Test;

public class ProductTest {

    @Test
    public void testBookConstructorAndGetters() {
        Book book = new Book("The Hobbit", 101, 15.50, 50, "J.R.R. Tolkien", "Fantasy");
        
        Assert.assertEquals("The Hobbit", book.getName());
        Assert.assertEquals(101, book.getProductId());
        Assert.assertEquals(15.50, book.getPrice(), 0.01);
        Assert.assertEquals(50, book.getQuantityInStock());
        Assert.assertEquals("J.R.R. Tolkien", book.getAuthor());
        Assert.assertEquals("Fantasy", book.getGenre());
    }

    @Test
    public void testElectronicsSetters() {
        Electronics tv = new Electronics("LG TV", 201, 500.00, 10, "LG", 24);

        tv.setPrice(450.00);
        Assert.assertEquals(450.00, tv.getPrice(), 0.01);

        tv.setQuantityInStock(8);
        Assert.assertEquals(8, tv.getQuantityInStock());
    }

    @Test
    public void testInheritance() {
        Book book = new Book("The Lord of the Rings", 102, 25.00, 30, "J.R.R. Tolkien", "Fantasy");
        
        Assert.assertTrue(book instanceof Product);
    }
    
    @Test
    public void testInformationHiding() {
        Book book = new Book("1984", 103, 10.00, 20, "George Orwell", "Dystopian");
        
        Assert.assertNotEquals(9.99, book.getPrice(), 0.01);
    }
}