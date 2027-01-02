package org.example.communityequipmentlendingsystemm;

import javafx.application.Application;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.File;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

public class MainApp extends Application {
    private BorderPane root;
    private Button dashboardButton;
    private Button equipmentManageButton;
    private Button borrowerManageButton;
    private Button loanManageButton;
    private Button reportsButton;

    private TableView<Equipment> equipmentTable;
    private ObservableList<Equipment> equipmentList;
    private TableColumn<Equipment, String> idColumn;
    private TableColumn<Equipment, String> nameColumn;
    private TableColumn<Equipment, Double> purchasePriceColumn;
    private TableColumn<Equipment, Boolean> availabilityColumn;
    private TableColumn<Equipment, Integer> rentalDaysColumn;
    private TableColumn<Equipment, Double> rateColumn;

    private TableView<Borrower> borrowerTable;
    private ObservableList<Borrower> borrowerList;
    private TableColumn<Borrower, String> borrowerIdColumn;
    private TableColumn<Borrower, String> borrowerNameColumn;
    private TableColumn<Borrower, String> borrowerPhoneColumn;
    private TableColumn<Borrower, String> borrowerStreetAddressColumn;
    private TableColumn<Borrower, String> borrowerCityColumn;
    private TableColumn<Borrower, String> borrowerProvinceColumn;
    private TableColumn<Borrower, String> borrowerPostalCodeColumn;

    private Label equipmentCountLabel;
    private Label borrowerCountLabel;
    private Label activeLoanCountLabel;

    private VBox equipmentDetailsPanel;
    private  VBox vBoxEquipment;
    private VBox vBoxBorrower;
    private VBox vBoxLoan;
    private Button addEquipmentButton;
    private Button editEquipmentButton;
    private Button deleteEquipmentButton;
    private HBox equipmentActions;
    private VBox equipmentScreen;
    private Label equipmentScreenTitle;

    private VBox borrowerScreen;
    private Label borrowerScreenTitle;
    private Button addBorrowerButton;
    private Button editBorrowerButton;
    private Button deleteBorrowerButton;

    private VBox loanScreen;
    private Label loanScreenTitle;
    private TableView<LoanRecord> loanTable;
    private TableColumn<LoanRecord, String> loanIdColumn;
    private TableColumn<LoanRecord, String> borrowerColumn;
    private TableColumn<LoanRecord, String> equipmentColumn;
    private TableColumn<LoanRecord, LocalDate> loanDateColumn;
    private TableColumn<LoanRecord, LocalDate> dueDateColumn;
    private TableColumn<LoanRecord, LocalDate> returnDateColumn;
    private TableColumn<LoanRecord, String> statusColumn;
    private ObservableList<LoanRecord> loanList;
    private Button addLoanButton;
    private Button returnLoanButton;
    private ComboBox<Borrower> borrowerComboBox;
    private ComboBox<Equipment> equipmentComboBox;
    private DatePicker loanDatePicker;

    private VBox reportsScreen ;
    private Label reportsScreenTitle ;
    private ComboBox<String> reportComboBox;
    private VBox reportDisplayArea;

    private TableView<Equipment> equipmentReportTable;
    private TableColumn<Equipment, String> reportEquipmentIdColumn;
    private TableColumn<Equipment, String> reportEquipmentNameColumn;
    private TableColumn<Equipment, String> reportTypeColumn;
    private TableColumn<Equipment, Double> reportPurchasePriceColumn;
    private TableColumn<Equipment, String> reportAvailabilityColumn;
    private TableColumn<Equipment, Integer> reportRentalDaysColumn;
    private TableColumn<Equipment, Double> reportRateColumn;

    private TableView<LoanRecord> activeLoansReportTable;
    private TableColumn<LoanRecord, String> activeLoanIdColumn;
    private TableColumn<LoanRecord, String> activeBorrowerColumn;
    private TableColumn<LoanRecord, String> activeEquipmentColumn;
    private TableColumn<LoanRecord, LocalDate> activeLoanDateColumn;
    private TableColumn<LoanRecord, LocalDate> activeDueDateColumn;
    private TableColumn<LoanRecord, String> activeStatusColumn;

    private TableView<LoanRecord> overdueLoansReportTable;
    private TableColumn<LoanRecord, String> overdueLoanIdColumn;
    private TableColumn<LoanRecord, String> overdueBorrowerColumn;
    private TableColumn<LoanRecord, String> overdueEquipmentColumn;
    private TableColumn<LoanRecord, LocalDate> overdueLoanDateColumn;
    private TableColumn<LoanRecord, LocalDate> overdueDueDateColumn;
    private TableColumn<LoanRecord, Long> daysOverdueColumn;

    private TableView<Borrower> borrowerReportTable;
    private TableColumn<Borrower, String> reportBorrowerIdColumn;
    private TableColumn<Borrower, String> reportBorrowerNameColumn;
    private TableColumn<Borrower, String> reportBorrowerPhoneColumn;

    private TableView<LoanRecord> loanHistoryReportTable;
    private TableColumn<LoanRecord, String> historyLoanIdColumn;
    private TableColumn<LoanRecord, String> historyBorrowerColumn;
    private TableColumn<LoanRecord, String> historyEquipmentColumn;
    private TableColumn<LoanRecord, LocalDate> historyLoanDateColumn;
    private TableColumn<LoanRecord, LocalDate> historyDueDateColumn;
    private TableColumn<LoanRecord, LocalDate> historyReturnDateColumn;
    private TableColumn<LoanRecord, String> historyStatusColumn;

    private final File borrowerFile = new File("data/borrowers.json");
    private final File equipmentFile = new File("data/equipments.json");
    private final File loanFile = new File("data/loans.json");
    private final JsonFileManager jsonFileManager = new JsonFileManager();
    private final EquipmentDAO equipmentDAO = new EquipmentDAO();

    @Override
    public void start(Stage stage) {
        root = new BorderPane();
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

        equipmentCountLabel = new Label("0");
        borrowerCountLabel = new Label("0");
        activeLoanCountLabel = new Label("0");

        vBoxEquipment = new VBox(equipmentManagement, equipmentCountLabel, equipmentDescription);
        vBoxBorrower = new VBox(borrowerManagement, borrowerCountLabel, borrowerDescription);
        vBoxLoan = new VBox(loanManagement, activeLoanCountLabel, loanDescription);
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
        equipmentCountLabel.getStyleClass().add("card-value");
        equipmentDescription.getStyleClass().add("card-description");

        vBoxBorrower.setSpacing(10);
        vBoxBorrower.setPadding(new Insets(20));
        vBoxBorrower.setAlignment(Pos.CENTER);
        vBoxBorrower.getStyleClass().add("dashboard-card");
        borrowerManagement.getStyleClass().add("card-title");
        borrowerCountLabel.getStyleClass().add("card-value");
        borrowerDescription.getStyleClass().add("card-description");

        vBoxLoan.setSpacing(10);
        vBoxLoan.setPadding(new Insets(20));
        vBoxLoan.setAlignment(Pos.CENTER);
        vBoxLoan.getStyleClass().add("dashboard-card");
        loanManagement.getStyleClass().add("card-title");
        activeLoanCountLabel.getStyleClass().add("card-value");
        loanDescription.getStyleClass().add("card-description");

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

        root.setCenter(hBoxDashboard);
        setActiveButton(dashboardButton);
        dashboardButton.setOnAction(event -> {
            root.setCenter(hBoxDashboard);
            setActiveButton(dashboardButton);
        });

        createEquipmentScreen();
        createBorrowerScreen();
        createLoanScreen();
        createReportsScreen();
        updateDashboardCounts();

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

    private void createBorrowerScreen() {
        // Main borrower screen layout
        borrowerScreen = new VBox(15);
        borrowerScreen.setPadding(new Insets(20));
        borrowerScreen.setAlignment(Pos.TOP_LEFT);

        // Screen title
        borrowerScreenTitle = new Label("Borrower Management");
        borrowerScreenTitle.getStyleClass().add("screen-title");

        // Navigation
        borrowerManageButton.setOnAction(event -> {
            root.setCenter(borrowerScreen);
            setActiveButton(borrowerManageButton);
        });

        vBoxBorrower.setOnMouseClicked(event -> {
            root.setCenter(borrowerScreen);
            setActiveButton(borrowerManageButton);
        });

        // Create action buttons
        addBorrowerButton = new Button("Add Borrower");
        addBorrowerButton.getStyleClass().add("add-button");
        editBorrowerButton = new Button("Edit Borrower");
        editBorrowerButton.getStyleClass().add("add-button");
        deleteBorrowerButton = new Button("Delete Borrower");
        deleteBorrowerButton.getStyleClass().add("add-button");

        //Button Handlers
        addBorrowerButton.setOnAction(event ->
            addBorrower());
        editBorrowerButton.setOnAction(event ->
                editBorrower());
        deleteBorrowerButton.setOnAction(event ->
                deleteBorrower());

        // Create button toolbar
        HBox borrowerActions = new HBox(10);
        borrowerActions.getChildren().addAll(
                addBorrowerButton,
                editBorrowerButton,
                deleteBorrowerButton
        );
        // Create the borrower table
        borrowerTable = new TableView<>();
        borrowerList = FXCollections.observableArrayList();
        // Borrower ID column
        borrowerIdColumn = new TableColumn<>("Borrower ID");
        borrowerIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("borrowerId")
        );
        // Borrower name column
        borrowerNameColumn = new TableColumn<>("Full Name");
        borrowerNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("fullName")
        );

