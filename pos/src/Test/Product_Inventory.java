package Test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import pos.Main;
import pos.Product;

class Product_Inventory {
	
    @Test
    void testGetters() {

        Product p = new Product("Apple", "P01", 2.50, 100);

        assertEquals("Apple", p.getName());
        assertEquals("P01", p.getId());
        assertEquals(2.50, p.getPrice());
        assertEquals(100, p.getStock());
    }

	@Test
	void testAddproductToList() {

		Main m = new Main();

		String testName = "Apple";
		String testId = "P01";
		double testPrice = 100.0;
		int testStock = 100;

		m.addproductToList(testName, testId, testPrice, testStock);

		Product p = m.getProducts().get(0);
		assertEquals("Apple", p.getName());
		assertEquals("P01", p.getId());
		assertEquals(100.0, p.getPrice());
		assertEquals(100, p.getStock());
	}
	
	@Test
    void searchWhenProductExists() {
     
        Main m = new Main();
        m.addproductToList("Apple", "P01", 100.0, 100);

   
        m.searchProductFromList("P01");
        
   
        Product p = m.getProducts().get(0);
        assertEquals("Apple", p.getName());
        assertEquals("P01", p.getId());
    }

	@Test
	void searchWhenProductDoesNotExist() {

		String name = "Apple";
		String ID = "P01";
		double price = 100;
		int stock = 100;

		Main m = new Main();

		m.addproductToList(name, ID, price, stock);

		m.searchProductFromList("X99");
	}

}
