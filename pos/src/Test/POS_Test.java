package Test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import pos.Product;
import pos.SalesManagement;

import pos.Product;

class POS_Test {
    SalesManagement s = new SalesManagement();
    String name = "test";
    String ID = "001";
    double price = 100000;
    int want = 100;

    Product test = new Product(name, ID, price, want);

    @Test
	void testAddItemToCart() {
		s.addToCart(test);
		s.addToCart(test);
		assertTrue(s.getCart().size() == 1);
		s.removeFromCart(ID);
		assertTrue(s.getCart().size() == 0);
	}
	
	@Test
	void testCalculation() {
		s.addToCart(test);
		double answer = 10000000;
		double result = s.calculatePrice();
		assertEquals(answer, result);
	}
	
	@Test
	void testRecordSale() {
		s.addToCart(test);
		s.recordSale();
		assertEquals(s.getSalesList().size(), 1);
		
	}
	
	@Test
	void testListCart() {
		s.addToCart(test);
		System.out.println(s.getCart().get(0).toString());
		assertTrue(s.getCart().get(0).toString().equals("Name: test, ID: 001, Price: $100000.00, Stock: 100"));
	}
	
	@Test
	void testgetCart() {
		s.addToCart(test);
		assertNotNull(s.getCart());
	}
	
	@Test
	void testGetAllSale() {
		s.addToCart(test);
		s.recordSale();
		assertNotNull(s.getSalesList());
	}
	
	@Test
	void testClearCart() {
		s.addToCart(test);
		s.clearCart();
		assertEquals(s.getCart().size(), 0);
	}

}
