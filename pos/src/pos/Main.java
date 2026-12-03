package pos;

import java.time.LocalDate;

import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

import ecs100.UI;

/**
 * This is the Main Class used for main(PoS) program execution. It it manages
 * Product, Inventory, Sales, Transactions, Payment, Reporting and shopping cart
 * functions. It initializes the ECS100 user interface and provides access to
 * all system features.
 * 
 * @author Bona Baye
 * @version 1.0
 * @since 1.0
 */

public class Main {
//	private ArrayList<Staff> staffs = new ArrayList<>();
	private ArrayList<Manager> managers = new ArrayList<>();
	/**
	 * Registers Products lists in the system
	 */
	private ArrayList<Product> products = new ArrayList<>();
	/**
	 * Registers Sales Report lists in the system
	 */
	private SalesReport salesReport = new SalesReport();
	/**
	 * Registers Days lists in the system
	 */
	SalesManagement today = new SalesManagement();
	boolean manager = false;
	private Payment lastPayment;
	private Sale lastSale;
	private int paymentId = 0;
	
	public ArrayList<Product> getProducts() {
	    return this.products;
}

	public static void main(String[] args) {
		new Main();
	}

	/**
	 * Initializes the system. Sets ECS100 user interface
	 */

	public Main() {
		UI.initialise();
		testManager();
		Option();
	}

	/**
	 * Sets all the GUI buttons and connects to respective methods
	 */

	private void Option() {
		UI.addButton("Manager Identity", this::IdentityCheck);
		UI.addButton("Add Product", this::addProduct);
		UI.addButton("Remove Product", this::removeProduct);
		UI.addButton("Search Product", this::searchProduct);
		UI.addButton("Update Price", this::updatePrice);
		UI.addButton("Update Stock", this::updateStock);
		UI.addButton("Display Inventory", this::displayInventory);
		UI.addButton("Total Report", this::showTotalReport);
		UI.addButton("Daily Report", this::showDailyReport);
		UI.addButton("Add new item to cart", this::addNewItem);
		UI.addButton("Show current cart total price", this::showCurrentCartTotalPrice);
		UI.addButton("Purchase", this::purchase);
		UI.addButton("Show current cart", this::showCurrentCart);
		UI.addButton("Remove from cart", this::removeFromCart);
		UI.addButton("Item sold report", this::reportSoldItems);
		UI.addButton("Refund", this::refund);

	}

	public void testManager() {
		String name = "a";
		int ID = 1;

		Manager thisOne = new Manager(name, ID);
		managers.add(thisOne);

	}

	public void IdentityCheck() {
		int userID = UI.askInt("what is your ID");
		for (int i = 0; i < managers.size(); i++) {
			if (userID == managers.get(i).getID()) {
				manager = true;
				UI.println("Welcome manager, now you have access to all functions");
			}
		}
	}

	private void addProduct() {
		if (manager == true) {

			String id = UI.askString("ID:");

			for (Product p : products) {
				if (p.getId().equalsIgnoreCase(id)) {
					UI.println("ID already exists.");
					return;
				}
			}

			String name = UI.askString("Name:");
			double price = UI.askDouble("Price:");
			int stock = UI.askInt("Stock:");

			if (price < 0 || stock < 0) {
				UI.println("Price and stock cannot be negative");
				return;
			}
			addproductToList(name, id, price, stock);

		} else {
			UI.println("Acesses Denied");
		}
	}

	public void addproductToList(String name, String id, double price, int stock) {

		Product p = new Product(name, id, price, stock);
		products.add(p);

		UI.println("Product added.");
	}

	/**
	 * Removes a product from the inventory using {@link Product}
	 */

	private void removeProduct() {
		if (manager == true) {
			String id = UI.askString("Enter ID:");

			boolean removed = false;
			for (int i = 0; i < products.size(); i++) {
				Product p = products.get(i);
				if (p.getId().equalsIgnoreCase(id)) {
					products.remove(i);
					removed = true;
					break;
				}
			}

			UI.println("Product removed.");
		} else {
			UI.println("Acesses Denied");
		}
	}

	/**
	 * Searches for a product using its unique ID. {@link Product}
	 */

	private void searchProduct() {

		String ID = UI.askString("Enter ID: ");

		searchProductFromList(ID);

	}

	public void searchProductFromList(String ID) {
		for (Product p : this.products) {
			if (p.getId().equalsIgnoreCase(ID)) {
				UI.println(p);
				return; 
			}
		}
		
		UI.println("This product is not in list");
	}

	/**
	 * Updates the price of an existing product. {@link Product}
	 */

	private void updatePrice() {
		String ID = UI.askString("Enter ID: ");

		for (Product p : this.products) {
			if (p.getId().equalsIgnoreCase(ID)) {

				double newPrice;

				do {
					newPrice = UI.askDouble("Enter price: ");

					if (newPrice < 0) {
						UI.println("Price cannot be negative.");
					}

				} while (newPrice < 0);

				p.setPrice(newPrice);

				UI.println("ID: " + ID + " Price changed to: " + newPrice);
				return;
			}
		}

		UI.println("This product is not in list");
	}

	/**
	 * Updates the stock quantity of a product. {@link product}
	 */

	private void updateStock() {
		if (manager == true) {

			String ID = UI.askString("Enter ID: ");
			for (Product p : this.products) {
				if (p.getId().equalsIgnoreCase(ID)) {
					int quantity = UI.askInt("Enter quantity: ");
					if (quantity < 0) {
						UI.println("Stock cannot be negative");
						return;
					}
					p.setStock(quantity);

					UI.println("ID: " + ID + " Quantity changed to: " + quantity);
					return;

				}

			}

			UI.println("This product is not in list");
		} else {
			UI.println("Acesses Denied");
		}

	}

