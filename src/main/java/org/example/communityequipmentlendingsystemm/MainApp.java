package org.example.communityequipmentlendingsystemm;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MainApp extends Application {
    private Button dashboardButton;
    private Button equipmentManageButton;
    private Button borrowerManageButton;
    private Button loanManageButton;
    private Button reportsButton;
    private TableView<Equipment> equipmentTable;
    private ObservableList<Equipment> equipmentList;
    private TableColumn<Equipment, String> idColumn;
    private TableColumn<Equipment, String> nameColumn;
    private TableColumn<Equipment, String> typeColumn;
    private TableColumn<Equipment, Double> purchasePriceColumn;
    private TableColumn<Equipment, Boolean> availabilityColumn;
    private TableColumn<Equipment, Integer> rentalDaysColumn;
    private TableColumn<Equipment, Double> rateColumn;
    private VBox equipmentDetailsPanel;

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        Label appName = new Label("Community Equipment Lending System");
        Label welcomeMessage = new Label("Welcome to the Dashboard");

        appName.getStyleClass().add("app-name");
        welcomeMessage.getStyleClass().add("welcome-message");

        Label equipmentManagement = new Label("Equipment Management");
        Label borrowerManagement = new Label("Borrower Management");
        Label loanManagement = new Label("Loan Management");

        Label equipmentDescription = new Label("Total equipment registered");
        Label borrowerDescription = new Label("Registered borrowers");
        Label loanDescription = new Label("Active loans");

        Region region = new Region();
        HBox.setHgrow(region, Priority.ALWAYS);
        HBox hBox = new HBox(10, appName, region, welcomeMessage);
        hBox.setPadding(new Insets(15, 30, 15, 20));
        hBox.setAlignment(Pos.CENTER);
        root.setTop(hBox);

        Label equipment = new Label("120");
        Label borrower = new Label("45");
        Label loan = new Label("18");

        VBox vBoxEquipment = new VBox(equipmentManagement, equipment, equipmentDescription);
        VBox vBoxBorrower = new VBox(borrowerManagement, borrower, borrowerDescription);
        VBox vBoxLoan = new VBox(loanManagement, loan, loanDescription);
        HBox hBoxDashboard = new HBox(20, vBoxEquipment, vBoxBorrower, vBoxLoan);
        hBoxDashboard.setPadding(new Insets(15));
        hBoxDashboard.setAlignment(Pos.TOP_CENTER);
        hBoxDashboard.setFillHeight(false);
        HBox.setHgrow(vBoxEquipment, Priority.ALWAYS);
        HBox.setHgrow(vBoxBorrower, Priority.ALWAYS);
        HBox.setHgrow(vBoxLoan, Priority.ALWAYS);

        vBoxEquipment.setPrefWidth(250);
        vBoxEquipment.setPrefHeight(180);

        vBoxBorrower.setPrefWidth(250);
        vBoxBorrower.setPrefHeight(180);

        vBoxLoan.setPrefWidth(250);
        vBoxLoan.setPrefHeight(180);

        vBoxEquipment.setSpacing(10);
        vBoxEquipment.setPadding(new Insets(20));
        vBoxEquipment.setAlignment(Pos.CENTER);
        vBoxEquipment.getStyleClass().add("dashboard-card");
        equipmentManagement.getStyleClass().add("card-title");
        equipment.getStyleClass().add("card-value");
        equipmentManagement.getStyleClass().add("card-description");

        vBoxBorrower.setSpacing(10);
        vBoxBorrower.setPadding(new Insets(20));
        vBoxBorrower.setAlignment(Pos.CENTER);
        vBoxBorrower.getStyleClass().add("dashboard-card");
        borrowerManagement.getStyleClass().add("card-title");
        borrower.getStyleClass().add("card-value");
        borrowerManagement.getStyleClass().add("card-description");

        vBoxLoan.setSpacing(10);
        vBoxLoan.setPadding(new Insets(20));
        vBoxLoan.setAlignment(Pos.CENTER);
        vBoxLoan.getStyleClass().add("dashboard-card");
        loanManagement.getStyleClass().add("card-title");
        loan.getStyleClass().add("card-value");
        loanManagement.getStyleClass().add("card-description");

        //side navbar
        VBox sidebar = new VBox(15);
        sidebar.setPadding(new Insets(20));
        sidebar.setAlignment(Pos.TOP_LEFT);
        sidebar.setPrefWidth(250);

        //Side Navigation buttons
        //NAVIGATION BUTTON
        dashboardButton = new Button("Dashboard");
        dashboardButton.setPrefWidth(250);
        dashboardButton.getStyleClass().add("nav-button");

        //EQUIPMENT MANAGEMENT BUTTON
        equipmentManageButton = new Button("Equipment Management");
        equipmentManageButton.setPrefWidth(250);
        equipmentManageButton.getStyleClass().add("nav-button");

        //BORROWER MANAGEMENT BUTTON
        borrowerManageButton = new Button("Borrower Management");
        borrowerManageButton.setPrefWidth(250);
        borrowerManageButton.getStyleClass().add("nav-button");

        //LOAN MANAGEMENT BUTTON
        loanManageButton = new Button("Loan Management");
        loanManageButton.setPrefWidth(250);
        loanManageButton.getStyleClass().add("nav-button");

        //REPORT BUTTON
        reportsButton = new Button("Reports");
        reportsButton.setPrefWidth(250);
        reportsButton.getStyleClass().add("nav-button");

        sidebar.getChildren().addAll(dashboardButton, equipmentManageButton, borrowerManageButton,
                loanManageButton, reportsButton);
        sidebar.getStyleClass().add("sidebar");

        //Screens
        //EQUIPMENT SCREEN
        VBox equipmentScreen = new VBox(15);
        Label equipmentScreenTitle = new Label("Equipment Management");
        equipmentScreen.getChildren().add(equipmentScreenTitle);
        equipmentScreen.setPadding(new Insets(20));
        equipmentScreen.setAlignment(Pos.TOP_LEFT);
        equipmentScreenTitle.getStyleClass().add("screen-title");
        equipmentManageButton.setOnAction(event -> {
            root.setCenter(equipmentScreen);
            setActiveButton(equipmentManageButton);
        });

        //BORROWER SCREEN
        VBox borrowerScreen = new VBox(15);
        Label borrowerScreenTitle = new Label("Borrower Management");
        borrowerScreen.getChildren().add(borrowerScreenTitle);
        borrowerScreen.setPadding(new Insets(20));
        borrowerScreen.setAlignment(Pos.TOP_LEFT);
        borrowerScreenTitle.getStyleClass().add("screen-title");
        borrowerManageButton.setOnAction(event -> {
            root.setCenter(borrowerScreen);
            setActiveButton(borrowerManageButton);
        });

        //LOAN SCREEN
        VBox loanScreen = new VBox(15);
        Label loanScreenTitle = new Label("Loan Management");
        loanScreen.getChildren().add(loanScreenTitle);
        loanScreen.setPadding(new Insets(20));
        loanScreen.setAlignment(Pos.TOP_LEFT);
        loanScreenTitle.getStyleClass().add("screen-title");
        loanManageButton.setOnAction(event -> {
            root.setCenter(loanScreen);
            setActiveButton(loanManageButton);
        });

        //REPORT SCREEN
        VBox reportsScreen = new VBox(15);
        Label reportsScreenTitle = new Label("Reports");
        reportsScreen.getChildren().add(reportsScreenTitle);
        reportsScreen.setPadding(new Insets(20));
        reportsScreen.setAlignment(Pos.TOP_LEFT);
        reportsScreenTitle.getStyleClass().add("screen-title");
        reportsButton.setOnAction(event -> {
            root.setCenter(reportsScreen);
            setActiveButton(reportsButton);
        });

        dashboardButton.setOnAction(event -> {
            root.setCenter(hBoxDashboard);
            setActiveButton(dashboardButton);
        });

        //TABLES
        //EQUIPMENT TABLE
        equipmentTable = new TableView<>();
        equipmentList = FXCollections.observableArrayList();
        equipmentTable.setItems(equipmentList);
        try {
            loadSampleEquipment();
        } catch (InvalidInputException e) {
            e.printStackTrace();
        }

        idColumn = new TableColumn<>("Equipment ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("equipmentId"));

        nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        typeColumn = new TableColumn<>("Type");

        typeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));
        purchasePriceColumn = new TableColumn<>("Purchase Price");
        purchasePriceColumn.setCellValueFactory(new PropertyValueFactory<>("purchasePrice"));
        purchasePriceColumn.setCellFactory(column ->
                new TableCell<Equipment, Double>() {
                    @Override
                    protected void updateItem(Double item, boolean empty) {
                        super.updateItem(item, empty);

                        if (empty || item == null) {
                            setText(null);
                        }else {
                            setText(String.format("$%.2f", item));
                        }
                    }
                }
        );

        availabilityColumn = new TableColumn<>("Availability");
        availabilityColumn.setCellValueFactory(new PropertyValueFactory<>("available"));
        availabilityColumn.setCellFactory(column ->
                new TableCell<Equipment, Boolean>() {
                    @Override
                    protected void updateItem(Boolean item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty || item == null) {
                            setText(null);
                        } else if (item) {
                            setText("Available");
                        } else {
                            setText("Unavailable");
                        }
                    }
                }
        );
        rentalDaysColumn = new TableColumn<>("Rental Days");
        rentalDaysColumn.setCellValueFactory(new PropertyValueFactory<>("rentalDays"));

        rateColumn = new TableColumn<>("Rate");
        rateColumn.setCellValueFactory(new PropertyValueFactory<>("rate"));
        rateColumn.setCellFactory(column ->
                new TableCell<Equipment, Double>() {
            @Override
                    protected void updateItem(Double item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(String.format("%.2f%%", item * 100));
                }
            }}
        );

        equipmentTable.getColumns().addAll(idColumn, nameColumn,
                typeColumn, purchasePriceColumn,
                availabilityColumn, rentalDaysColumn, rateColumn);
        equipmentTable.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY);

        //EQUIPMENT DETAILS
        equipmentDetailsPanel = new VBox(10);
        equipmentDetailsPanel.getStyleClass().add("equipment-details-panel");
        Label detailsMessage = new Label(
                "Select equipment to view details.");
        equipmentDetailsPanel.getChildren().add(detailsMessage);

        equipmentScreen.getChildren().addAll(
                equipmentTable, equipmentDetailsPanel);
        equipmentTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((
                        observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        equipmentDetailsPanel.getChildren().clear();
                        Label details = new Label("Equipment Details");
                        details.getStyleClass().add("details");
                        Label nameLabel = new Label("Name: " + newValue.getName());
                        Label idLabel = new Label("Equipment ID: " + newValue.getEquipmentId());
                        Label priceLabel = new Label(String.format("Purchase Price: $%.2f", newValue.getPurchasePrice()));
                        Label rateLabel = new Label(String.format("Rate: %.2f%%", newValue.getRate() * 100));
                        Label rentalDaysLabel = new Label(String.format("Rental Days: %d", newValue.getRentalDays()));
                        String statusText = newValue.isAvailable() ? "Available" : "Unavailable";
                        Label availabilityLabel = new Label("Availability: "  + statusText);
                        equipmentDetailsPanel.getChildren().addAll(details,
                                nameLabel, idLabel, priceLabel, rateLabel, rentalDaysLabel, availabilityLabel
                        );
                        if (newValue instanceof ElectronicEquipment) {
                            ElectronicEquipment electronic = (ElectronicEquipment) newValue;
                            Label powerLabel = new Label(String.format("Power Rating: %.2f" , electronic.getPowerRating()));
                            Label warrantyLabel = new Label(
                                    "Warranty: " + (electronic.isWarranty() ? "Yes" : "No"));
                            equipmentDetailsPanel.getChildren().addAll(
                                    powerLabel, warrantyLabel
                            );
                        } else if (newValue instanceof SportsEquipment) {
                            SportsEquipment sport = (SportsEquipment) newValue;
                            Label categoryLabel = new Label(
                                    "Sports Category: " + sport.getSportsCategory()
                            );
                            Label ageLabel = new Label(
                                    "Recommended Age: " + sport.getRecommendedAge()
                            );
                            equipmentDetailsPanel.getChildren().addAll(
                                    categoryLabel, ageLabel
                            );
                        }
                    }
                });

        root.setLeft(sidebar);
        Scene scene = new Scene(root);
        scene.getStylesheets().add(getClass().
                getResource("/css/style.css").toExternalForm());
        stage.setTitle("Community Equipment Lending System");
        stage.setWidth(1000);
        stage.setHeight(700);
        stage.setScene(scene);
        stage.show();
    }

    private void setActiveButton(Button selectedButton) {
        dashboardButton.getStyleClass().remove("active");
        equipmentManageButton.getStyleClass().remove("active");
        borrowerManageButton.getStyleClass().remove("active");
        loanManageButton.getStyleClass().remove("active");
        reportsButton.getStyleClass().remove("active");

        selectedButton.getStyleClass().add("active");
    }

    private void loadSampleEquipment() throws InvalidInputException {
        ElectronicEquipment laptop = new ElectronicEquipment(
                "laptop", 850.00, true,
                0.05, 7, 65.0, true
        );
        equipmentList.add(laptop);
        ElectronicEquipment projector = new ElectronicEquipment(
                "Projector", 600.00, true,
                0.08, 5, 300.0, true
        );
        equipmentList.add(projector);

        SportsEquipment football = new SportsEquipment(
                "football", 35.00, true,
                3, 0.02, "Team Sport", 1
        );
        equipmentList.add(football);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
