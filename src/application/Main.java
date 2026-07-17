package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Ana layout
        VBox mainLayout = new VBox(10);
        mainLayout.setPadding(new Insets(20));
        mainLayout.setAlignment(Pos.CENTER);

        // Başlık
        Label titleLabel = new Label("EMPLOYEE SALARY CALCULATOR");
        titleLabel.setStyle("-fx-font-size: 18; -fx-font-weight: bold;");

        // Çalışan tipi seçimi
        HBox employeeTypeBox = new HBox(10);
        employeeTypeBox.setAlignment(Pos.CENTER_LEFT);
        Label employeeTypeLabel = new Label("Choose Employee Type:");
        ComboBox<String> employeeTypeComboBox = new ComboBox<>();
        employeeTypeComboBox.getItems().addAll("Salaried Employee", "Hourly Employee", 
                                               "Commission Employee", "Base Plus Commission Employee", "None");
        employeeTypeComboBox.setValue("Salaried Employee");
        employeeTypeBox.getChildren().addAll(employeeTypeLabel, employeeTypeComboBox);

        // Çalışan bilgileri
        GridPane inputGrid = new GridPane();
        inputGrid.setHgap(10);
        inputGrid.setVgap(10);
        inputGrid.setPadding(new Insets(10));
        inputGrid.setStyle("-fx-border-color: lightblue; -fx-border-width: 2; -fx-padding: 10;");

        TextField firstNameField = new TextField();
        TextField lastNameField = new TextField();
        TextField ssnField = new TextField();
        TextField searchSsnField = new TextField();
        TextField salaryField = new TextField();
        TextField weeklySalaryField = new TextField();
        TextField wageField = new TextField();
        TextField hoursField = new TextField();
        TextField baseSalaryField = new TextField();
        TextField commissionRateField = new TextField();
        TextField grossSalesField = new TextField();

        inputGrid.add(new Label("First Name"), 0, 0);
        inputGrid.add(firstNameField, 1, 0);
        inputGrid.add(new Label("Last Name"), 0, 1);
        inputGrid.add(lastNameField, 1, 1);
        inputGrid.add(new Label("SSN"), 0, 2);
        inputGrid.add(ssnField, 1, 2);
        inputGrid.add(new Label("Search/Update SSN"), 0, 3);
        inputGrid.add(searchSsnField, 1, 3);
        inputGrid.add(new Label("SALARY"), 0, 4);
        inputGrid.add(salaryField, 1, 4);

        inputGrid.add(new Label("Gross Sales"), 2, 0);
        inputGrid.add(grossSalesField, 3, 0);
        inputGrid.add(new Label("Commission Rate"), 2, 1);
        inputGrid.add(commissionRateField, 3, 1);
        inputGrid.add(new Label("Base Salary"), 2, 2);
        inputGrid.add(baseSalaryField, 3, 2);
        inputGrid.add(new Label("Weekly Salary"), 2, 3);
        inputGrid.add(weeklySalaryField, 3, 3);
        inputGrid.add(new Label("Wage"), 2, 4);
        inputGrid.add(wageField, 3, 4);
        inputGrid.add(new Label("Hours"), 2, 5);
        inputGrid.add(hoursField, 3, 5);

        // Butonlar
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);

        Button addButton = new Button("Add");
        Button searchButton = new Button("Search by SSN");
        Button updateButton = new Button("Update by SSN");
        Button clearButton = new Button("Clean textFields");

        buttonBox.getChildren().addAll(addButton, searchButton, updateButton, clearButton);

        // Buton işlevleri
        clearButton.setOnAction(e -> {
            firstNameField.clear();
            lastNameField.clear();
            ssnField.clear();
            searchSsnField.clear();
            salaryField.clear();
            weeklySalaryField.clear();
            wageField.clear();
            hoursField.clear();
            baseSalaryField.clear();
            commissionRateField.clear();
            grossSalesField.clear();
            employeeTypeComboBox.setValue("None");
        });

        // "Add" butonunun işlevi
        addButton.setOnAction(e -> {
            String firstName = firstNameField.getText();
            String lastName = lastNameField.getText();
            String ssn = ssnField.getText();
            String employeeType = employeeTypeComboBox.getValue();
            String salary = salaryField.getText();
            String weeklySalary = weeklySalaryField.getText();
            String wage = wageField.getText();
            String hours = hoursField.getText();
            String baseSalary = baseSalaryField.getText();
            String commissionRate = commissionRateField.getText();
            String grossSales = grossSalesField.getText();

            addEmployeeToFile(firstName, lastName, ssn, employeeType, salary, weeklySalary, wage, hours, 
                              baseSalary, commissionRate, grossSales);

            // Input alanlarını temizle
            clearButton.fire();
        });

        // "Search by SSN" butonunun işlevi
        searchButton.setOnAction(e -> {
            String ssn = searchSsnField.getText();
            searchEmployeeBySSN(ssn);
        });

        // "Update by SSN" butonunun işlevi
        updateButton.setOnAction(e -> {
            String ssn = searchSsnField.getText();
            String firstName = firstNameField.getText();
            String lastName = lastNameField.getText();
            String employeeType = employeeTypeComboBox.getValue();

            updateEmployeeInFile(ssn, firstName, lastName, employeeType);
        });

        // Ana layout'a ekle
        mainLayout.getChildren().addAll(titleLabel, employeeTypeBox, inputGrid, buttonBox);

        // Sahne oluşturma
        Scene scene = new Scene(mainLayout, 700, 500);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Employee Salary Calculator");
        primaryStage.show();
    }

    // Çalışan ekleme işlevi
    public void addEmployeeToFile(String firstName, String lastName, String ssn, String employeeType,
                                   String salary, String weeklySalary, String wage, String hours, 
                                   String baseSalary, String commissionRate, String grossSales) {
        try (FileWriter writer = new FileWriter("employees.txt", true)) {
            writer.write(firstName + "," + lastName + "," + ssn + "," + employeeType + ","
                    + salary + "," + weeklySalary + "," + wage + "," + hours + ","
                    + baseSalary + "," + commissionRate + "," + grossSales + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // SSN ile çalışan arama işlevi
    public void searchEmployeeBySSN(String ssn) {
        try (BufferedReader reader = new BufferedReader(new FileReader("employees.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] employeeDetails = line.split(",");
                if (employeeDetails[2].equals(ssn)) {
                    System.out.println("Employee found: " + line);
                    break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // SSN ile çalışan güncelleme işlevi
    public void updateEmployeeInFile(String ssn, String firstName, String lastName, String employeeType) {
        // Veritabanı güncelleme işlemi burada yapılabilir
        // Şu an için bu sadece örnek olarak eklenmiştir
        System.out.println("Employee with SSN: " + ssn + " updated to: " + firstName + " " + lastName + " (" + employeeType + ")");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
