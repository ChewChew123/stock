package k;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.geometry.*;
import javafx.collections.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class stockGUI extends Application {
	 private UserInfo user;
	    private StockManagement stockmanagement;

	    private static int productCounter = 1000; // 自动生成产品ID

	    //auto generate the product id 
	    private String generateProductID() {
	        return "P" + (productCounter++);
	    }
	   

    
      @Override
      public void start(Stage primaryStage) {
          showWelcomeScene(primaryStage);
      }

      private void showWelcomeScene(Stage primaryStage) {
    	    VBox welcomePane = new VBox(15);
    	    welcomePane.setPadding(new Insets(20));
    	    welcomePane.setAlignment(Pos.CENTER);

    	    Label welcomeLabel = new Label("Welcome to the Stock Management System!");
    	    Label timeLabel = new Label("Date: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
    	    Label groupLabel = new Label("Group Members: Chew Sai Hou, Chung Shin Hui, Chai Sek Pei, Tee Yi Wen");

    	    HBox nameInputBox = new HBox(10);
    	    nameInputBox.setAlignment(Pos.CENTER);
    	    Label usernameLabel = new Label("Username:");
    	    TextField nameField = new TextField();
    	    nameField.setPromptText("Enter your name");
    	    nameField.setPrefWidth(200);
    	    nameInputBox.getChildren().addAll(usernameLabel, nameField);

    	    Button submitButton = new Button("Submit");

    	    Runnable loginAction = () -> {
    	        String name = nameField.getText().trim();
    	        if (!name.isEmpty()) {
    	            user = new UserInfo(name);
    	            stockmanagement = new StockManagement();
    	            showMainMenu(primaryStage);
    	        } else {
    	            showAlert(Alert.AlertType.ERROR, "Input Error", "Please enter your name.");
    	        }
    	    };

    	    submitButton.setOnAction(e -> loginAction.run());
    	    nameField.setOnAction(e -> loginAction.run());

    	    welcomePane.getChildren().addAll(welcomeLabel, timeLabel, groupLabel, nameInputBox, submitButton);

    	    Scene welcomeScene = new Scene(welcomePane, 400, 300);
    	    primaryStage.setScene(welcomeScene);
    	    primaryStage.setTitle("Welcome");
    	    primaryStage.show();
    	}

      private void showMainMenu(Stage primaryStage) {
    	    	
              BorderPane root = new BorderPane();
              root.setPadding(new Insets(10));

              // Top Section
              VBox topSection = new VBox(8);
              topSection.setPadding(new Insets(10));
              topSection.setAlignment(Pos.CENTER);
              
              Text welcome = new Text("Welcome to the Stock Management System!");
              Text dateTime = new Text("Date: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
              Text userID = new Text("Welcome, " + user.getName() + " (User ID: " + user.getUserID() + ")");

              topSection.getChildren().addAll(welcome, dateTime, userID);
              root.setTop(topSection);

              VBox buttonSection = new VBox(15); //
              buttonSection.setAlignment(Pos.CENTER);

              Button addProductButton = new Button("Add Product");
              Button viewProductsButton = new Button("View Products");
              Button manageStockButton = new Button("Manage Stock");
              Button exitButton = new Button("Exit");

              // buttons size
              addProductButton.setPrefWidth(200);
              viewProductsButton.setPrefWidth(200);
              manageStockButton.setPrefWidth(200);
              exitButton.setPrefWidth(200);

              buttonSection.getChildren().addAll(addProductButton, viewProductsButton, manageStockButton, exitButton);

              root.setCenter(buttonSection);

              addProductButton.setOnAction(e -> showAddProductScene(primaryStage));
              viewProductsButton.setOnAction(e -> showViewProductsScene(primaryStage));
              manageStockButton.setOnAction(e -> showManageStockscene(primaryStage));
              exitButton.setOnAction(e -> primaryStage.close());

              //
              Scene mainScene = new Scene(root,600,600);
              primaryStage.setScene(mainScene);
              primaryStage.setTitle("Stock Management System");
              primaryStage.show();
          }
      

  

      
      private void showAddProductScene(Stage primaryStage) {
    VBox addProductPane = new VBox(15);
    addProductPane.setPadding(new Insets(20));
    addProductPane.setAlignment(Pos.TOP_CENTER);

    Label titleLabel = new Label("Add New Product");
    titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

    ComboBox<String> productTypeComboBox = new ComboBox<>();
    productTypeComboBox.getItems().addAll("TV", "Refrigerator", "Washing Machine");
    productTypeComboBox.setPromptText("Select Product Type");

    // Basic Info Section
    GridPane basicInfoGrid = new GridPane();
    basicInfoGrid.setHgap(10);
    basicInfoGrid.setVgap(10);

    TextField nameField = new TextField();
    TextField priceField = new TextField();
    Spinner<Integer> quantitySpinner = new Spinner<>(1, 1000, 1);
    quantitySpinner.setEditable(true);
    TextField brandField = new TextField();
    ComboBox<String> statusComboBox = new ComboBox<>();
    statusComboBox.getItems().addAll("Active", "Discontinue");
    statusComboBox.setValue("Active");

    basicInfoGrid.addRow(0, new Label("Product Name:"), nameField);
    basicInfoGrid.addRow(1, new Label("Price (RM):"), priceField);
    basicInfoGrid.addRow(2, new Label("Quantity:"), quantitySpinner);
    basicInfoGrid.addRow(3, new Label("Brand Name:"), brandField);
    basicInfoGrid.addRow(4, new Label("Status:"), statusComboBox);

    // Specific Details Section
    VBox specificDetailsBox = new VBox(10);

    productTypeComboBox.setOnAction(e -> {
        String selectedType = productTypeComboBox.getValue();
        specificDetailsBox.getChildren().clear();

        if ("TV".equals(selectedType)) {
            specificDetailsBox.getChildren().addAll(
                new Label("Screen Type:"), new TextField(),
                new Label("Screen Size (inches):"), new TextField(),
                new Label("Resolution:"), new TextField()
            );
        } else if ("Refrigerator".equals(selectedType)) {
            specificDetailsBox.getChildren().addAll(
                new Label("Color:"), new TextField(),
                new Label("Door Design:"), new TextField(),
                new Label("Capacity (L):"), new TextField()
            );
        } else if ("Washing Machine".equals(selectedType)) {
            specificDetailsBox.getChildren().addAll(
                new Label("Spin Speed (RPM):"), new TextField(),
                new Label("Wash Programs:"), new TextField(),
                new Label("Capacity (kg):"), new TextField()
            );
        }
    });

    Button saveButton = new Button("Save");
    Button cancelButton = new Button("Cancel");

    // Save Button Logic
    saveButton.setOnAction(e -> {
    	try {
        String productName = nameField.getText().trim();
        double price = Double.parseDouble(priceField.getText().trim());
        int quantity = quantitySpinner.getValue();
        String brand = brandField.getText().trim();
        String status = statusComboBox.getValue();
        String selectedType = productTypeComboBox.getValue();

        Product newProduct = null;

        if ("TV".equals(selectedType)) {
            TextField screenTypeField = (TextField) specificDetailsBox.getChildren().get(1);
            TextField screenSizeField = (TextField) specificDetailsBox.getChildren().get(3);
            TextField resolutionField = (TextField) specificDetailsBox.getChildren().get(5);

            String screenType = screenTypeField.getText().trim();
            int screenSize = Integer.parseInt(screenSizeField.getText().trim());
            String resolution = resolutionField.getText().trim();

          
			newProduct = new TV(productName, generateProductID(), price, quantity, screenType, resolution, screenSize, status);

        } else if ("Refrigerator".equals(selectedType)) {
            TextField colorField = (TextField) specificDetailsBox.getChildren().get(1);
            TextField doorDesignField = (TextField) specificDetailsBox.getChildren().get(3);
            TextField capacityField = (TextField) specificDetailsBox.getChildren().get(5);

            String color = colorField.getText().trim();
            String doorDesign = doorDesignField.getText().trim();
            int capacity = Integer.parseInt(capacityField.getText().trim());

            newProduct = new Refrigerator(productName, generateProductID(), price, quantity, doorDesign, color, capacity, status);

        } else if ("Washing Machine".equals(selectedType)) {
            TextField spinSpeedField = (TextField) specificDetailsBox.getChildren().get(1);
            TextField washProgramsField = (TextField) specificDetailsBox.getChildren().get(3);
            TextField capacityField = (TextField) specificDetailsBox.getChildren().get(5);

            String spinSpeed = spinSpeedField.getText().trim();
            String washPrograms = washProgramsField.getText().trim();
            int capacity = Integer.parseInt(capacityField.getText().trim());

            newProduct = new WashingMachine(productName, generateProductID(), price, quantity, washPrograms, spinSpeed, capacity, status);
        }

        if (newProduct != null) {
            stockmanagement.addProduct1(newProduct);
            showAlert(Alert.AlertType.INFORMATION, "Success", "Product added successfully!");
            showMainMenu(primaryStage); // 回去Main Menu
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to add product. Please try again.");
        }
    	}
    	catch (NumberFormatException ex) {
    		showAlert(Alert.AlertType.ERROR,"Input Error", "Please ensure all numeric fields are entered correctly.");
    	}
    	catch (Exception ex) {
    		showAlert(Alert.AlertType.ERROR, "Unexpected Error", "An error occurred: " + ex.getMessage());
    }
    });

    cancelButton.setOnAction(e -> showMainMenu(primaryStage)); // Cancel直接回主菜单

    HBox buttonBox = new HBox(10, saveButton, cancelButton);
    buttonBox.setAlignment(Pos.CENTER);

    addProductPane.getChildren().addAll(
        titleLabel,
        productTypeComboBox,
        new Label("[Basic Information]"),
        basicInfoGrid,
        new Label("[Specific Details]"),
        specificDetailsBox,
        buttonBox
    );

    Scene scene = new Scene(addProductPane, 600, 600);
    primaryStage.setScene(scene);
    primaryStage.setTitle("Add Product");
    primaryStage.show();
}
      
    
      
      private void showViewProductsScene(Stage primaryStage) {
    	    VBox viewPane = new VBox(15);
    	    viewPane.setPadding(new Insets(20));
    	    viewPane.setAlignment(Pos.TOP_CENTER);

    	    Label titleLabel = new Label("View Products");
    	    titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

    	    Accordion accordion = new Accordion();

    	    // TVs
    	    TitledPane tvPane = new TitledPane("TVs", createTVTableView());
    	    // Refrigerators
    	    TitledPane fridgePane = new TitledPane("Refrigerators", createFridgeTableView());
    	    // Washing Machines
    	    TitledPane washerPane = new TitledPane("Washing Machines", createWasherTableView());

    	    accordion.getPanes().addAll(tvPane, fridgePane, washerPane);
    	    accordion.setExpandedPane(tvPane); // 默认展开TV区

    	    Button backButton = new Button("Back");
    	    backButton.setOnAction(e -> showMainMenu(primaryStage));

    	    viewPane.getChildren().addAll(titleLabel, accordion, backButton);

    	    Scene scene = new Scene(viewPane, 800, 600);
    	    primaryStage.setScene(scene);
    	    primaryStage.setTitle("View Products");
    	    primaryStage.show();
    	}
      
   
      private TableView<TV> createTVTableView() {
    	    TableView<TV> tvTable = new TableView<>();

    	    TableColumn<TV, String> idCol = new TableColumn<>("Product ID");
    	    idCol.setCellValueFactory(new PropertyValueFactory<>("productID"));

    	    TableColumn<TV, String> nameCol = new TableColumn<>("Product Name");
    	    nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

    	    TableColumn<TV, Integer> quantityCol = new TableColumn<>("Quantity");
    	    quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));

    	    TableColumn<TV, String> screenTypeCol = new TableColumn<>("Screen Type");
    	    screenTypeCol.setCellValueFactory(new PropertyValueFactory<>("screenType"));

    	    TableColumn<TV, Integer> sizeCol = new TableColumn<>("Screen Size");
    	    sizeCol.setCellValueFactory(new PropertyValueFactory<>("size"));

    	    TableColumn<TV, String> resolutionCol = new TableColumn<>("Resolution");
    	    resolutionCol.setCellValueFactory(new PropertyValueFactory<>("resolution"));
    	    
    	    TableColumn<TV, String> statusCol = new TableColumn<>("Status");
    	    statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

    	    statusCol.setCellFactory(column -> new TableCell<TV, String>() {
    	        @Override
    	        protected void updateItem(String status, boolean empty) {
    	            super.updateItem(status, empty);
    	            if (empty || status == null) {
    	                setText(null);
    	                setStyle("");
    	            } else {
    	                setText(status);
    	                if ("Discontinue".equalsIgnoreCase(status)) {
    	                    setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
    	                } else {
    	                    setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
    	                }
    	            }
    	        }
    	    });
    	    
    	    tvTable.getColumns().addAll(idCol, nameCol, quantityCol, screenTypeCol, sizeCol, resolutionCol, statusCol);

    	    
    	    tvTable.setItems(FXCollections.observableArrayList(stockmanagement.getAllTVs()));

    	    return tvTable;
      }
  
      private TableView<Refrigerator> createFridgeTableView() {
    	 	    TableView<Refrigerator> fridgeTable = new TableView<>();

    		    TableColumn<Refrigerator, String> idCol = new TableColumn<>("Product ID");
    		    idCol.setCellValueFactory(new PropertyValueFactory<>("productID"));

    		    TableColumn<Refrigerator, String> nameCol = new TableColumn<>("Product Name");
    		    nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

    		    TableColumn<Refrigerator, Integer> quantityCol = new TableColumn<>("Quantity");
    		    quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));

    		    TableColumn<Refrigerator, String> colorCol = new TableColumn<>("Color");
    		    colorCol.setCellValueFactory(new PropertyValueFactory<>("color"));

    		    TableColumn<Refrigerator, String> doorDesignCol = new TableColumn<>("Door Design");
    		    doorDesignCol.setCellValueFactory(new PropertyValueFactory<>("doorDesign"));

    		    TableColumn<Refrigerator, Integer> capacityCol = new TableColumn<>("Capacity (L)");
    		    capacityCol.setCellValueFactory(new PropertyValueFactory<>("capacity"));

    		    TableColumn<Refrigerator, String> statusCol = new TableColumn<>("Status");
    		    statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

    		    statusCol.setCellFactory(column -> new TableCell<Refrigerator, String>() {
    		        @Override
    		        protected void updateItem(String status, boolean empty) {
    		            super.updateItem(status, empty);
    		            if (empty || status == null) {
    		                setText(null);
    		                setStyle("");
    		            } else {
    		                setText(status);
    		                if ("Discontinue".equalsIgnoreCase(status)) {
    		                    setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
    		                } else {
    		                    setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
    		                }
    		            }
    		        }
    		    });
    		    
    		    fridgeTable.getColumns().addAll(idCol, nameCol, quantityCol, colorCol, doorDesignCol, capacityCol, statusCol);

    		
    		    fridgeTable.setItems(FXCollections.observableArrayList(stockmanagement.getAllFridges()));

    		    return fridgeTable;
  	}
      
      private TableView<WashingMachine> createWasherTableView() {
    	    TableView<WashingMachine> washerTable = new TableView<>();

    	    TableColumn<WashingMachine, String> idCol = new TableColumn<>("Product ID");
    	    idCol.setCellValueFactory(new PropertyValueFactory<>("productID"));

    	    TableColumn<WashingMachine, String> nameCol = new TableColumn<>("Product Name");
    	    nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

    	    TableColumn<WashingMachine, Integer> quantityCol = new TableColumn<>("Quantity");
    	    quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
    	    
    	    TableColumn<WashingMachine, String> washProgramCol = new TableColumn<>("Wash Program");
    	    washProgramCol.setCellValueFactory(new PropertyValueFactory<>("washPrograms"));

    	    TableColumn<WashingMachine, String> spinSpeedCol = new TableColumn<>("Spin Speed (RPM)");
    	    spinSpeedCol.setCellValueFactory(new PropertyValueFactory<>("spinSpeed"));

    	    TableColumn<WashingMachine, Integer> capacityCol = new TableColumn<>("Capacity (kg)");
    	    capacityCol.setCellValueFactory(new PropertyValueFactory<>("capacity"));

    	    TableColumn<WashingMachine, String> statusCol = new TableColumn<>("Status");
    	    statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

    	    statusCol.setCellFactory(column -> new TableCell<WashingMachine, String>() {
    	        @Override
    	        protected void updateItem(String status, boolean empty) {
    	            super.updateItem(status, empty);
    	            if (empty || status == null) {
    	                setText(null);
    	                setStyle("");
    	            } else {
    	                setText(status);
    	                if ("Discontinue".equalsIgnoreCase(status)) {
    	                    setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
    	                } else {
    	                    setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
    	                }
    	            }
    	        }
    	    });
    	    
    	    washerTable.getColumns().addAll(idCol, nameCol, quantityCol, washProgramCol, spinSpeedCol, capacityCol, statusCol);

    	    // 填数据（待会教你stockmanagement分类方法）
    	    washerTable.setItems(FXCollections.observableArrayList(stockmanagement.getAllWashers()));

    	    return washerTable;
    	}
      
      private void showManageStockscene(Stage primaryStage) {
    	    VBox managePane = new VBox(15);
    	    managePane.setPadding(new Insets(20));
    	    managePane.setAlignment(Pos.TOP_CENTER);

    	    Label titleLabel = new Label("Manage Stock");
    	    titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

    	    TableView<Product> productTable = new TableView<>();

    	    // 建Table Columns
    	    TableColumn<Product, String> idCol = new TableColumn<>("Product ID");
    	    idCol.setCellValueFactory(new PropertyValueFactory<>("productID"));

    	    TableColumn<Product, String> nameCol = new TableColumn<>("Product Name");
    	    nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

    	    TableColumn<Product, String> typeCol = new TableColumn<>("Type");
    	    typeCol.setCellValueFactory(cellData -> 
    	        new SimpleStringProperty(cellData.getValue().getClass().getSimpleName())
    	    );

    	    TableColumn<Product, Integer> qtyCol = new TableColumn<>("Quantity");
    	    qtyCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));

    	    TableColumn<Product, String> statusCol = new TableColumn<>("Status");
    	    statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

    	    productTable.getColumns().addAll(idCol, nameCol, typeCol, qtyCol, statusCol);

    	   
    	    productTable.setItems(FXCollections.observableArrayList(stockmanagement.getActiveProducts()));

    	    Label selectedLabel = new Label();
    	    productTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
    	        if (newSel != null) {
    	            selectedLabel.setText("Selected Item: " + newSel.getName() + " (ID: " + newSel.getProductID() + ")");
    	        }
    	    });
    	    
    	    Spinner<Integer> quantitySpinner = new Spinner<>(1, 1000, 1);
    	    quantitySpinner.setEditable(true);
    	    Button increaseButton = new Button("Increase Quantity");
    	    Button decreaseButton = new Button("Decrease Quantity");
    	    Button discontinueButton = new Button("Discontinue Product");
    	    Button backButton = new Button("Back");

    	    
    	    increaseButton.setOnAction(e -> {
    	    	 Product selected = productTable.getSelectionModel().getSelectedItem();
    	    	    if (selected != null) {
    	    	        stockmanagement.increaseStock(selected.getProductID(), quantitySpinner.getValue());
    	    	        refreshProductTable(productTable);
    	    	        selectedLabel.setText("Selected Item: " + selected.getName() + " (ID: " + selected.getProductID() + ")");
    	    	    } else {
    	    	        showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a product to increase stock.");
    	    	    }
    	    	});

    	    decreaseButton.setOnAction(e -> {      
    	        Product selected = productTable.getSelectionModel().getSelectedItem();
    	        if (selected != null) {
    	            stockmanagement.decreaseStock(selected.getProductID(), quantitySpinner.getValue());
    	            refreshProductTable(productTable);
    	            selectedLabel.setText("Selected Item: " + selected.getName() + " (ID: " + selected.getProductID() + ")");
    	        } else {
    	            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a product to decrease stock.");
    	        }
    	    });

    	    discontinueButton.setOnAction(e -> {
    	        Product selected = productTable.getSelectionModel().getSelectedItem();
    	        if (selected != null) {
    	            stockmanagement.discontinueProduct(selected.getProductID());
    	            refreshProductTable(productTable);
    	        }
    	    });

    	    backButton.setOnAction(e -> showMainMenu(primaryStage));

    	    HBox buttonBox = new HBox(10, increaseButton, decreaseButton, discontinueButton, backButton);
    	    buttonBox.setAlignment(Pos.CENTER);

    	    managePane.getChildren().addAll(titleLabel, productTable, selectedLabel, quantitySpinner, buttonBox);

    	    Scene scene = new Scene(managePane, 800, 600);
    	    primaryStage.setScene(scene);
    	    primaryStage.setTitle("Manage Stock");
    	    primaryStage.show();
    	
    	}

      private void refreshProductTable(TableView<Product> table) {
    	    table.setItems(FXCollections.observableArrayList(stockmanagement.getActiveProducts()));
    	    table.refresh();
      }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
  }