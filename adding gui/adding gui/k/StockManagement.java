package k;
import java.util.*;

public class StockManagement {

    private Product[] products = new Product[999999];
    private int productCount = 0;
    private Scanner scanner = new Scanner(System.in);
    private UserInfo user;

    public static void main(String[] args) {
        StockManagement sm = new StockManagement();
        sm.run();
       
    }

    public void run() {
        System.out.println("Welcome to the Stock Management System!");
        System.out.println("Date: " + java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        System.out.println("Group Members: Chew Sai Hou, Chung Shin Hui, Chai Sek Pei, Tee Yi Wen\n");

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        user = new UserInfo(name);
        System.out.println("\nWelcome, " + user.getName() + " (User ID: " + user.getUserID() + ")");

        addProduct(); // Just for testing
        System.out.print("------------------------------------------------\n");
        System.out.println("------------Stock Management System-------------");
        System.out.print("------------------------------------------------");
        menu();
        scanner.close();
    }

    public void addProduct() {
        int chosen;
        do {
            System.out.print("Do you need to add more product ? (0-No need || 1-Refrigerator || 2-TV || 3-Washing Machine): ");
            while (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scanner.next();
            }
            chosen = scanner.nextInt();
            scanner.nextLine();

            if (chosen == 0) {
                System.out.print("\n\nNo more product added!\n\n");
            } else if (chosen == 1) {
                System.out.println("\n-----------Refrigerator-----------");
                String productID;
                do {
                    productID = promptNotEmpty("Enter item number: ");
                    if (isDuplicateProductID(productID)) {
                        System.out.println("Item number already exists! Please enter a unique ID.");
                    }
                } while (isDuplicateProductID(productID));

                String name = promptNotEmpty("Enter name: ");
                double price = promptDouble("Enter price: ");
                int quantity = promptInt("Enter quantity: ");
                String doorDesign = promptNotEmpty("Enter door design: ");
                String color = promptNotEmpty("Enter color: ");
                int capacity = promptInt("Enter capacity (L): ");

                String status = (quantity > 0) ? "Active" : "Discontinued";

                products[productCount++] = new Refrigerator(name, productID, price, quantity, doorDesign, color, capacity, status);
                System.out.println("Refrigerator added successfully.");
            } else if (chosen == 2) {
                System.out.println("\n-----------TV-----------");
                String productID;
                do {
                    productID = promptNotEmpty("Enter item number: ");
                    if (isDuplicateProductID(productID)) {
                        System.out.println("Item number already exists! Please enter a unique ID.");
                    }
                } while (isDuplicateProductID(productID));

                String name = promptNotEmpty("Enter name: ");
                double price = promptDouble("Enter price: ");
                int quantity = promptInt("Enter quantity: ");
                String screenType = promptNotEmpty("Enter Screen Type: ");
                String resolution = promptNotEmpty("Enter resolution: ");
                int size = promptInt("Enter size (inches)");

                String status = (quantity > 0) ? "Active" : "Discontinued";

                products[productCount++] = new TV(name, productID, price, quantity, screenType, resolution, size, status);
                System.out.println("TV added successfully.");
            } else if (chosen == 3) {
                System.out.println("\n-----------Washing Machine-----------");
                String productID;
                do {
                    productID = promptNotEmpty("Enter item number: ");
                    if (isDuplicateProductID(productID)) {
                        System.out.println("Item number already exists! Please enter a unique ID.");
                    }
                } while (isDuplicateProductID(productID));

                String name = promptNotEmpty("Enter name: ");
                double price = promptDouble("Enter price: ");
                int quantity = promptInt("Enter quantity: ");
                String spinSpeed = promptNotEmpty("Enter spin speed (RPM): ");
                String washPrograms = promptNotEmpty("Enter wash programs: ");
                int capacity = promptInt("Enter capacity (kg)");

                String status = (quantity > 0) ? "Active" : "Discontinued";

                products[productCount++] = new WashingMachine(name, productID, price, quantity, washPrograms, spinSpeed, capacity, status);
                System.out.println("Washing Machine added successfully.");
            } else {
                System.out.println("(Only number 1-3 allowed!)");
            }
        } while (chosen != 0);
    }
    
    private void menu() {
    	boolean ch = true;
        while (ch) {
            System.out.println("\n1. View products\n2. Add stock\n3. Deduct stock\n4. Discontinue product\n0. Exit");
            System.out.print("Please enter a menu option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            switch (choice) {
                case 1 -> viewProducts();
                case 2 -> addStock();
                case 3 -> deductStock();
                case 4 -> discontinueProduct();
                case 0 -> {
                    System.out.println("--------------------   Bye!!!   " + user.getName() + " (User ID : "+user.getUserID()+")   See You again!!!   --------------------");
                    ch = false;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }

        }
    }
    
    private void viewProducts() {
        for (int i = 0; i < productCount; i++) {
            System.out.println(products[i]);
            System.out.println("\n-----------------------------------------------------");
        }
    }
    public void addStock() {
    	displayProductIDs();
    	 System.out.print("Enter item number: ");
         String itemNum = scanner.nextLine();
         try {
        	 boolean productFound = false;
         for (int i = 0; i < productCount; i++) {
             if (products[i].getProductID().equals(itemNum)) {
            	 productFound = true;
                 System.out.print("Enter quantity to add: ");
                 int qty = scanner.nextInt();
                 scanner.nextLine();

                 if (qty < 0) {
                     System.out.println("Invalid quantity. Cannot be negative.");
                 } 
                 
                 else {
                     products[i].addStock(qty);
                     System.out.printf("%s now has %d stock.%n", products[i].getName(), products[i].getQuantity());
                 }
                 return;
             }
         }
         if (!productFound) {
        	 System.out.println("Product with ID " + itemNum + " not found.");
         }
    	} catch(InputMismatchException e) {
    		System.out.println("Invalid input for quantity. Please enter a number.");
            scanner.nextLine(); 
         
    	}
    }
    
    public void deductStock() {
    	displayProductIDs();
        System.out.print("Enter item number: ");
        String itemNum = scanner.nextLine();
        for (int i = 0; i < productCount; i++) {
            if (products[i].getProductID().equals(itemNum)) {
                System.out.print("Enter quantity to deduct: ");
                int qty = scanner.nextInt();
                scanner.nextLine();

                if (qty < 0) {
                    System.out.println("Invalid quantity. Cannot be negative.");
                } else if (qty > products[i].getQuantity()) {
                    System.out.printf("Error: Cannot deduct more than available stock (%d units). Try again.%n", products[i].getQuantity());
                } else {
                    products[i].deductStock(qty);
                    System.out.printf("%s now has %d stock.%n", products[i].getName(), products[i].getQuantity());
                }
                return;
            }
        }
        System.out.println("Product not found.");
    }

    public void discontinueProduct() {
    	displayProductIDs();
        System.out.print("Enter item number: ");
        String itemNum = scanner.nextLine();
        for (int i = 0; i < productCount; i++) {
            if (products[i].getProductID().equals(itemNum)) {
                products[i].setProductStatus("Discontinued");
                System.out.println("Product \"" + products[i].getName() + "\" has been discontinued.");
                return;
            }
        }
        System.out.println("Product not found.");
    }

    private String promptNotEmpty(String message) {
        String input;
        do {
            System.out.print(message);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Input cannot be empty. Please try again.");
            }
        } while (input.isEmpty());
        return input;
    }
        
    private int promptInt(String message) {
        while (true) {
            System.out.print(message);
            if (scanner.hasNextInt()) {
                int val = scanner.nextInt();
                scanner.nextLine();
                return val;
            } else {
                System.out.println("Please enter a valid integer.");
                scanner.next();
            }
        }
    }
    
    private double promptDouble(String message) {
        while (true) {
            System.out.print(message);
            if (scanner.hasNextDouble()) {
                double val = scanner.nextDouble();
                scanner.nextLine();
                return val;
            } else {
                System.out.println("Please enter a valid number.");
                scanner.next();
            }
        }
    
    

    }
    
    private boolean isDuplicateProductID(String productID) {
        for (int i = 0; i < productCount; i++) {
            if (products[i] != null && products[i].getProductID().equalsIgnoreCase(productID)) {
                return true;
            }
        }
        return false;
    }
    
    private void displayProductIDs() {
    	 System.out.printf("\nAvailable Products (%d):\n\n", productCount);
    	    for (int i = 0; i < productCount; i++) {
    	    	if ("Active".equalsIgnoreCase(products[i].getStatus())) {
    	            System.out.printf("- Name: %s Item ID: (%s) | Quantity available: %d\n",
    	                products[i].getName(),
    	                products[i].getProductID(),
    	                products[i].getQuantity());
    	        }
    	    }
    	    System.out.println();
    }

    public void addProduct1(Product product) {
        if (product != null) {
            if (isDuplicateProductID(product.getProductID())) {
                System.out.println("Error (GUI): Product with ID " + product.getProductID() + " already exists.");
            } else {
                products[productCount++] = product;
                System.out.println("Product added successfully (GUI): " + product.getName());
            }
        } else {
             System.out.println("Error (GUI): Cannot add a null product.");
        }
    }

    // Classify items
    public List<TV> getAllTVs() {
        List<TV> tvList = new ArrayList<>();
        for (Product p : products) {
            if (p instanceof TV) {
                tvList.add((TV) p);
            }
        }
        return tvList;
    }

    public List<Refrigerator> getAllFridges() {
        List<Refrigerator> fridgeList = new ArrayList<>();
        for (Product p : products) {
            if (p instanceof Refrigerator) {
                fridgeList.add((Refrigerator) p);
            }
        }
        return fridgeList;
    }

    public List<WashingMachine> getAllWashers() {
        List<WashingMachine> washerList = new ArrayList<>();
        for (Product p : products) {
            if (p instanceof WashingMachine) {
                washerList.add((WashingMachine) p);
            }
        }
        return washerList;
    }

    public List<Product> getActiveProducts() {
        List<Product> activeList = new ArrayList<>();
        for (Product p : products) {
            if (p != null && "Active".equalsIgnoreCase(p.getStatus())) {
                activeList.add(p);
            }
        }
        return activeList;
    }
    
    public void increaseStock(String productID, int quantity) {
        for (Product p : products) {
            if (p.getProductID().equals(productID)) {  // ✅ 正确用getProductID()
                p.setQuantity(p.getQuantity() + quantity);
                break;
            }
        }
    }
    
    public void decreaseStock(String productID, int quantity) {
        for (Product p : products) {
            if (p.getProductID().equals(productID)) {
                int newQuantity = p.getQuantity() - quantity;
                p.setQuantity(Math.max(0, newQuantity)); // 保证不会减到负数
                break;
            }
        }
    }

    // 停止销售（Discontinue Product）
    public void discontinueProduct(String productID) {
        for (Product p : products) {
            if (p.getProductID().equals(productID)) {
                p.setProductStatus("Discontinued");
                break;
            }
        }
    }

	

	
}