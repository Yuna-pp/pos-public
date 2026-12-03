package pos;

/**
 * This class represent a Product Class in our PoS system.  
 * stores product  Name, Id, Price, and Stock quantity. 
 * It provides getters and setter methods for accessing and updating the product entities.
 * 
 * @author Bona Baye
 * @version 1.0
 * @since 1.0
 */

public class Product {
	private String name;
	private String id;
	private double price;
	private int stock;
	
/**
 * Constructor to create product.
 * @param name, product name
 * @param id, product unique Id
 * @param price, product price
 * @param stock, product quantity
 */

	public Product(String name, String id, double price, int stock) {

		this.name = name;
		this.id = id;
		this.price = price;
		this.stock = stock;

	}
	/**
	 * @return the product Name
	 */

	public String getName() {
		return name;
	}
	/**
	 * @return the Product Id
	 */

	public String getId() {
		return id;
	}
	/**
	 * @return the product Price
	 */

	public double getPrice() {
		return price;
	}
	/**
	 * @return the product Stock/quantity
	 */

	public int getStock() {
		return stock;
	}
	
	/**
	 * @param name sets the product Name
	 */

	public void setName(String name) {
		this.name = name;

	}
	/**
	 * @param id sets the product Id
	 */

	public void setId(String id) {
		this.id = id;

	}
	/**
	 * @param price sets the product Price
	 */

	public void setPrice(double price) {
		this.price = price;

	}
	/**
	 * @param stock sets the product quantity
	 */

	public void setStock(int stock) {
		this.stock = stock;

	}
	/**
	 * It return ID, Name, Price, and Quantity of product as string
	 * 
	 * @return returns details of the product
	 */

	@Override
	public String toString() {
	    return String.format(
	        "Name: %s, ID: %s, Price: $%.2f, Stock: %d",
	        name, id, price, stock
	    );
	}
	
	/**
	 * increaseStock method will add returned quantity to existing stock
	 * @param refundQuantity , quantity of item to me returned back to stock.
	 * @see Payement
	 */

	public void increaseStock(int refundQuantity) {
		stock = stock + refundQuantity;
	}

}
