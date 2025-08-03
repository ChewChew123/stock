package k;

public class Refrigerator extends Product {
		
	private String doorDesign, color;
	private int capacity;
	   
	    public Refrigerator(String name, String productID, double price, int quantity, String doorDesign, String color, int capacity, String status) {
	        super(name, productID, price, quantity);
	        this.doorDesign = doorDesign;
	        this.color = color;
	        this.capacity = capacity;
	        this.status = status;
	    }
	    
	    
	public String getDoorDesign() {
		return doorDesign;
	}

	public void setDoorDesign(String doorDesign) {
		this.doorDesign = doorDesign;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	
	    @Override
	    public String toString() {
	    	return  "\n------Refrigerator------\n"+
	    			"\nItem number		: " + getProductID() +
	    			"\nProduct name		: " + getName() + 
	    			"\nDoor Design		: " + getDoorDesign() + 
	                "\nColor			: " + getColor() + 
	                "\nCapacity			: " + getCapacity()+
	                "\nQuantity available	: " + getQuantity() +
	    			"\nPrice (RM)		: " + getPrice() + 
	    			"\nInventory value (RM)	:" + getInventoryValue() +
	    			"\nProduct status		:"	+ getStatus();
	               
	    }
}