        // Borrower phone column
        borrowerPhoneColumn = new TableColumn<>("Phone Number");
        borrowerPhoneColumn.setCellValueFactory(
                new PropertyValueFactory<>("phoneNumber")
        );

        //Borrower street address column
        borrowerStreetAddressColumn =  new TableColumn<>("Street Address");
        borrowerStreetAddressColumn.setCellValueFactory(
                new PropertyValueFactory<>("streetAddress")
        );

        //Borrower city column
        borrowerCityColumn = new TableColumn<>("City");
        borrowerCityColumn.setCellValueFactory(
                new PropertyValueFactory<>("city")
        );

        //Borrower province column
        borrowerProvinceColumn = new TableColumn<>("Province");
        borrowerProvinceColumn.setCellValueFactory(
                new PropertyValueFactory<>("province")
        );

        //Borrower postal code column
        borrowerPostalCodeColumn =  new TableColumn<>("Postal Code");
        borrowerPostalCodeColumn.setCellValueFactory(
                new PropertyValueFactory<>("postalCode")
        );
        // Add columns to the table

        borrowerTable.getColumns().addAll(
                borrowerIdColumn,
                borrowerNameColumn,
                borrowerPhoneColumn,
                borrowerStreetAddressColumn,
                borrowerCityColumn,
                borrowerProvinceColumn,
                borrowerPostalCodeColumn
        );
        // Connect the table to the ObservableList
        borrowerTable.setItems(borrowerList);
        try{

            if (borrowerFile.exists()) {
                // Load existing borrowers
                borrowerList.setAll(jsonFileManager.loadBorrowers(borrowerFile));
            } else {
                loadSampleBorrowers();
            }
        }catch(InvalidInputException e){
            e.printStackTrace();
        }
               // Resize columns to fit available space
        borrowerTable.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS
        );
        // Add components to the screen
        borrowerScreen.getChildren().addAll(
                borrowerScreenTitle,
                borrowerActions,
                borrowerTable
        );
    }
    private void loadSampleBorrowers() throws InvalidInputException {
        borrowerList.add(new Borrower(
                "John Smith", "416-555-0101",
                "200 King St E", "Toronto",
                "ON", "M5A 3W8"));
        borrowerList.add(new Borrower(
                "Mary Johnson", "416-555-0102",
                "111 Wellington St", "Ottawa",
                "ON", "K1A 1A6"
        ));
        borrowerList.add(new Borrower(
                "Peter Brown", "416-555-0103",
                "100 Queen St N", "Kitchener",
                "ON", "N2H 2H6"
        ));
        jsonFileManager.saveBorrowers(borrowerList, borrowerFile);
    }
    private void addBorrower(){
       Stage addBorrowerStage = new Stage();
       addBorrowerStage.setTitle("Add New Borrower");
       addBorrowerStage.setWidth(400);
       addBorrowerStage.setHeight(400);

       Label fullNameLabel = new Label("Full Name");
       TextField fullNameField = new TextField();

       Label phoneNumberLabel = new Label("Phone Number");
       TextField phoneNumberField = new TextField();

       Label streetAddressLabel = new Label("Street Address");
       TextField streetAddressField = new TextField();

       Label cityLabel = new Label("City");
       TextField cityField = new TextField();

       Label provinceLabel = new Label("Province");
       TextField provinceField = new TextField();

       Label postalCodeLabel = new Label("Postal Code");
       TextField postalCodeField = new TextField();

       Button saveBorrowerBtn = new Button("Save Borrower");
       saveBorrowerBtn.getStyleClass().add("add-button");
       Button cancelBorrowerBtn = new Button("Cancel");
       cancelBorrowerBtn.getStyleClass().add("cancel-button");

       saveBorrowerBtn.setOnAction(event -> {
           String fullName = fullNameField.getText().trim();
           String phoneNumber = phoneNumberField.getText().trim();
           String streetAddress = streetAddressField.getText().trim();
           String city = cityField.getText().trim();
           String province = provinceField.getText().trim();
           String postalCode = postalCodeField.getText().trim();
           try{
               Borrower borrower = new Borrower(fullName, phoneNumber,
                       streetAddress, city, province, postalCode);
               borrowerList.add(borrower);
               //Save updated borrower list to JSON
               jsonFileManager.saveBorrowers(borrowerList, borrowerFile);
               addBorrowerStage.close();
           }catch(InvalidInputException e){
               Alert alert = new Alert(Alert.AlertType.ERROR);
               alert.getDialogPane().getStylesheets().add(getClass().
                       getResource("/css/style.css").toExternalForm());
               alert.getDialogPane().getStyleClass().add("warning");
               alert.setTitle("Invalid Input");
               alert.setHeaderText("Unable to Add Borrower");
               alert.setContentText(e.getMessage());
               alert.showAndWait();

           }
       });
       cancelBorrowerBtn.setOnAction(event -> addBorrowerStage.close());

       HBox borrowerFormActions = new HBox(10);
       borrowerFormActions.getChildren()
               .addAll(saveBorrowerBtn, cancelBorrowerBtn);

       VBox borrowerFormLayout = new VBox(15);
       borrowerFormLayout.setPadding(new Insets(20));
       borrowerFormLayout.getChildren().addAll(
               fullNameLabel,
               fullNameField,
               streetAddressLabel,
               streetAddressField,
               cityLabel,
               cityField,
               provinceLabel,
               provinceField,
               postalCodeLabel,
               postalCodeField,
               phoneNumberLabel,
               phoneNumberField,
               borrowerFormActions
       );

        ScrollPane scrollPane = new ScrollPane(borrowerFormLayout);
        scrollPane.setFitToWidth(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

       Scene scene = new Scene(scrollPane);
       scene.getStylesheets().add(getClass()
               .getResource("/css/style.css").toExternalForm());
       addBorrowerStage.setScene(scene);
       addBorrowerStage.showAndWait();
    }
    private void editBorrower(){
        Borrower selectedBorrower = borrowerTable
                .getSelectionModel().getSelectedItem();
        if(selectedBorrower != null){
            Stage editBorrowerStage = new Stage();
            editBorrowerStage.setTitle("Edit Borrower");
            editBorrowerStage.setWidth(400);
            editBorrowerStage.setHeight(300);

            Label fullNameLabel = new Label("Full Name");
            TextField fullNameField = new TextField();
            fullNameField.setText(selectedBorrower.getFullName());

            Label phoneNumberLabel = new Label("Phone Number");
            TextField phoneNumberField = new TextField();
            phoneNumberField.setText(selectedBorrower.getPhoneNumber());

            Label streetAddressLabel = new Label("Street Address");
            TextField streetAddressField = new TextField();
            streetAddressField.setText(selectedBorrower.getStreetAddress());

            Label cityLabel = new Label("City");
            TextField cityField = new TextField();
            cityField.setText(selectedBorrower.getCity());

            Label provinceLabel = new Label("Province");
            TextField provinceField = new TextField();
            provinceField.setText(selectedBorrower.getProvince());

            Label postalCodeLabel = new Label("Postal Code");
            TextField postalCodeField = new TextField();
            postalCodeField.setText(selectedBorrower.getPostalCode());

            VBox editFormLayout = new VBox(15);
            editFormLayout.setPadding(new Insets(20));

            Label editFormTitle =
                    new Label("Update Borrower Details");
            editFormTitle.getStyleClass().add("screen-title");

            HBox editFormButtons = new HBox(10);
            Button saveButton= new Button("Save Changes");
            saveButton.getStyleClass().add("add-button");
            Button cancelButton = new Button("Cancel");
            cancelButton.getStyleClass().add("cancel-button");

            editFormButtons.setAlignment(Pos.CENTER_RIGHT);
            editFormButtons.getChildren().addAll(
                    saveButton, cancelButton);

            editFormLayout.getChildren().addAll(
                    editFormTitle,
                    fullNameLabel, fullNameField,
                    phoneNumberLabel, phoneNumberField,
                    streetAddressLabel, streetAddressField,
                    cityLabel, cityField, provinceLabel,
                    provinceField, postalCodeLabel, postalCodeField,
                    editFormButtons);

            saveButton.setOnAction(event -> {
                try{
                    String name = fullNameField.getText().trim();
                    String phoneNumber = phoneNumberField.getText().trim();
                    String streetAddress = streetAddressField.getText().trim();
                    String city = cityField.getText().trim();
                    String province = provinceField.getText().trim();
                    String postalCode = postalCodeField.getText().trim();
                    selectedBorrower.setFullName(name);
                    selectedBorrower.setPhoneNumber(phoneNumber);
                    selectedBorrower.setStreetAddress(streetAddress);
                    selectedBorrower.setCity(city);
                    selectedBorrower.setProvince(province);
                    selectedBorrower.setPostalCode(postalCode);
                    //Save updated borrower information
                    jsonFileManager.saveBorrowers(borrowerList, borrowerFile);

                    borrowerTable.refresh();
                    borrowerTable.getSelectionModel()
                            .select(selectedBorrower);

                    editBorrowerStage.close();
                }catch(InvalidInputException e){
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.getDialogPane().getStylesheets().add(getClass().
                            getResource("/css/style.css").toExternalForm());
                    alert.getDialogPane().getStyleClass().add("warning");
                    alert.setTitle("Invalid Input");
                    alert.setHeaderText("Unable to Edit Borrower");
                    alert.setContentText(e.getMessage());
                    alert.showAndWait();
                }
            });

            cancelButton.setOnAction(event -> editBorrowerStage.close());

            ScrollPane scrollPane = new ScrollPane(editFormLayout);
            scrollPane.setFitToWidth(true);
            scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            Scene editFormScene = new Scene(scrollPane);
            editFormScene.getStylesheets().add(
                    getClass().getResource("/css/style.css")
                            .toExternalForm());
            editBorrowerStage.setScene(editFormScene);
            editBorrowerStage.showAndWait();


        }else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.getDialogPane().getStylesheets().add(getClass().
                    getResource("/css/style.css").toExternalForm());
            alert.getDialogPane().getStyleClass().add("warning");
            alert.setTitle("No Borrower Selected");
            alert.setHeaderText("Please select borrower");
            alert.setContentText(
                    "Select a borrower from the table before editing.");
            alert.showAndWait();
        }
    }
    private void deleteBorrower(){
        Borrower selectedBorrower = borrowerTable.
                getSelectionModel().getSelectedItem();
        if(selectedBorrower == null){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.getDialogPane().getStylesheets().add(getClass().
                    getResource("/css/style.css").toExternalForm());
            alert.getDialogPane().getStyleClass().add("warning");
            alert.setTitle("No Borrower Selected");
            alert.setHeaderText("Please select a borrower");
            alert.setContentText("Select a borrower from the table.");
            alert.showAndWait();
            return;
        }
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.getDialogPane().getStylesheets().add(getClass().
                getResource("/css/style.css").toExternalForm());
        confirmation.getDialogPane().getStyleClass().add("warning");
        confirmation.setTitle("Confirm Delete Borrower");
        confirmation.setHeaderText("Delete Borrower");
        confirmation.setContentText("" +
                "Are you sure you want to delete " +
                selectedBorrower.getFullName() + "?");
        Optional<ButtonType> result = confirmation.showAndWait();
        if(result.isPresent() && result.get() == ButtonType.OK){
            borrowerList.remove(selectedBorrower);
            //Save updated borroweer list to JSON
            jsonFileManager.saveBorrowers(borrowerList, borrowerFile);
            borrowerTable.getSelectionModel().clearSelection();

            Alert success = new Alert(Alert.AlertType.INFORMATION);
            success.getDialogPane().getStylesheets().add(getClass().
                    getResource("/css/style.css").toExternalForm());
            success.getDialogPane().getStyleClass().add("success");
            success.setTitle("Deletion Successful");
            success.setHeaderText("Borrower Deleted");
            success.setContentText(selectedBorrower.getFullName()
            + " has been successfully deleted.");
            success.showAndWait();
        }
    }

    private void createLoanScreen() {
        // Loan screen layout
        loanScreen = new VBox(15);
        loanScreenTitle = new Label("Loan Management");
        loanScreen.getChildren().add(loanScreenTitle);
        loanScreen.setPadding(new Insets(20));
        loanScreen.setAlignment(Pos.TOP_LEFT);
        loanScreenTitle.getStyleClass().add("screen-title");
        loanManageButton.setOnAction(event -> {
            root.setCenter(loanScreen);
            setActiveButton(loanManageButton);
        });

        vBoxLoan.setOnMouseClicked(event -> {
            root.setCenter(loanScreen);
            setActiveButton(loanManageButton);
        });

        //Create the loan table
        loanList = FXCollections.observableArrayList();
        loanTable = new TableView<>();
        loanTable.setItems(loanList);
        if (loanFile.exists() && loanFile.length() > 0) {
            List<LoanData> savedLoans = jsonFileManager.loadLoans(loanFile);

            for (LoanData data : savedLoans) {
                Equipment equipment = equipmentList.stream()
                        .filter(e -> e.getEquipmentId().equals(data.getEquipmentId()))
                        .findFirst()
                        .orElse(null);

                Borrower borrower = borrowerList.stream()
                        .filter(b -> b.getBorrowerId().equals(data.getBorrowerId()))
                        .findFirst()
                        .orElse(null);

                if (equipment != null && borrower != null) {
                    loanList.add(data.toLoanRecord(equipment, borrower));
                }
            }
        }
        loanTable.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY);

        loanIdColumn = new TableColumn("Loan ID");
        loanIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("loanId"));
        borrowerColumn = new TableColumn("Borrower");
        borrowerColumn.setCellValueFactory(cell ->{
            Borrower borrower = cell.getValue().getBorrower();
            String borrowerFullName =
                    (borrower != null) ? borrower.getFullName() : "";
            return new SimpleStringProperty(borrowerFullName);});
        equipmentColumn = new TableColumn("Equipment");
        equipmentColumn.setCellValueFactory(cell ->{
            Equipment equipment = cell.getValue().getEquipment();
            String equipmentName =
                    (equipment != null) ? equipment.getName() : "";
            return new SimpleStringProperty(equipmentName);});

        loanDateColumn = new TableColumn("Loan Date");
        loanDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("loanDate")
        );
        dueDateColumn = new TableColumn("Due Date");
        dueDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("dueDate")
        );
        returnDateColumn = new TableColumn("Return Date");
        returnDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("returnDate")
        );
        statusColumn = new TableColumn<>("Status");
        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        loanTable.getColumns().addAll(
                loanIdColumn,
                borrowerColumn,
                equipmentColumn,
                loanDateColumn,
                dueDateColumn,
                returnDateColumn,
                statusColumn);

        addLoanButton = new Button("Add Loan");
        addLoanButton.setOnAction(event -> addLoan());
        addLoanButton.getStyleClass().add("add-button");
        returnLoanButton =
                new Button("Return Equipment");
        returnLoanButton.setOnAction(event -> returnEquipment());
        returnLoanButton.getStyleClass().add("add-button");
        HBox loanActions = new HBox(10);
        loanActions.setAlignment(Pos.CENTER_LEFT);
        loanActions.getChildren()
                .addAll(addLoanButton, returnLoanButton);
        loanScreen.getChildren().addAll(loanActions, loanTable);
    }
    private void addLoan() {
        Stage addLoanStage = new Stage();
        addLoanStage.setTitle("Create New Loan");
        addLoanStage.setWidth(450);
        addLoanStage.setHeight(400);

        Label borrowerLabel = new Label("Select Borrower");
        borrowerComboBox = new ComboBox<>();
        borrowerComboBox.setItems(borrowerList);
        borrowerComboBox.setPrefWidth(350);

        Label equipmentLabel = new Label("Select Equipment");
        equipmentComboBox = new ComboBox<>();
        equipmentComboBox.setItems(equipmentList);
        equipmentComboBox.setPrefWidth(350);

        Label loanDateLabel = new Label("Loan Date");
        loanDatePicker = new DatePicker();
        loanDatePicker.setValue(LocalDate.now());

        Button saveBtn = new Button("Save");
        Button cancelBtn = new Button("Cancel");

        HBox loanFormButtons = new HBox(10);
        loanFormButtons.setAlignment(Pos.CENTER_RIGHT);
        loanFormButtons.getChildren().addAll(saveBtn, cancelBtn);

        VBox loanForm = new VBox(10);
        loanForm.setPadding(new Insets(15));
        loanForm.getChildren().addAll(
                borrowerLabel,
                borrowerComboBox,
                equipmentLabel,
                equipmentComboBox,
                loanDateLabel,
                loanDatePicker,
                loanFormButtons);
        saveBtn.setOnAction(event -> {
            Borrower selectedBorrower = borrowerComboBox.getValue();
            Equipment selectedEquipment = equipmentComboBox.getValue();
            LocalDate selectedLoanDate = loanDatePicker.getValue();
            if (selectedBorrower == null
                    || selectedEquipment == null || selectedLoanDate == null) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.getDialogPane().getStylesheets().add(
                        getClass().getResource("/css/style.css").toExternalForm()
                );
                alert.getDialogPane().getStyleClass().add("warning");
                alert.setTitle("Missing Information");
                alert.setHeaderText("Incomplete Loan Form");
                alert.setContentText("Please select a borrower, equipment, and loan date.");
                alert.showAndWait();
                return;
            }
            try{
                LoanRecord loanRecord = new LoanRecord(selectedLoanDate,
                        selectedEquipment, selectedBorrower);
                String message = loanRecord.createLoan();
                loanList.add(loanRecord);

                jsonFileManager.saveLoans(loanList, loanFile);
                jsonFileManager.saveEquipments(equipmentList, equipmentFile);

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.getDialogPane().getStylesheets().add(
                        getClass().getResource("/css/style.css").toExternalForm()
                );
                alert.getDialogPane().getStyleClass().add("success");
                alert.setTitle("Loan Created");
                alert.setHeaderText("Loan Successfully Created");
                alert.setContentText(message);
                alert.showAndWait();

                addLoanStage.close();
            }catch(InvalidInputException e){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.getDialogPane().getStylesheets().add(
                        getClass().getResource("/css/style.css").toExternalForm()
                );
                alert.getDialogPane().getStyleClass().add("warning");
                alert.setTitle("Loan Creation Error");
                alert.setHeaderText("Unable to Create Loan");
                alert.setContentText(e.getMessage());
                alert.showAndWait();
            }
        });
        cancelBtn.setOnAction(event -> addLoanStage.close());

        Scene loanFormScene = new Scene(loanForm);
        addLoanStage.setScene(loanFormScene);
        addLoanStage.showAndWait();
    }
    private void returnEquipment(){
        LoanRecord selectedLoan = loanTable
                .getSelectionModel().getSelectedItem();
        if(selectedLoan == null){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.getDialogPane().getStylesheets().add(getClass().
                    getResource("/css/style.css").toExternalForm());
            alert.getDialogPane().getStyleClass().add("warning");
            alert.setTitle("No Loan Selected");
            alert.setHeaderText("Please Select a Loan");
            alert.setContentText("Select a loan record before returning equipment.");
            alert.showAndWait();
            return;
        }
        try{
            String message = selectedLoan.closeLoan();

            jsonFileManager.saveLoans(loanList, loanFile);
            jsonFileManager.saveEquipments(equipmentList, equipmentFile);

            loanTable.refresh();
            equipmentTable.refresh();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.getDialogPane().getStylesheets().add(getClass().
                    getResource("/css/style.css").toExternalForm());
            alert.getDialogPane().getStyleClass().add("success");
            alert.setTitle("Equipment Returned");
            alert.setHeaderText("Return Successful");
            alert.setContentText(message);
            alert.showAndWait();

        }catch(InvalidInputException e){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.getDialogPane().getStylesheets().add(getClass().
                    getResource("/css/style.css").toExternalForm());
            alert.getDialogPane().getStyleClass().add("warning");
            alert.setTitle("Return Equipment Error");
            alert.setHeaderText("Unable to Return Equipment");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }

    }

    private void createEquipmentScreen() {
        // Equipment screen layout
        equipmentScreen = new VBox(15);
        equipmentScreenTitle = new Label("Equipment Management");
        equipmentScreen.getChildren().add(equipmentScreenTitle);
        equipmentScreen.setPadding(new Insets(20));
        equipmentScreen.setAlignment(Pos.TOP_LEFT);
        equipmentScreenTitle.getStyleClass().add("screen-title");
        equipmentManageButton.setOnAction(event -> {
            root.setCenter(equipmentScreen);
            setActiveButton(equipmentManageButton);
        });

        vBoxEquipment.setOnMouseClicked(event -> {
            root.setCenter(equipmentScreen);
            setActiveButton(equipmentManageButton);
        });

        addEquipmentButton = new Button("Add Equipment");
        addEquipmentButton.setOnAction(event -> addEquipment());
        addEquipmentButton.getStyleClass().add("add-button");

        editEquipmentButton = new Button("Edit Equipment");
        editEquipmentButton.setOnAction(event -> editEquipment());
        editEquipmentButton.getStyleClass().add("add-button");

        deleteEquipmentButton = new Button("Delete Equipment");
        deleteEquipmentButton.setOnAction(event -> deleteEquipment());
        deleteEquipmentButton.getStyleClass().add("add-button");

        equipmentActions = new HBox(10, addEquipmentButton,
                editEquipmentButton, deleteEquipmentButton);
        equipmentActions.setAlignment(Pos.CENTER_RIGHT);

        equipmentTable = new TableView<>();
        equipmentList = FXCollections.observableArrayList();
        equipmentTable.setItems(equipmentList);
        /*try {
            if (equipmentFile.exists() && equipmentFile.length() > 0) {

                // Load previously saved equipment
                equipmentList.setAll(
                        jsonFileManager.loadEquipments(equipmentFile));

            } else {

                // Load sample equipment if file is missing or empty
                loadSampleEquipment();
            }

        } catch (InvalidInputException e) {
            e.printStackTrace();
        }*/
        try {
            equipmentList.setAll(equipmentDAO.getAllEquipment());

        } catch (SQLException | InvalidInputException e) {
            e.printStackTrace();
        }

        idColumn = new TableColumn<>("Equipment ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("equipmentId"));

        nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        TableColumn<Equipment, String> typeColumn = new TableColumn<>("Type");

        typeColumn.setCellValueFactory(cellData -> {

            Equipment equipment = cellData.getValue();

            if (equipment instanceof ElectronicEquipment) {
                return new SimpleStringProperty("Electronic");
            } else if (equipment instanceof SportsEquipment) {
                return new SimpleStringProperty("Sports");
            }

            return new SimpleStringProperty("Unknown");
        });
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
                equipmentActions, equipmentTable, equipmentDetailsPanel);

        equipmentTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        displayEquipmentDetails(newValue);
                    }
                });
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
        jsonFileManager.saveEquipments(equipmentList, equipmentFile);
    }
    private void displayEquipmentDetails(Equipment equipment) {

        equipmentDetailsPanel.getChildren().clear();

        Label details = new Label("Equipment Details");
        details.getStyleClass().add("details");

        Label nameLabel = new Label("Name: " + equipment.getName());

        Label idLabel = new Label(
                "Equipment ID: " + equipment.getEquipmentId());

        Label priceLabel = new Label(String.format(
                "Purchase Price: $%.2f", equipment.getPurchasePrice()));

        Label rateLabel = new Label(String.format(
                "Rate: %.2f%%", equipment.getRate() * 100));

        Label rentalDaysLabel = new Label(String.format(
                "Rental Days: %d", equipment.getRentalDays()));

        String statusText = equipment.isAvailable()
                ? "Available" : "Unavailable";

        Label availabilityLabel = new Label(
                "Availability: " + statusText);

        equipmentDetailsPanel.getChildren().addAll(
                details,
                nameLabel,
                idLabel,
                priceLabel,
                rateLabel,
                rentalDaysLabel,
                availabilityLabel
        );

        if (equipment instanceof ElectronicEquipment) {

            ElectronicEquipment electronic =
                    (ElectronicEquipment) equipment;

            Label powerLabel = new Label(String.format(
                    "Power Rating: %.2f", electronic.getPowerRating()));

            Label warrantyLabel = new Label(
                    "Warranty: " + (electronic.isWarranty() ? "Yes" : "No"));

            equipmentDetailsPanel.getChildren().addAll(
                    powerLabel, warrantyLabel);

        } else if (equipment instanceof SportsEquipment) {

            SportsEquipment sport = (SportsEquipment) equipment;

            Label categoryLabel = new Label(
                    "Sports Category: " + sport.getSportsCategory());

            Label ageLabel = new Label(
                    "Recommended Age: " + sport.getRecommendedAge());

            equipmentDetailsPanel.getChildren().addAll(
                    categoryLabel, ageLabel);
        }
    }
    private void addEquipment() {
        // Add Equipment form
            Stage addEquipmentStage = new Stage();

            addEquipmentStage.setTitle("Add New Equipment");
            addEquipmentStage.setWidth(500);
            addEquipmentStage.setHeight(600);
            VBox formLayout = new VBox(15);
            formLayout.setPadding(new Insets(20));

            VBox specificFields = new VBox(10);

            Label formTitle = new Label("Register New Equipment");
            formTitle.getStyleClass().add("screen-title");
            formLayout.getChildren().add(formTitle);

            Label equipNameLabel = new Label("Equipment Name");
            TextField equipNameField = new TextField();
            equipNameField.setPromptText("Enter equipment name");

            Label purchasePriceLabel = new Label("Purchase Price (CAD)");
            TextField purchasePriceField = new TextField();
            purchasePriceField.setPromptText("Enter purchase price");

            Label rentalDaysLabel = new Label("Rental Days");
            TextField rentalDaysField = new TextField();
            rentalDaysField.setPromptText("Enter rental days");

            Label rentalRateLabel = new Label("Rental Rate %");
            TextField rentalRateField = new TextField();
            rentalRateField.setPromptText("Enter rental rate");

            CheckBox availabilityBox = new CheckBox("Available");

            ComboBox<String> equipmentComboBox = new ComboBox<>();
            equipmentComboBox.getItems().addAll("Electronic Equipment",
                    "Sports Equipment");
            equipmentComboBox.setPromptText("Select Equipment Type");
            formLayout.getChildren().add(equipmentComboBox);

            formLayout.getChildren().addAll(
                    equipNameLabel, equipNameField,
                    purchasePriceLabel, purchasePriceField,
                    rentalDaysLabel, rentalDaysField,
                    rentalRateLabel, rentalRateField,
                    availabilityBox
            );
            formLayout.getChildren().add(specificFields);

            Button saveButton = new Button("Save Equipment");
            saveButton.getStyleClass().add("add-button");
            Button cancelButton = new Button("Cancel");
            cancelButton.getStyleClass().add("cancel-button");

            //CANCEL BUTTON HANDLER
            cancelButton.setOnAction(cancelEvent -> {
                        addEquipmentStage.close();
                    });

                //Electronic equipment controls
                TextField powerField = new TextField();
                CheckBox warrantyBox = new CheckBox("Has Warranty");

                // Sports equipment controls
                TextField sportsCategoryField = new TextField();
                TextField ageField = new TextField();

                equipmentComboBox.setOnAction(e -> {
                    String selectedType = equipmentComboBox.getValue();
                    specificFields.getChildren().clear();
                    if (selectedType.equals("Electronic Equipment")) {
                        Label powerLabel = new Label("Power Rating");

                        powerField.setPromptText("Enter power rating ");
                        specificFields.getChildren().addAll(powerLabel,
                                powerField, warrantyBox);
                    } else if (selectedType.equals("Sports Equipment")) {
                        Label sportsCategoryLabel = new Label("Sports Category");

                        sportsCategoryField.setPromptText("Enter sports category");
                        Label ageLabel = new Label("Recommended Age");
                        ageField.setPromptText("Enter age");
                        specificFields.getChildren().addAll(sportsCategoryLabel,
                                sportsCategoryField, ageLabel, ageField);
                    }
                });
        // Save button
        /*saveButton.setOnAction(e -> {
            Equipment selectedEquipment =
                    equipmentTable.getSelectionModel().getSelectedItem();
            try {
                // STEP 1: Retrieve common field values
                String name = equipNameField.getText().trim();

                double purchasePrice = Double.parseDouble(
                        purchasePriceField.getText().trim());

                int rentalDays = Integer.parseInt(
                        rentalDaysField.getText().trim());

                double rate = Double.parseDouble(
                        rentalRateField.getText().trim()) / 100;

                boolean available = availabilityBox.isSelected();

                // STEP 2: Retrieve and validate equipment-specific values
                double powerRating = 0;
                boolean warranty = false;

                String sportsCategory = "";
                int recommendedAge = 0;

                // Retrieve equipment-specific values

                if (selectedEquipment  instanceof ElectronicEquipment) {

                    powerRating = Double.parseDouble(
                            powerField.getText().trim());

                    warranty = warrantyBox.isSelected();

                } else if (selectedEquipment instanceof SportsEquipment) {

                    sportsCategory = sportsCategoryField.getText().trim();

                    recommendedAge = Integer.parseInt(
                            ageField.getText().trim());
                }

                // STEP 3: Update common equipment properties
                selectedEquipment.setName(name);
                selectedEquipment.setPurchasePrice(purchasePrice);
                selectedEquipment.setRentalDays(rentalDays);
                selectedEquipment.setRate(rate);
                selectedEquipment.setAvailable(available);

                // STEP 4: Update equipment-specific properties
                if (selectedEquipment instanceof ElectronicEquipment) {

                    ElectronicEquipment electronic =
                            (ElectronicEquipment) selectedEquipment;

                    electronic.setPowerRating(powerRating);
                    electronic.setWarranty(warranty);

                } else if (selectedEquipment instanceof SportsEquipment) {

                    SportsEquipment sports =
                            (SportsEquipment) selectedEquipment;

                    sports.setSportsCategory(sportsCategory);
                    sports.setRecommendedAge(recommendedAge);
                }

                // STEP 5: Refresh the table and details panel
                equipmentTable.refresh();

                equipmentTable.getSelectionModel().select(selectedEquipment);

                displayEquipmentDetails(selectedEquipment);

                // STEP 6: Close the edit form
                addEquipmentStage.close();

            } catch (InvalidInputException ex) {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.getDialogPane().getStylesheets().add(getClass().
                        getResource("/css/style.css").toExternalForm());
                alert.getDialogPane().getStyleClass().add("warning");
                alert.setTitle("Invalid Equipment Details");
                alert.setHeaderText("Equipment validation failed");
                alert.setContentText(ex.getMessage());
                alert.showAndWait();

            } catch (NumberFormatException ex) {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.getDialogPane().getStylesheets().add(getClass().
                        getResource("/css/style.css").toExternalForm());
                alert.getDialogPane().getStyleClass().add("warning");
                alert.setTitle("Invalid Number");
                alert.setHeaderText("Please check your numeric entries");
                alert.setContentText(
                        "Please enter valid numeric values."
                );
                alert.showAndWait();
            }
        });*/
        saveButton.setOnAction(e -> {
            try {
                // STEP 1: Retrieve common field values
                String name = equipNameField.getText().trim();

                double purchasePrice = Double.parseDouble(
                        purchasePriceField.getText().trim());

                int rentalDays = Integer.parseInt(
                        rentalDaysField.getText().trim());

                double rate = Double.parseDouble(
                        rentalRateField.getText().trim()) / 100;

                boolean available = availabilityBox.isSelected();

                // STEP 2: Identify the selected equipment type
                String selectedType = equipmentComboBox.getValue();

                if (selectedType == null) {
                    throw new InvalidInputException(
                            "Please select an equipment type.");
                }

                // STEP 3: Retrieve equipment-specific values
                Equipment newEquipment;

                if (selectedType.equals("Electronic Equipment")) {

                    double powerRating = Double.parseDouble(
                            powerField.getText().trim());

                    boolean warranty = warrantyBox.isSelected();

                    String equipmentId = equipmentDAO.generateNextEquipmentId();

                    newEquipment = new ElectronicEquipment(
                            name,
                            purchasePrice,
                            available,
                            rate,
                            rentalDays,
                            powerRating,
                            warranty,
                            equipmentId
                    );

                } else if (selectedType.equals("Sports Equipment")) {

                    String sportsCategory =
                            sportsCategoryField.getText().trim();

                    int recommendedAge = Integer.parseInt(
                            ageField.getText().trim());

                    String equipmentId = equipmentDAO.generateNextEquipmentId();

                    newEquipment = new SportsEquipment(
                            name,
                            purchasePrice,
                            available,
                            rentalDays,
                            rate,
                            sportsCategory,
                            recommendedAge,
                            equipmentId
                    );

                } else {
                    throw new InvalidInputException(
                            "Invalid equipment type selected.");
                }

                // STEP 4: Add the new equipment to the list
                // STEP 4a: Save equipment to SQLite
                equipmentDAO.addEquipment(newEquipment);
                // STEP 4b: Add equipment to the observable list
                equipmentList.add(newEquipment);
                updateDashboardCounts();

                // STEP 5: Save the updated list to JSON
                jsonFileManager.saveEquipments(
                        equipmentList, equipmentFile);

                // STEP 6: Refresh the table and display the new equipment
                equipmentTable.refresh();

                equipmentTable.getSelectionModel().select(newEquipment);

                displayEquipmentDetails(newEquipment);

                // STEP 7: Close the add form
                addEquipmentStage.close();

            } catch (InvalidInputException ex) {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.getDialogPane().getStylesheets().add(
                        getClass().getResource("/css/style.css").toExternalForm());
                alert.getDialogPane().getStyleClass().add("warning");
                alert.setTitle("Invalid Equipment Details");
                alert.setHeaderText("Equipment validation failed");
                alert.setContentText(ex.getMessage());
                alert.showAndWait();

            } catch (NumberFormatException ex) {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.getDialogPane().getStylesheets().add(
                        getClass().getResource("/css/style.css").toExternalForm());
                alert.getDialogPane().getStyleClass().add("warning");
                alert.setTitle("Invalid Number");
                alert.setHeaderText("Please check your numeric entries");
                alert.setContentText(
                        "Please enter valid numeric values.");
                alert.showAndWait();
            } catch (SQLException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.getDialogPane().getStylesheets().add(
                        getClass().getResource("/css/style.css").toExternalForm());
                alert.getDialogPane().getStyleClass().add("warning");
                alert.setTitle("Database Error");
                alert.setHeaderText("Unable to Save Equipment");
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });


                HBox buttonBox = new HBox(10);
                buttonBox.getChildren().addAll(saveButton, cancelButton);
                formLayout.getChildren().add(buttonBox);


                ScrollPane scrollPane = new ScrollPane(formLayout);
                scrollPane.setFitToWidth(true);
                scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

                Scene formScene = new Scene(scrollPane);
                formScene.getStylesheets().add(getClass()
                        .getResource("/css/style.css").toExternalForm());
                addEquipmentStage.setScene(formScene);
                addEquipmentStage.show();

    }
    private void editEquipment() {
        // Get the selected equipment
        Equipment selectedEquipment =
                equipmentTable.getSelectionModel().getSelectedItem();

        if (selectedEquipment != null) {

            Stage editEquipmentStage = new Stage();
            editEquipmentStage.setTitle("Edit Equipment");
            editEquipmentStage.setWidth(500);
            editEquipmentStage.setHeight(600);

            Label nameLabel = new Label("Equipment Name");
            TextField nameField = new TextField();
            nameField.setText(selectedEquipment.getName());

            Label purchasePriceLabel = new Label("Purchase Price");
            TextField purchasePriceField = new TextField();
            purchasePriceField.setText(
                    String.valueOf(selectedEquipment.getPurchasePrice()));

            Label rentalDaysLabel = new Label("Rental Days");
            TextField rentalDaysField = new TextField();
            rentalDaysField.setText(
                    String.valueOf(selectedEquipment.getRentalDays()));

            Label rentalRateLabel = new Label("Rental Rate");
            TextField rentalRateField = new TextField();
            rentalRateField.setText(
                    String.valueOf(selectedEquipment.getRate() * 100));

            CheckBox availableCheckBox = new CheckBox("Available");
            availableCheckBox.setSelected(
                    selectedEquipment.isAvailable());

            VBox editFormLayout = new VBox(15);
            editFormLayout.setPadding(new Insets(20));

            Label editFormTitle =
                    new Label("Update Equipment Details");
            editFormTitle.getStyleClass().add("screen-title");

            VBox specificFields = new VBox(10);

            // Create equipment-specific controls only once
            TextField powerField = new TextField();
            CheckBox warrantyCheckBox =
                    new CheckBox("Has Warranty");

            TextField sportsCategoryField = new TextField();
            TextField ageField = new TextField();

            if (selectedEquipment instanceof ElectronicEquipment) {

                ElectronicEquipment electronic =
                        (ElectronicEquipment) selectedEquipment;

                Label powerLabel = new Label("Power Rating");

                powerField.setText(
                        String.valueOf(electronic.getPowerRating()));

                warrantyCheckBox.setSelected(
                        electronic.isWarranty());

                specificFields.getChildren().addAll(
                        powerLabel, powerField, warrantyCheckBox);

            } else if (selectedEquipment instanceof SportsEquipment) {

                SportsEquipment sports =
                        (SportsEquipment) selectedEquipment;

                Label sportsLabel = new Label("Sports Category");

                sportsCategoryField.setText(
                        sports.getSportsCategory());

                Label ageLabel = new Label("Recommended Age");

                ageField.setText(
                        String.valueOf(sports.getRecommendedAge()));

                specificFields.getChildren().addAll(
                        sportsLabel, sportsCategoryField,
                        ageLabel, ageField);
            }

            Button saveButton = new Button("Save Equipment");
            saveButton.getStyleClass().add("add-button");
            Button cancelButton = new Button("Cancel");
            cancelButton.getStyleClass().add("cancel-button");

            HBox editFormButtons = new HBox(10);
            editFormButtons.setAlignment(Pos.CENTER_RIGHT);
            editFormButtons.getChildren().addAll(
                    saveButton, cancelButton);

            editFormLayout.getChildren().addAll(
                    editFormTitle,
                    nameLabel, nameField,
                    purchasePriceLabel, purchasePriceField,
                    rentalDaysLabel, rentalDaysField,
                    rentalRateLabel, rentalRateField,
                    availableCheckBox, specificFields,
                    editFormButtons);

            // Save button
            saveButton.setOnAction(e -> {

                try {
                    // STEP 1: Retrieve common values
                    String name = nameField.getText().trim();

                    double purchasePrice = Double.parseDouble(
                            purchasePriceField.getText().trim());

                    int rentalDays = Integer.parseInt(
                            rentalDaysField.getText().trim());

                    double rate = Double.parseDouble(
                            rentalRateField.getText().trim()) / 100;

                    boolean available = availableCheckBox.isSelected();

                    // STEP 2: Retrieve equipment-specific values
                    double powerRating = 0;
                    boolean warranty = false;

                    String sportsCategory = "";
                    int recommendedAge = 0;

                    if (selectedEquipment instanceof ElectronicEquipment) {

                        powerRating = Double.parseDouble(
                                powerField.getText().trim());

                        warranty = warrantyCheckBox.isSelected();

                    } else if (selectedEquipment instanceof SportsEquipment) {

                        sportsCategory = sportsCategoryField.getText().trim();

                        recommendedAge = Integer.parseInt(
                                ageField.getText().trim());
                    }

                    // STEP 3: Create a temporary equipment object
                    Equipment updatedEquipment;

                    if (selectedEquipment instanceof ElectronicEquipment electronic) {

                        updatedEquipment = new ElectronicEquipment(
                                name,
                                purchasePrice,
                                available,
                                rate,
                                rentalDays,
                                powerRating,
                                warranty,
                                electronic.getEquipmentId()
                        );

                    } else if (selectedEquipment instanceof SportsEquipment sports) {

                        updatedEquipment = new SportsEquipment(
                                name,
                                purchasePrice,
                                available,
                                rentalDays,
                                rate,
                                sportsCategory,
                                recommendedAge,
                                sports.getEquipmentId()
                        );

                    } else {
                        throw new InvalidInputException("Unknown equipment type.");
                    }

                    // STEP 4: Update SQLite first
                    equipmentDAO.updateEquipment(updatedEquipment);

                    // STEP 5: Update the existing object after successful DB update
                    selectedEquipment.setName(name);
                    selectedEquipment.setPurchasePrice(purchasePrice);
                    selectedEquipment.setRentalDays(rentalDays);
                    selectedEquipment.setRate(rate);
                    selectedEquipment.setAvailable(available);

                    if (selectedEquipment instanceof ElectronicEquipment electronic) {
                        electronic.setPowerRating(powerRating);
                        electronic.setWarranty(warranty);

                    } else if (selectedEquipment instanceof SportsEquipment sports) {
                        sports.setSportsCategory(sportsCategory);
                        sports.setRecommendedAge(recommendedAge);
                    }

                    // STEP 6: Refresh the table and dashboard
                    equipmentTable.refresh();
                    updateDashboardCounts();

                    equipmentTable.getSelectionModel().select(selectedEquipment);
                    displayEquipmentDetails(selectedEquipment);

                    // STEP 7: Close the form
                    editEquipmentStage.close();

                } catch (InvalidInputException ex) {

                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.getDialogPane().getStylesheets().add(
                            getClass().getResource("/css/style.css").toExternalForm());
                    alert.getDialogPane().getStyleClass().add("warning");
                    alert.setTitle("Invalid Equipment Details");
                    alert.setHeaderText("Equipment validation failed");
                    alert.setContentText(ex.getMessage());
                    alert.showAndWait();

                } catch (NumberFormatException ex) {

                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.getDialogPane().getStylesheets().add(
                            getClass().getResource("/css/style.css").toExternalForm());
                    alert.getDialogPane().getStyleClass().add("warning");
                    alert.setTitle("Invalid Number");
                    alert.setHeaderText("Please check your numeric entries");
                    alert.setContentText("Please enter valid numeric values.");
                    alert.showAndWait();

                } catch (SQLException ex) {

                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.getDialogPane().getStylesheets().add(
                            getClass().getResource("/css/style.css").toExternalForm());
                    alert.getDialogPane().getStyleClass().add("warning");
                    alert.setTitle("Database Error");
                    alert.setHeaderText("Unable to Update Equipment");
                    alert.setContentText(ex.getMessage());
                    alert.showAndWait();
                }
            });

            // Cancel button
            cancelButton.setOnAction(e ->
                    editEquipmentStage.close());

            ScrollPane scrollPane = new ScrollPane(editFormLayout);
            scrollPane.setFitToWidth(true);
            scrollPane.setVbarPolicy(
                    ScrollPane.ScrollBarPolicy.AS_NEEDED);

            Scene editScene = new Scene(scrollPane);

            editScene.getStylesheets().add(
                    getClass().getResource("/css/style.css")
                            .toExternalForm());

            editEquipmentStage.setScene(editScene);
            editEquipmentStage.show();

        } else {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.getDialogPane().getStylesheets().add(getClass().
                    getResource("/css/style.css").toExternalForm());
            alert.getDialogPane().getStyleClass().add("warning");
            alert.setTitle("No Equipment Selected");
            alert.setHeaderText("Please select an equipment item");
            alert.setContentText(
                    "Select an equipment item from the table before editing.");
            alert.showAndWait();
        }
    }
    private void deleteEquipment() {
        Equipment selectedEquipment =
                equipmentTable.getSelectionModel().getSelectedItem();

        if (selectedEquipment == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.getDialogPane().getStylesheets().add(getClass().
                    getResource("/css/style.css").toExternalForm());
            alert.getDialogPane().getStyleClass().add("warning");
            alert.setTitle("No Equipment Selected");
            alert.setHeaderText("Please select an equipment item");
            alert.setContentText(
                    "Select an equipment item from the table before deleting."
            );
            alert.showAndWait();
            return;
        }
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.getDialogPane().getStylesheets().add(getClass().
                getResource("/css/style.css").toExternalForm());
        confirmation.getDialogPane().getStyleClass().add("warning");
        confirmation.setTitle("Confirm Deletion");
        confirmation.setHeaderText("Delete Equipment");
        confirmation.setContentText(
                "Are you sure you want to delete "
                        + selectedEquipment.getName() + "?"
        );
        Optional<ButtonType> result = confirmation.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {

            try {
                equipmentDAO.deleteEquipment(
                        selectedEquipment.getEquipmentId());

                equipmentList.remove(selectedEquipment);

                updateDashboardCounts();

                equipmentTable.getSelectionModel().clearSelection();

                equipmentDetailsPanel.getChildren().clear();
                equipmentDetailsPanel.getChildren().add(
                        new Label("Select equipment to view details.")
                );
                //Display success message
                Alert success = new Alert(Alert.AlertType.INFORMATION);
                success.getDialogPane().getStylesheets().add(
                        getClass().getResource("/css/style.css").toExternalForm());
                success.getDialogPane().getStyleClass().add("success");

                success.setTitle("Deletion Successful");
                success.setHeaderText("Equipment Deleted");

                success.setContentText(
                        selectedEquipment.getName()
                                + " has been successfully deleted."
                );

                success.showAndWait();

            } catch (SQLException ex) {
                // Display a database error Alert here.
                Alert error = new Alert(Alert.AlertType.ERROR);
                error.getDialogPane().getStylesheets().add(
                        getClass().getResource("/css/style.css").toExternalForm());
                error.getDialogPane().getStyleClass().add("error");

                error.setTitle("Deletion Failed");
                error.setHeaderText("Unable to Delete Equipment");
                error.setContentText(
                        "The equipment could not be deleted. "
                                + "It may be associated with an existing loan record."
                );

                error.showAndWait();
            }
        }
    }

    private void createReportsScreen() {
        //REPORT SCREEN
        reportsScreen = new VBox(15);
        reportsScreenTitle = new Label("Reports");
        reportsScreen.getChildren().add(reportsScreenTitle);
        reportsScreen.setPadding(new Insets(20));
        reportsScreen.setAlignment(Pos.TOP_LEFT);
        reportsScreenTitle.getStyleClass().add("screen-title");
        reportsButton.setOnAction(event -> {
            root.setCenter(reportsScreen);
            setActiveButton(reportsButton);
        });

        reportComboBox = new ComboBox<>();
        reportComboBox.getItems().addAll(
                "Equipment Inventory Report",
                "Active Loans Report",
                "Days Overdue",
                "Borrower Report",
                "Loan History Report"
        );
        reportComboBox.setPromptText("Select a Report");
        reportComboBox.setPrefWidth(350);
        reportComboBox.setOnAction(event -> {
            String selectedReport = reportComboBox.getValue();
            generateReport(selectedReport);
        });


        reportDisplayArea = new VBox(10);
        reportDisplayArea.setPadding(new Insets(15));

        reportsScreen.getChildren().addAll(reportComboBox, reportDisplayArea);


    }
    private void generateReport(String selectedReport) {
        switch (selectedReport) {
            case "Equipment Inventory Report":
                generateEquipmentInventoryReport(); break;
            case "Active Loans Report":
                generateActiveLoansReport();
                break;
            case "Days Overdue":
                generateOverdueLoansReport();
                break;
            case "Borrower Report":
                generateBorrowerReport();
                break;
            case "Loan History Report":
                generateLoanHistoryReport(); break;
        }
    }
    private void generateEquipmentInventoryReport() {
        equipmentReportTable = new TableView<>();
        equipmentReportTable.setItems(equipmentList);
        equipmentReportTable.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS
        );
        reportEquipmentIdColumn = new TableColumn<>("Equipment ID");
        reportEquipmentIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("equipmentId"));
        reportEquipmentNameColumn = new TableColumn<>("Equipment Name");
        reportEquipmentNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("name")
        );

        reportTypeColumn = new TableColumn<>("Type");

        reportTypeColumn.setCellValueFactory(cellData -> {
            Equipment equipment = cellData.getValue();

            if (equipment instanceof ElectronicEquipment) {
                return new SimpleStringProperty("Electronic");
            } else if (equipment instanceof SportsEquipment) {
                return new SimpleStringProperty("Sports");
            }

            return new SimpleStringProperty("Unknown");
        });

        reportPurchasePriceColumn = new TableColumn<>("Purchase Price");
        reportPurchasePriceColumn.setCellValueFactory(
                new PropertyValueFactory<>("purchasePrice")
        );
        reportRentalDaysColumn =  new TableColumn<>("Rental Days");
        reportRentalDaysColumn.setCellValueFactory(
                new PropertyValueFactory<>("rentalDays")
        );
        reportRateColumn =  new TableColumn<>("Rate");
        reportRateColumn.setCellValueFactory(
                new PropertyValueFactory<>("rate")
        );
        reportAvailabilityColumn =  new TableColumn<>("Availability");
        reportAvailabilityColumn.setCellValueFactory(cellData ->{
            Equipment equipment = cellData.getValue();
            return new SimpleStringProperty(
                    equipment.isAvailable() ? "Available" : "Unavailable"
            );
        });

        equipmentReportTable.getColumns().addAll(
                reportEquipmentIdColumn,
                reportEquipmentNameColumn,
                reportTypeColumn,
                reportPurchasePriceColumn,
                reportAvailabilityColumn,
                reportRentalDaysColumn,
                reportRateColumn);
        reportDisplayArea.getChildren().clear();
        reportDisplayArea.getChildren().add(equipmentReportTable);
    }
    private void generateActiveLoansReport() {
        activeLoansReportTable = new TableView<>();
        activeLoansReportTable.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS
        );

        //Active loans report should only show equipment that has been loaned
        // out and has not been returned. We use Java Streams to filter the loans
        List<LoanRecord> activeLoans = loanList.stream()
                .filter(loan ->
                        LoanRecord.STATUS_ACTIVE.equals(loan.getStatus()))
                .toList();
        activeLoansReportTable.setItems(
                FXCollections.observableArrayList(activeLoans));

        activeLoanIdColumn =  new TableColumn<>("Loan ID");
        activeLoanIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("loanId")
        );
        activeBorrowerColumn =  new TableColumn<>("Borrower Name");
        activeBorrowerColumn.setCellValueFactory(cellData ->{
            Borrower borrower = cellData.getValue().getBorrower();
            return new SimpleStringProperty(borrower.getFullName());
        });
        activeEquipmentColumn =   new TableColumn<>("Equipment");
        activeEquipmentColumn.setCellValueFactory(cellData ->{
            Equipment equipment = cellData.getValue().getEquipment();
            return new SimpleStringProperty(equipment.getName());
        });
        activeLoanDateColumn =   new TableColumn<>("Loan Date");
        activeLoanDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("loanDate")
        );
        activeDueDateColumn = new TableColumn<>("Due Date");
        activeDueDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("dueDate")
        );
        activeStatusColumn =  new TableColumn<>("Status");
        activeStatusColumn.setCellValueFactory(cellData -> {
            LoanRecord loan = cellData.getValue();
            return new SimpleStringProperty(
                    loan.getStatus());
        });

        activeLoansReportTable.getColumns().addAll(
                activeLoanIdColumn,
                activeBorrowerColumn,
                activeEquipmentColumn,
                activeLoanDateColumn,
                activeDueDateColumn,
                activeStatusColumn
        );
        reportDisplayArea.getChildren().clear();
        reportDisplayArea.getChildren().add(activeLoansReportTable);
    }
    private void generateOverdueLoansReport() {
        overdueLoansReportTable = new TableView<>();

        overdueLoansReportTable.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS
        );
        List<LoanRecord> overdueLoans = loanList.stream()
                .filter(loan ->
                        LoanRecord.STATUS_ACTIVE.equals(loan.getStatus())
                                && loan.getDueDate().isBefore(LocalDate.now()))
                .toList();
        overdueLoansReportTable.setItems(
                FXCollections.observableArrayList(overdueLoans));
        overdueLoanIdColumn = new TableColumn<>("Loan ID");
        overdueLoanIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("loanId")
        );
        overdueBorrowerColumn = new TableColumn<>("Borrower Name");
        overdueBorrowerColumn.setCellValueFactory(cellData -> {
            Borrower borrower = cellData.getValue().getBorrower();
            return new SimpleStringProperty(borrower.getFullName());
        });
        overdueEquipmentColumn = new TableColumn<>("Equipment");
        overdueEquipmentColumn.setCellValueFactory(cellData -> {
            Equipment equipment = cellData.getValue().getEquipment();
            return new SimpleStringProperty(equipment.getName());
        });
        overdueLoanDateColumn = new TableColumn<>("Loan Date");
        overdueLoanDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("loanDate")
        );
        overdueDueDateColumn = new TableColumn<>("Due Date");
        overdueDueDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("dueDate")
        );
        daysOverdueColumn = new TableColumn<>("Days Overdue");
        daysOverdueColumn.setCellValueFactory(cellData -> {
            LoanRecord loan = cellData.getValue();
            long daysOverdue = ChronoUnit.DAYS.between(
                    loan.getDueDate(),
                    LocalDate.now());
            return new SimpleLongProperty(daysOverdue).asObject();
        });
        overdueLoansReportTable.getColumns().addAll(
                overdueLoanIdColumn,
                overdueBorrowerColumn,
                overdueEquipmentColumn,
                overdueLoanDateColumn,
                overdueDueDateColumn,
                daysOverdueColumn
        );
        reportDisplayArea.getChildren().clear();
        reportDisplayArea.getChildren().add(overdueLoansReportTable);
    }
    private void generateBorrowerReport(){
        borrowerReportTable = new TableView<>();
        borrowerReportTable.setItems(borrowerList);
        borrowerReportTable.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS
        );
        reportBorrowerIdColumn =  new TableColumn<>("Borrower ID");
        reportBorrowerIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("borrowerId")
        );
        reportBorrowerNameColumn =  new TableColumn<>("Full Name");
        reportBorrowerNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("fullName")
        );
        reportBorrowerPhoneColumn =  new TableColumn<>("Phone Number");
        reportBorrowerPhoneColumn.setCellValueFactory(
                new PropertyValueFactory<>("phoneNumber")
        );
        borrowerStreetAddressColumn = new TableColumn<>("Street Address");
        borrowerStreetAddressColumn.setCellValueFactory(
                new PropertyValueFactory<>("streetAddress")
        );
        borrowerCityColumn =  new TableColumn<>("City");
        borrowerCityColumn.setCellValueFactory(
                new PropertyValueFactory<>("city")
        );
        borrowerProvinceColumn =   new TableColumn<>("Province");
        borrowerProvinceColumn.setCellValueFactory(
                new PropertyValueFactory<>("province")
        );
        borrowerPostalCodeColumn =  new TableColumn<>("Postal Code");
        borrowerPostalCodeColumn.setCellValueFactory(
                new PropertyValueFactory<>("postalCode")
        );


        //noinspection unchecked
        borrowerReportTable.getColumns().addAll(
                reportBorrowerIdColumn,
                reportBorrowerNameColumn,
                reportBorrowerPhoneColumn,
                borrowerStreetAddressColumn,
                borrowerCityColumn,
                borrowerProvinceColumn,
                borrowerPostalCodeColumn
        );

        reportDisplayArea.getChildren().clear();
        reportDisplayArea.getChildren().add(borrowerReportTable);
    }
    private void generateLoanHistoryReport(){
        loanHistoryReportTable = new TableView<>();
        loanHistoryReportTable.setItems(loanList);
        loanHistoryReportTable.setColumnResizePolicy(
               TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS
        );
        historyLoanIdColumn =  new TableColumn<>("Loan ID");
        historyLoanIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("loanId")
        );
        historyBorrowerColumn =  new TableColumn<>("Borrower Name");
        historyBorrowerColumn.setCellValueFactory(cellData ->{
            Borrower borrower = cellData.getValue().getBorrower();
            return new SimpleStringProperty(borrower.getFullName());
        });
        historyEquipmentColumn =  new TableColumn<>("Equipment");
        historyEquipmentColumn.setCellValueFactory(cellData ->{
            Equipment equipment = cellData.getValue().getEquipment();
            return new SimpleStringProperty(equipment.getName());
        });
        historyLoanDateColumn =  new TableColumn<>("Loan Date");
        historyLoanDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("loanDate")
        );
        historyDueDateColumn =  new TableColumn<>("Due Date");
        historyDueDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("dueDate")
        );
        historyReturnDateColumn =  new TableColumn<>("Return Date");
        historyReturnDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("returnDate")
        );
        historyStatusColumn =  new TableColumn<>("Status");
        historyStatusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        loanHistoryReportTable.getColumns().addAll(
                historyLoanIdColumn,
                historyBorrowerColumn,
                historyEquipmentColumn,
                historyLoanDateColumn,
                historyDueDateColumn,
                historyReturnDateColumn,
                historyStatusColumn
        );
        reportDisplayArea.getChildren().clear();
        reportDisplayArea.getChildren().add(loanHistoryReportTable);
    }

    private void updateDashboardCounts() {

        equipmentCountLabel.setText(
                String.valueOf(equipmentList.size()));

        borrowerCountLabel.setText(
                String.valueOf(borrowerList.size()));

        long activeLoans = loanList.stream()
                .filter(loan -> LoanRecord.STATUS_ACTIVE.equals(loan.getStatus()))
                .count();

        activeLoanCountLabel.setText(
                String.valueOf(activeLoans));
    }


    public static void main(String[] args) {
        launch(args);
    }
}




