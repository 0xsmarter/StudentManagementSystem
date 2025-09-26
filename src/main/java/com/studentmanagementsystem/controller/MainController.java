package com.studentmanagementsystem.controller;

import com.studentmanagementsystem.model.Student;
import com.studentmanagementsystem.model.Lecturer;
import com.studentmanagementsystem.model.TimetableEntry;
import com.studentmanagementsystem.service.DataService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.regex.Pattern;

public class MainController {
    @FXML private VBox homePane, studentPane, lecturerPane, managerPane, timetablePane;
    @FXML private TextField managerStudentIdField, managerStudentNameField, managerStudentEmailField, managerStudentCourseField;
    @FXML private TextField managerLecturerIdField, managerLecturerNameField, managerLecturerDateField, managerLecturerEmailField;
    @FXML private TextField timetableCourseField, timetableLecturerField, timetableTimeField, timetableRoomField;
    @FXML private ChoiceBox<String> timetableDayChoice;
    @FXML private TableView<Student> studentTable, managerStudentTable;
    @FXML private TableView<Lecturer> lecturerTable, managerLecturerTable;
    @FXML private TableView<TimetableEntry> timetableTable;
    @FXML private TableColumn<Student, String> studentIdCol, studentNameCol, studentEmailCol, studentCourseCol, studentAttendanceCol;
    @FXML private TableColumn<Lecturer, String> lecturerIdCol, lecturerNameCol, lecturerDateCol, lecturerEmailCol, lecturerStatusCol;
    @FXML private TableColumn<TimetableEntry, String> timetableCourseCol, timetableLecturerCol, timetableDayCol, timetableTimeCol, timetableRoomCol;
    @FXML private TableColumn<Student, String> managerStudentIdCol, managerStudentNameCol, managerStudentEmailCol, managerStudentCourseCol;
    @FXML private TableColumn<Lecturer, String> managerLecturerIdCol, managerLecturerNameCol, managerLecturerDateCol, managerLecturerEmailCol;

    private DataService dataService = new DataService();
    private static final Pattern TIME_PATTERN = Pattern.compile("^([0-1]?[0-9]|2[0-3]):[0-5][0-9]-([0-1]?[0-9]|2[0-3]):[0-5][0-9]$");
    private static final Pattern DATE_PATTERN = Pattern.compile("^\\d{4}-\\d{2}-\\d{2}$");

