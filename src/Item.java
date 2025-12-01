
public class Item implements Comparable<Item>{
	//Name: Motasem Nabil Ali
	//ID: 1210341
	
	//data fields of the class
	private String type;
	private int quantity;
	private double price;
	
	//constructors of the class
	public Item() {
		
	}
	
	public Item(String type) {
		this.type = type;
	}

	//returns the item with new quantity
	public Item setQuantity(int quantity) {
		this.quantity = quantity;
		return this;
	}
	
	//returns the item with new priceS
	public Item setPrice(double price) {
		this.price = price;
		return this;
		
	}
	
	//getters for the data fields 
	public String getType() {
		return type;
	}
	public int getQuantity() {
		return quantity;
	}
	public double getPrice() {
		return price;
	}
	
	//method to increase the quantity of the item
	public Item update(int qtyIncrease) {
		this.quantity += qtyIncrease;
		return this;
	}
	
	//method to increase the price of total by a percentage 
	public Item update(double adjustmentFactor) {
		this.price *= (1+adjustmentFactor);
		return this;
	}
	
	//method to compare two object objects by its price
	@Override
	public int compareTo(Item o) {
		return (int)(this.price - o.getPrice());
	}
}
