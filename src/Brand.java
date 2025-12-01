
public class Brand extends Item {
	//Name: Motasem Nabil Ali
	//ID: 1210341
	
	//data fields of the class
	private String brand;

	//constructors of the class
	public Brand() {
		//a super keyword add from JVM by default
	}
	public Brand(String brand, String type) {
		super(type);
		this.brand = brand;
	}
	
	//method to get the brand of the item
	public String getBrand() {
		return brand;
	}
	
}
