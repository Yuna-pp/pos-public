package pos;
import java.util.ArrayList;

/**
 * This is how a sale is recorded
 * 
 * @author Frankie & Tilson
 * @version 1.0
 * @since 1.0
 */

public class Sale {
	/**
	 * a name for the sale that is generated
	 */
	private String name;
	/**
	 * used for determine status
	 */
	private String status = "Sold";
	/**
	 * record all the product sold
	 */
	private ArrayList<Product> oneSale = new ArrayList<>();
	
	/**
	 * The payment associated with this sale.
	 */
	private Payment payment;
	
	/**
	 * constructor
	 * @param name
	 */
	public Sale(String name) {
		this.name = name;
	}
	
	/**
	 * set name for sale
	 * @param n
	 */
	public void setName(String n) {
		this.name = n;
	}
	
	/**
	 * add new product p into detail
	 * @param p
	 */
	public void addSale(Product p) {
		oneSale.add(p);
	}
	
	/**
	 * recall the name of this sale
	 * @return name
	 */
	public String getName() {
		return name;
	}
	
	
	/**
	 * recall all the product details in the sale
	 * @return oneSale
	 */
	public ArrayList<Product> getSale() {
		return oneSale;
	}
	
	/**
	 * Sets the payment associated with this sale.
	 *
	 * @param payment the payment for this sale
	 */
	public void setPayment(Payment payment) {
	    this.payment = payment;
	}

	/**
	 * Gets the payment associated with this sale.
	 *
	 * @return the payment for this sale
	 */
	public Payment getPayment() {
	    return payment;
	}
	
	/**
	 * set refund status s
	 * defult as sold
	 * @param s
	 */
	public void setStatus(String s) {
		status = s;
	}
	
	/**
	 * recall the status
	 * @return status
	 */
	public String getStatus() {
		return status;
	}
	
	/**
	 * report all the infos about a single sale in a readable format
	 * @return string detail
	 */
	public String reportThisSale() {
		String detail = "-------" + name + "-------" + "\n";
		String end = "------------------" + "\n";
		for (int i = 0; i < oneSale.size(); i++) {
			String itemDetail = oneSale.get(i).toString();
			detail = detail + itemDetail + "\n";
		}
//		detail = detail + "Status : " + status + "\n";
		detail = detail + end;
		return detail;
		
	}
	
	
}
