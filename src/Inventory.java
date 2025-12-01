import java.util.ArrayList;
import javafx.scene.control.Label;

public class Inventory {
	// Name: Motasem Nabil Ali
	// ID: 1210341

	// the class data fields
	private ArrayList<Item> inventory;
	private String category;

	Label error;

	// constructor of the class
	public Inventory(String category) {
		this.category = category;
		inventory = new ArrayList<Item>();
	}

	// add a new item without a brand
	public void newItem(String type, int quantity, double price) {
		if (findItem(type, true) == -1) {
			inventory.add(new Item(type).setQuantity(quantity).setPrice(price));
		}
	}

	// add a new item with a brand
	public void newItem(String brand, String type, int quantity, double price) {
		if (findItem(type, true, brand) == -1)
			inventory.add(new Brand(brand, type).setQuantity(quantity).setPrice(price));
	}

	// set the quantity of the chosen item //from START
	public void setQuantity(String type, int quantity) {
		if (findItem(type, false) != -1) {
			for (int i = 0; i < inventory.size(); i++) {
				if (inventory.get(i).getType().equals(type))
					inventory.get(i).setQuantity(quantity);
			}
		}

	}

	// set the quantity of the chosen brand item //from START
	public void setQuantity(String brand, String type, int quantity) {
		if (findItem(type, false, brand) != -1) {
			for (int i = 0; i < inventory.size(); i++) {
				Item item = inventory.get(i);
				if (item.getType().equals(type) && item instanceof Brand && ((Brand) item).getBrand().equals(brand))
					inventory.get(i).setQuantity(quantity);
			}
		}
	}

	// set the price to the chosen item
	public void setPrice(String type, double price) {
		if (findItem(type, false) != -1) {
			for (int i = 0; i < inventory.size(); i++) {
				if (inventory.get(i).getType().equals(type))
					inventory.get(i).setPrice(price);
			}
		}
	}

	// set the price to the chosen brand item
	public void setPrice(String brand, String type, double price) {
		if (findItem(type, false, brand) != -1) {
			for (int i = 0; i < inventory.size(); i++) {
				Item item = inventory.get(i);
				if (item.getType().equals(type) && item instanceof Brand && ((Brand) item).getBrand().equals(brand))
					inventory.get(i).setPrice(price);
			}
		}
	}

	// get the quantity of the chosen item
	public int getQuantity(String type) {
		if (findItem(type, false) != -1) {
			for (int i = 0; i < inventory.size(); i++) {
				if (inventory.get(i).getType().equals(type))
					return inventory.get(i).getQuantity();
			}
		}
		return -1;
	}

	// get the quantity of the chosen brand item
	public int getQuantity(String brand, String type) {
		if (findItem(type, false, brand) != -1) {
			for (int i = 0; i < inventory.size(); i++) {
				Item item = inventory.get(i);
				if (item.getType().equals(type) && item instanceof Brand && ((Brand) item).getBrand().equals(brand))
					return inventory.get(i).getQuantity();
			}
		}
		return 0;
	}

	// get the quantity of the chosen item
	public double getPrice(String type) {
		if (findItem(type, false) != -1) {
			for (int i = 0; i < inventory.size(); i++) {
				if (inventory.get(i).getType().equals(type))
					return inventory.get(i).getPrice();
			}
		}
		return Double.NaN;
	}

	// get the quantity of the chosen brand item
	public double getPrice(String brand, String type) {
		if (findItem(type, false, brand) != -1) {
			for (int i = 0; i < inventory.size(); i++) {
				Item item = inventory.get(i);
				if (item.getType().equals(type) && item instanceof Brand && ((Brand) item).getBrand().equals(brand))
					return inventory.get(i).getPrice();
			}
		}
		return Double.NaN;
	}

	// change the quantity of the chosen item
	public void update(String type, int qtyIncrease) {
		if (findItem(type, false) != -1) {
			for (int i = 0; i < inventory.size(); i++) {
				if (type.equals(inventory.get(i).getType()))
					inventory.get(i).update(qtyIncrease);
			}

		}
	}

	// change the quantity of the chosen item
	public void update(String brand, String type, int qtyIncrease) {
		if (findItem(type, false, brand) != -1) {
			for (int i = 0; i < inventory.size(); i++) {
				Item item = inventory.get(i);
				if (item.getType().equals(type) && item instanceof Brand && ((Brand) item).getBrand().equals(brand))
					inventory.get(i).update(qtyIncrease);
			}
		}
	}