    @FXML
    private void initialize() {
        // Initialize student table columns
        studentIdCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getId()));
        studentNameCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getName()));
        studentEmailCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getEmail()));
        studentCourseCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getCourse()));
        studentAttendanceCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getAttendance()));

        // Initialize lecturer table columns
        lecturerIdCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getId()));
        lecturerNameCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getName()));
        lecturerDateCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getDate()));
        lecturerEmailCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getEmail()));
        lecturerStatusCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getClassStatus()));

        // Initialize manager lecturer table columns
        managerLecturerIdCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getId()));
        managerLecturerNameCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getName()));
        managerLecturerDateCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getDate()));
        managerLecturerEmailCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getEmail()));

        // Initialize timetable table columns
        timetableCourseCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getCourse()));
        timetableLecturerCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getLecturer()));
        timetableDayCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getDay()));
        timetableTimeCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getTime()));
        timetableRoomCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getRoom()));

        // Initialize manager student table columns
        managerStudentIdCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getId()));
        managerStudentNameCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getName()));
        managerStudentEmailCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getEmail()));
        managerStudentCourseCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getCourse()));

        // Initialize timetable day choice box
        timetableDayChoice.setItems(FXCollections.observableArrayList(
                "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"
        ));
        timetableDayChoice.setValue("Monday");

        // Add sample data
        dataService.addStudent(new Student("S001", "John Doe", "john@example.com", "Computer Science", "Absent"));
        dataService.addStudent(new Student("S002", "Jane Smith", "jane@example.com", "Mathematics", "Absent"));
        dataService.addLecturer(new Lecturer("L001", "Dr. Alice Brown", "2020-01-15", "alice@uni.edu", "Idle"));
        dataService.addLecturer(new Lecturer("L002", "Dr. Bob Carter", "2019-06-22", "bob@uni.edu", "Idle"));
        dataService.addTimetableEntry(new TimetableEntry("CS101", "Dr. Alice Brown", "Monday", "09:00-11:00", "Lab A"));
        dataService.addTimetableEntry(new TimetableEntry("Math201", "Dr. Bob Carter", "Tuesday", "14:00-16:00", "Room 202"));

        // Populate tables
        refreshTables();
    }

    @FXML
    private void showHomePane() {
        System.out.println("Showing Home Pane");
        homePane.setVisible(true);
        homePane.setManaged(true);
        studentPane.setVisible(false);
        studentPane.setManaged(false);
        lecturerPane.setVisible(false);
        lecturerPane.setManaged(false);
        managerPane.setVisible(false);
        managerPane.setManaged(false);
        timetablePane.setVisible(false);
        timetablePane.setManaged(false);
    }

    @FXML
    private void showStudentPane() {
        System.out.println("Showing Student Pane");
        homePane.setVisible(false);
        homePane.setManaged(false);
        studentPane.setVisible(true);
        studentPane.setManaged(true);
        lecturerPane.setVisible(false);
        lecturerPane.setManaged(false);
        managerPane.setVisible(false);
        managerPane.setManaged(false);
        timetablePane.setVisible(false);
        timetablePane.setManaged(false);
    }

    @FXML
    private void showLecturerPane() {
        System.out.println("Showing Lecturer Pane");
        homePane.setVisible(false);
        homePane.setManaged(false);
        studentPane.setVisible(false);
        studentPane.setManaged(false);
        lecturerPane.setVisible(true);
        lecturerPane.setManaged(true);
        managerPane.setVisible(false);
        managerPane.setManaged(false);
        timetablePane.setVisible(false);
        timetablePane.setManaged(false);
    }

    @FXML
    private void showManagerPane() {
        System.out.println("Showing Manager Login Dialog");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            VBox loginPane = loader.load();
            LoginController loginController = loader.getController();

            Stage dialogStage = new Stage();
            dialogStage.initModality(Modality.APPLICATION_MODAL);
            dialogStage.setTitle("Manager Login");
            dialogStage.setScene(new Scene(loginPane));
            dialogStage.setResizable(false);

            loginController.setOnLoginSuccess(() -> {
                dialogStage.close();
                homePane.setVisible(false);
                homePane.setManaged(false);
                studentPane.setVisible(false);
                studentPane.setManaged(false);
                lecturerPane.setVisible(false);
                lecturerPane.setManaged(false);
                managerPane.setVisible(true);
                managerPane.setManaged(true);
                timetablePane.setVisible(false);
                timetablePane.setManaged(false);
                System.out.println("Showing Manager Pane");
            });

            dialogStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Error", "Failed to load login page.");
        }
    }

    @FXML
    private void showTimetablePane() {
        System.out.println("Showing Timetable Pane");
        homePane.setVisible(false);
        homePane.setManaged(false);
        studentPane.setVisible(false);
        studentPane.setManaged(false);
        lecturerPane.setVisible(false);
        lecturerPane.setManaged(false);
        managerPane.setVisible(false);
        managerPane.setManaged(false);
        timetablePane.setVisible(true);
        timetablePane.setManaged(true);
    }

    @FXML
    private void markStudentPresent() {
        Student selected = studentTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setAttendance("Present");
            dataService.updateStudent(selected);
            refreshTables();
            showAlert("Success", selected.getName() + " marked as Present.");
        } else {
            showAlert("Error", "Please select a student to mark as Present.");
        }
    }

    @FXML
    private void addManagerStudent() {
        if (managerStudentIdField.getText().isEmpty() || managerStudentNameField.getText().isEmpty()) {
            showAlert("Error", "ID and Name are required.");
            return;
        }
        Student student = new Student(
                managerStudentIdField.getText(),
                managerStudentNameField.getText(),
                managerStudentEmailField.getText(),
                managerStudentCourseField.getText(),
                "Absent"
        );
        dataService.addStudent(student);
        refreshTables();
        clearManagerStudentFields();
        showAlert("Success", "Student added successfully.");
    }

    @FXML
    private void updateManagerStudent() {
        Student selected = managerStudentTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            if (managerStudentIdField.getText().isEmpty() || managerStudentNameField.getText().isEmpty()) {
                showAlert("Error", "ID and Name are required.");
                return;
            }
            selected.setName(managerStudentNameField.getText());
            selected.setEmail(managerStudentEmailField.getText());
            selected.setCourse(managerStudentCourseField.getText());
            dataService.updateStudent(selected);
            refreshTables();
            clearManagerStudentFields();
            showAlert("Success", "Student updated successfully.");
        } else {
            showAlert("Error", "Please select a student to update.");
        }
    }

    @FXML
    private void startClass() {
        Lecturer selected = lecturerTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setClassStatus("In Progress");
            dataService.updateLecturer(selected);
            refreshTables();
            showAlert("Success", selected.getName() + "'s class started.");
        } else {
            showAlert("Error", "Please select a lecturer to start a class.");
        }
    }

    @FXML
    private void endClass() {
        Lecturer selected = lecturerTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setClassStatus("Completed");
            dataService.updateLecturer(selected);
            refreshTables();
            showAlert("Success", selected.getName() + "'s class ended.");
        } else {
            showAlert("Error", "Please select a lecturer to end a class.");
        }
    }

    @FXML
    private void cancelClass() {
        Lecturer selected = lecturerTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setClassStatus("Cancelled");
            dataService.updateLecturer(selected);
            refreshTables();
            showAlert("Success", selected.getName() + "'s class cancelled.");
        } else {
            showAlert("Error", "Please select a lecturer to cancel a class.");
        }
    }

    @FXML
    private void addManagerLecturer() {
        if (managerLecturerIdField.getText().isEmpty() || managerLecturerNameField.getText().isEmpty() || !DATE_PATTERN.matcher(managerLecturerDateField.getText()).matches()) {
            showAlert("Error", "ID, Name, and Date (YYYY-MM-DD) are required.");
            return;
        }
        Lecturer lecturer = new Lecturer(
                managerLecturerIdField.getText(),
                managerLecturerNameField.getText(),
                managerLecturerDateField.getText(),
                managerLecturerEmailField.getText(),
                "Idle"
        );
        dataService.addLecturer(lecturer);
        refreshTables();
        clearManagerLecturerFields();
        showAlert("Success", "Lecturer added successfully.");
    }

    @FXML
    private void updateManagerLecturer() {
        Lecturer selected = managerLecturerTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            if (managerLecturerIdField.getText().isEmpty() || managerLecturerNameField.getText().isEmpty() || !DATE_PATTERN.matcher(managerLecturerDateField.getText()).matches()) {
                showAlert("Error", "ID, Name, and Date (YYYY-MM-DD) are required.");
                return;
            }
            selected.setName(managerLecturerNameField.getText());
            selected.setDate(managerLecturerDateField.getText());
            selected.setEmail(managerLecturerEmailField.getText());
            dataService.updateLecturer(selected);
            refreshTables();
            clearManagerLecturerFields();
            showAlert("Success", "Lecturer updated successfully.");
        } else {
            showAlert("Error", "Please select a lecturer to update.");
        }
    }

    @FXML
    private void addTimetableEntry() {
        String time = timetableTimeField.getText();
        if (timetableCourseField.getText().isEmpty() || timetableLecturerField.getText().isEmpty() || !TIME_PATTERN.matcher(time).matches()) {
            showAlert("Error", "Please provide a valid course, lecturer, and time (format: HH:MM-HH:MM).");
            return;
        }
        TimetableEntry entry = new TimetableEntry(
                timetableCourseField.getText(),
                timetableLecturerField.getText(),
                timetableDayChoice.getValue(),
                time,
                timetableRoomField.getText()
        );
        dataService.addTimetableEntry(entry);
        refreshTables();
        clearTimetableFields();
        showAlert("Success", "Timetable entry added successfully.");
    }

    private void refreshTables() {
        System.out.println("Refreshing tables...");
        System.out.println("Students: " + dataService.getStudents().size());
        System.out.println("Lecturers: " + dataService.getLecturers().size());
        System.out.println("Timetable Entries: " + dataService.getTimetable().size());
        studentTable.setItems(FXCollections.observableArrayList(dataService.getStudents()));
        managerStudentTable.setItems(FXCollections.observableArrayList(dataService.getStudents()));
        lecturerTable.setItems(FXCollections.observableArrayList(dataService.getLecturers()));
        managerLecturerTable.setItems(FXCollections.observableArrayList(dataService.getLecturers()));
        timetableTable.setItems(FXCollections.observableArrayList(dataService.getTimetable()));
    }

    private void clearManagerStudentFields() {
        managerStudentIdField.clear();
        managerStudentNameField.clear();
        managerStudentEmailField.clear();
        managerStudentCourseField.clear();
    }

    private void clearManagerLecturerFields() {
        managerLecturerIdField.clear();
        managerLecturerNameField.clear();
        managerLecturerDateField.clear();
        managerLecturerEmailField.clear();
    }

    private void clearTimetableFields() {
        timetableCourseField.clear();
        timetableLecturerField.clear();
        timetableDayChoice.setValue("Monday");
        timetableTimeField.clear();
        timetableRoomField.clear();
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(title.equals("Error") ? Alert.AlertType.ERROR : Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}