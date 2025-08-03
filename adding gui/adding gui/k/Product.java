package k;

public abstract class Product {
	protected String name, productID;
	protected double price;
	protected int quantity;
	protected String status ;

	    public Product(String name, String productID, double price, int quantity) {
	        this.name = name;
	        this.productID = productID;
	        this.price = price;
	        this.quantity = quantity;
	        this.status = "Active";
}
	 

	    public String getName() {
			return name;
		}


		public void setName(String name) {
			this.name = name;
		}


		public String getProductID() {
			return productID;
		}


		public void setProductID(String productID) {
			this.productID = productID;
		}


		public double getPrice() {
			return price;
		}


		public void setPrice(double price) {
			this.price = price;
		}


		public int getQuantity() {
			return quantity;
		}


		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}


		public String getStatus() {
		    return status;
		}

		public void setProductStatus(String productStatus) {
		    if (getQuantity() > 0) {
		        this.status = productStatus;
		    } else {
		        this.status = "Discontinued";
		        System.out.println("Product not available, status set to Discontinued.");
		    }
		}
		
		// Calculate inventory value
		public double getInventoryValue() {
		        return price * quantity;
		}
		
		
		// Add stock
	    public void addStock(int qty) {
	        if (status != null) {
	            this.quantity += qty;
	        } else {
	            System.out.println("Cannot add stock to a discontinued product.");
	        }
	    }

	    // Deduct stock
	    public void deductStock(int qty) {
	        if (this.quantity >= qty) {
	            this.quantity -= qty;
	        } else {
	            System.out.println("Insufficient stock available.");
	        }
	    }

	    // toString method
	    @Override
	    public String toString() {
	        return "Item number: " + productID +
	               "\nProduct name: " + name +
	               "\nQuantity available: " + quantity +
	               "\nPrice (RM): " + price +
	               "\nInventory value (RM): " + getInventoryValue() +
	               "\nProduct status: " + getStatus();
	    }
	}