	/**
	 * Displays all products currently stored in the inventory.
	 * 
	 * {@link product}
	 */
	private void displayInventory() {

		if (products.isEmpty()) {
			UI.println("Inventory is empty.");
			return;
		}

		UI.println("*********Stock Display**********");
		for (Product p : this.products) {
			UI.println(p);
		}
	}

	/**
	 * Displays the Total sales report.
	 * 
	 */

	private void showTotalReport() {
		if (manager == true) {
			salesReport.report();

			boolean export = UI.askBoolean("Export report to TXT? Y/N");

			if (export) {
				saveReport("TotalReport.txt", salesReport.getReportText());
			}
		} else {
			UI.println("Acesses Denied");
		}
	}

	/**
	 * Displays the Total sales report.
	 * 
	 */
	private void showDailyReport() {
		if (manager == true) {
			String input = UI.askString("Enter date (YYYY-MM-DD): ");

			try {
				LocalDate date = LocalDate.parse(input);

				salesReport.reportByDate(date);

				boolean export = UI.askBoolean("Export report to TXT? Y/N");

				if (export) {
					saveReport("DailyReport_" + date + ".txt", salesReport.getDailyReportText(date));
				}

			} catch (Exception e) {
				UI.println("Invalid date format. Please use YYYY-MM-DD.");
			}
		} else {
			UI.println("Acesses Denied");
		}
	}

	private void saveReport(String filename, String content) {
		if (manager == true) {
			try {
				FileWriter writer = new FileWriter(filename);
				writer.write(content);
				writer.close();

				UI.println("Report saved: " + filename);

			} catch (IOException e) {
				UI.println("Failed to save report.");
			}
		} else {
			UI.println("Acesses Denied");
		}
	}

	/**
	 * Adds a product to the shopping cart. Verifies product availability and stock
	 */

	public void addNewItem() {
		int found = -1;

		String want = UI.askString("which product(insert product ID)");
		int quantity = UI.askInt("How much you want");

		if (quantity <= 0) {
			UI.println("Quantity must be greater than 0");
			return;
		}
		for (int i = 0; i < products.size(); i++) {
			if (products.get(i).getId().equalsIgnoreCase(want)) {
				found = i;
			}
		}
		if (found == -1) {
			UI.println("This item do not exist");
			return;
		}
		if (products.get(found).getStock() < quantity) {
			UI.println("this item is not enough");
			return;
		}

		String wantedItemName = products.get(found).getName();
		String ID = products.get(found).getId();
		double price = products.get(found).getPrice();
		int amount = quantity;

		Product tocart = new Product(wantedItemName, ID, price, amount);
		today.addToCart(tocart);
		UI.println("Sucessfully added to cart");

	}

	public void showCurrentCartTotalPrice() {
		UI.println(today.calculatePrice());
	}

	public void purchase() {
		if (today.getCart().isEmpty()) {
			UI.println("Cart is empty");
			return;
		}
		lastSale = today.recordSale();// change
		double total = today.calculatePrice();

		String paymentType = UI.askString("Payment type (Cash/Card): ");

		paymentId++;

		lastPayment = new Payment(paymentId, total, paymentType, "pending");

		lastPayment.confirmPayment();

		lastSale.setPayment(lastPayment);

		// Record the completed payment for sales reports
		salesReport.recordSale(lastPayment);
		for (int i = 0; i < today.getCart().size(); i++) {
			String cartItemID = today.getCart().get(i).getId();
			int sold = today.getCart().get(i).getStock();

			for (int x = 0; x < products.size(); x++) {
				if (products.get(x).getId().equals(cartItemID)) {
					int newStock = products.get(x).getStock() - sold;
					products.get(x).setStock(newStock);
				}
			}
		}
		UI.println(lastPayment.generateReceipt());// change
		UI.println("Thank you for your purchase");
		today.clearCart();
	}

	/**
	 * Lists current items in the cart and prompts the user for an item to remove
	 * from the shopping cart.
	 */

	public void removeFromCart() {
		today.listCart();
		String target = UI.askString("Which item you wish to remove(insert ID)");
		today.removeFromCart(target);

	}

	public void showCurrentCart() {
		today.listCart();
	}

	public void reportSoldItems() {
		today.reportSale();
	}

	/**
	 * Refunds a product from a selected sale. The user enters the sale number and
	 * product ID. The refunded product is returned to inventory and the refund
	 * amount is recorded in the sales report.
	 */
	public void refund() {
		int orderNumber = UI.askInt("Enter sale number");
		for (Sale sale : today.getSalesList()) {
			if (sale.getName().equals("sale No." + orderNumber)) {
				String productId = UI.askString("Enter product ID:");
				for (int i = 0; i < sale.getSale().size(); i++) {
					Product product = sale.getSale().get(i);
					if (product.getId().equals(productId)) {
						UI.println("product found");
						double refundAmount = product.getPrice() * product.getStock();
						for (Product stockProduct : products) {
							if (stockProduct.getId().equals(productId)) {
								stockProduct.increaseStock(product.getStock());
							}
						}
						sale.getSale().remove(i);
						salesReport.recordRefund(refundAmount, LocalDate.now());
						UI.println("refund successful");
						return;
					}
				}
			}
		}
	}

}