	// change the item price
	public void update(String type, double adjustmentFactor) {
		if (findItem(type, false) != -1) {
			for (int i = 0; i < inventory.size(); i++) {
				if (type.equals(inventory.get(i).getType()))
					inventory.get(i).update(adjustmentFactor);
			}

		}
	}

	// change the brand item price
	public void update(String brand, String type, double adjustmentFactor) {
		if (findItem(type, false, brand) != -1) {
			for (int i = 0; i < inventory.size(); i++) {
				Item item = inventory.get(i);
				if (item.getType().equals(type) && item instanceof Brand && ((Brand) item).getBrand().equals(brand))
					inventory.get(i).update(adjustmentFactor);
			}

		}
	}

	// Creating the delete method for the second fase.......
	public void delete(String type) {
		if (findItem(type, false) != -1) {
			for (int i = 0; i < inventory.size(); i++) {
				if (!inventory.get(i).equals(null)) {
					if (inventory.get(i).getType().equals(type)) {
						inventory.remove(i);
					}
				}
			}
		}
	}

	public void delete(String brand, String type) {
		if (findItem(type, false, brand) != -1) {
			for (int i = 0; i < inventory.size(); i++) {
				if (!inventory.get(i).equals(null)) {
					Item item = inventory.get(i);
					if (item.getType().equals(type) && item instanceof Brand && ((Brand) item).getBrand().equals(brand))
						inventory.remove(i);
				}
			}
		}
	}

	// find the chosen item if its exists or not
	private int findItem(String type, boolean warningIfFound) {
		int index = -1;
		int itemsFound = 0;
		for (int i = 0; i < inventory.size(); i++) {
			if (!inventory.get(i).equals(null)) {
				if (inventory.get(i).getType().equals(type)) {
					index = i;
					itemsFound++;
				}
			}
		}
		if (itemsFound == 0 && !warningIfFound) {
			error = new Label("Cannot find" + " " + type);
		}
		if (itemsFound > 0 && warningIfFound) {
			error = new Label(type + " alrady exists");
		}
		if (itemsFound > 1) {
			error = new Label("Found more than one brand " + inventory.get(index).getType());
		}
		if (itemsFound == 1) {
			return index;
		} else
			return -1;
	}

	// find the chosen brand item if its exists or not
	private int findItem(String type, boolean warningIfFound, String brand) {
		int index = -1;
		int itemsFound = 0;
		for (int i = 0; i < inventory.size(); i++) {
			Item item = inventory.get(i);
			if (item.getType().equals(type) && item instanceof Brand && ((Brand) item).getBrand().equals(brand)) {
				index = i;
				itemsFound++;
			}
		}
		if (itemsFound == 0 && !warningIfFound) {
			error = new Label("Cannot find " + brand + " " + type);
		}
		if (itemsFound > 0 && warningIfFound) {
			error = new Label(brand + " " + type + " alrady exists");
		}
		if (itemsFound == 1) {
			return index;
		} else
			return -1;
	}

	// method to print the report of the stock market
	public String stockReport() {
		double total = 0;
		String str = "";
		for (int i = 0; i < inventory.size(); i++) {
			Item item = inventory.get(i);
			total += item.getPrice() * item.getQuantity();
			if (item instanceof Brand)
				str += (((Brand) item).getBrand() + " " + item.getType() + " - in stock: " + item.getQuantity()
						+ ", price: $" + item.getPrice() + "\n");
			else
				str += (item.getType() + " - in stock: " + item.getQuantity() + ", price: $" + item.getPrice() + "\n");
		}
		str += ("total value: $" + total + "\n");//concatenate the lines above with the total value too add it at once to the report
		return str;
	}

	//item for calling the private findItem method and search for  the specified item
	public Item searchForItem(String type) {
		if (findItem(type, false) != -1) {
			for (int i = 0; i < inventory.size(); i++) {
				if (type.equals(inventory.get(i).getType()))
					return inventory.get(i);
			}
		}
		return null;
	}
	//item for calling the private findItem method and search for  the specified brand item
	public Item searchForItem(String brand, String type) {
		if (findItem(type, false, brand) != -1) {
			for (int i = 0; i < inventory.size(); i++) {
				Item item = inventory.get(i);
				if (item.getType().equals(type) && item instanceof Brand && ((Brand) item).getBrand().equals(brand))
					return inventory.get(i);
			}
		}
		return null;
	}
}
