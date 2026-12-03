package pos;

import java.util.ArrayList;

import ecs100.UI;
/**
 * This is where all the sales will be process and recorded.
 * 
 * @author Frankie
 * @version 1.0
 * @since 1.0
 */

public class SalesManagement {
	
	/**
	 * record how many transaction has been made
	 */
	int sale = 0;
	/**
	 * store the item will be purchased
	 */
	private ArrayList<Product> cart = new ArrayList<>();
	/**
	 * record all the transaction details
	 */
	private ArrayList<Sale> salesList = new ArrayList<>();
	
	
	/**
	 * add product p into the cart
	 * @param product p
	 */
	public void addToCart(Product p) {

		String ID = p.getId();
		int found = findCertainItem(ID, 1);
		if (found != -1) {
			cart.get(found).setStock(cart.get(found).getStock() + p.getStock());
		} else {
			this.cart.add(p);
		}
	}
	
	/**
	 * remove product p from the cart
	 * @param p
	 */
	public void removeFromCart(String p) {
		int choice = UI.askInt("remove all(1) or remove some(2)");
		int found = findCertainItem(p, 1);
		if (choice == 1 && found != -1) {
			cart.remove(found);
			UI.println("item removed");
		} else if (choice == 2 && found != -1) {
			int reduce = UI.askInt("how many of this product do you want");
			cart.get(found).setStock(reduce);
		}
	}
	
	/**
	 * calculate the total price of the cart
	 * @return total price
	 */
	public double calculatePrice() {
		double total = 0;
		for (int i = 0; i < cart.size(); i++) {
			total = total + (cart.get(i).getPrice() * cart.get(i).getStock());
		}
		return total;
	}
	
	
	/**
	 * record and return the information of this sale
	 * @return
	 */
	public Sale recordSale() {
		sale = sale + 1;
		String name = "sale No." + sale;

		Sale thisOne = new Sale(name);
		thisOne.getSale().addAll(cart);

		salesList.add(thisOne);

		return thisOne;// change
	}
	
	/**
	 * clear all item in cart
	 */
	public void clearCart() {
		cart.clear();
	}
	
	/**
	 * list all items in cart
	 */
	public void listCart() {
		for (int i = 0; i < cart.size(); i++) {
			UI.println(cart.get(i).toString());
		}
	}
	
	/**
	 * get the cart information
	 * @return cart
	 */
	public ArrayList<Product> getCart() {
		return cart;
	}
	
	/**
	 * get the sales inforamtions
	 * @return salesList
	 */
	public ArrayList<Sale> getSalesList() {
		return salesList;
	}
	
	/**
	 * print out all the sales details
	 */
	public void reportSale() {
		for (int i = 0; i < salesList.size(); i++) {
			String detail = salesList.get(i).reportThisSale();
			UI.println(detail);
		}
	}
	
	/**
	 * A algorithm that is frequently used to find the correct item in list
	 * @param ID
	 * @param x
	 * @return index of the the item in list
	 */
	private int findCertainItem(String ID, int x) {
		int found = -1;
		int cartOrSale = x;
		if (cartOrSale == 1) {
			for (int i = 0; i < cart.size(); i++) {
				if (cart.get(i).getId().equals(ID)) {
					found = i;
				}
			}
			return found;
		} else if (cartOrSale == 2) {
			for (int i = 0; i < salesList.size(); i++) {
				if (salesList.get(i).getName().equals(ID)) {
					found = i;
				}
			}
			return found;
		} else {
			return found;
		}
	}
	
	/**
	 * find the item and then proceed refund
	 * @param ID
	 * @param f
	 * @return statues of refund
	 */
	public boolean refund(String ID, int f) {
		boolean Sucesses = false;
		if (f != -1) {
			salesList.get(f).setStatus("Refunded");
			Sucesses = true;
		}
		return Sucesses;

	}

}
