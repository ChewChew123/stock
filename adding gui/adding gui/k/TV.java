package k;

public class TV extends Product {

	 private String screenType, resolution;
	 private int size;

	    public TV(String name, String productID, double price, int quantity, String screenType, String resolution, int size, String status) {
	        super(name, productID, price, quantity);
	        this.screenType = screenType;
	        this.resolution = resolution;
	        this.size = size;
	        this.status = status;
	    }
	  
	public String getScreenType() {
		return screenType;
	}

	public void setScreenType(String screenType) {
		this.screenType = screenType;
	}

	public String getResolution() {
		return resolution;
	}

	public void setResolution(String resolution) {
		this.resolution = resolution;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}
  
	    @Override
	    public String toString() {
	         return "\n-----TV-----\n"+
	        		"\nItem number		: " + getProductID() +
	    			"\nProduct name		: " + getName() + 
	    			"\nScreen type 		: " + getScreenType() + 
	                "\nResolution		: " + getResolution() + 
	                "\nDisplay size		: " +  getSize()+
	                "\nQuantity available	: " + getQuantity() +
	    			"\nPrice (RM)		: " + getPrice() + 
	    			"\nInventory value (RM)	:" + getInventoryValue() +
	    			"\nProduct status		:"	+ getStatus();
	    }
}
