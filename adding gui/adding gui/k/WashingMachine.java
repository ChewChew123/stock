package k;

public class WashingMachine extends Product{
	
		private String washPrograms;
		private String spinSpeed;
		private int capacity;
		
		public WashingMachine(String name, String productID, double price, int quantity, String washPrograms, 
				String spinSpeed,  int capacity, String status) {
			super(name, productID, price, quantity);
			this.capacity = capacity;
			this.spinSpeed = spinSpeed;
			this.washPrograms = washPrograms;
			 this.status = status;
		}

		public int getCapacity() {
			return capacity;
		}

		public void setCapacity(int capacity) {
			this.capacity = capacity;
		}

		public String getSpinSpeed() {
			return spinSpeed;
		}

		public void setSpinSpeed(String spinSpeed) {
			this.spinSpeed = spinSpeed;
		}

		public String getWashPrograms() {
			return washPrograms;
		}

		public void setWashPrograms(String washPrograms) {
			this.washPrograms = washPrograms;
		}
		
		 @Override
		    public String toString() {
		    	return  "\n------WashingMachine------\n"+
		    			"\nItem number		: " + getProductID() +
		    			"\nProduct name		: " + getName() + 
		    			"\nWash programs		: " + getWashPrograms() + 
		                "\nSpin Speed		: " + getSpinSpeed() + 
		                "\nCapacity		: " + getCapacity()+
		                "\nQuantity available	: " + getQuantity() +
		    			"\nPrice (RM)		: " + getPrice() + 
		    			"\nInventory value (RM)	:" + getInventoryValue() +
		    			"\nProduct status		:"	+ getStatus();
		               
		    }
}
