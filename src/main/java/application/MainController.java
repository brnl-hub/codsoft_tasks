package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {

    //====================================
    // TextFields
    //====================================

    @FXML
    private TextField rollField;

    @FXML
    private TextField nameField;

    @FXML
    private TextField gradeField;

    @FXML
    private TextField emailField;

    @FXML
    private TextField phoneField;

    @FXML
    private TextField searchField;

    //====================================
    // ComboBoxes
    //====================================

    @FXML
    private ComboBox<String> departmentBox;

    @FXML
    private ComboBox<String> semesterBox;

    @FXML
    private ComboBox<String> sortBox;

    @FXML
    private ComboBox<String> filterDepartmentBox;

    @FXML
    private ComboBox<String> filterSemesterBox;

    //====================================
    // Table
    //====================================

    @FXML
    private TableView<Student> studentTable;

    @FXML
    private TableColumn<Student,String> rollColumn;

    @FXML
    private TableColumn<Student,String> nameColumn;

    @FXML
    private TableColumn<Student,String> departmentColumn;

    @FXML
    private TableColumn<Student,String> semesterColumn;

    @FXML
    private TableColumn<Student,String> gradeColumn;

    @FXML
    private TableColumn<Student,String> emailColumn;

    @FXML
    private TableColumn<Student,String> phoneColumn;

    //====================================
    // Status
    //====================================

    @FXML
    private Label statusLabel;

    //====================================
    // Objects
    //====================================

    private final StudentManagementSystem sms =
            new StudentManagementSystem();

    private final ObservableList<Student> studentList =
            FXCollections.observableArrayList();

    //====================================
    // Initialize
    //====================================

    @FXML
    public void initialize() {

        //-----------------------------
        // Department
        //-----------------------------

        departmentBox.getItems().addAll(

                "Computer Science",
                "Information Technology",
                "Electronics",
                "Mechanical",
                "Civil",
                "Electrical"

        );

        //-----------------------------
        // Semester
        //-----------------------------

        semesterBox.getItems().addAll(

                "1","2","3","4",
                "5","6","7","8"

        );

        //-----------------------------
        // Sort
        //-----------------------------

        sortBox.getItems().addAll(

                "Roll Number",
                "Name",
                "Department",
                "Semester"

        );

        sortBox.setValue("Roll Number");

        //-----------------------------
        // Filter Department
        //-----------------------------

        filterDepartmentBox.getItems().addAll(

                "All",
                "Computer Science",
                "Information Technology",
                "Electronics",
                "Mechanical",
                "Civil",
                "Electrical"

        );

        filterDepartmentBox.setValue("All");

        //-----------------------------
        // Filter Semester
        //-----------------------------

        filterSemesterBox.getItems().addAll(

                "All",
                "1","2","3","4",
                "5","6","7","8"

        );

        filterSemesterBox.setValue("All");

        //-----------------------------
        // Table Columns
        //-----------------------------

        rollColumn.setCellValueFactory(
                new PropertyValueFactory<>("rollNo"));

        nameColumn.setCellValueFactory(
                new PropertyValueFactory<>("name"));

        departmentColumn.setCellValueFactory(
                new PropertyValueFactory<>("department"));

        semesterColumn.setCellValueFactory(
                new PropertyValueFactory<>("semester"));

        gradeColumn.setCellValueFactory(
                new PropertyValueFactory<>("grade"));

        emailColumn.setCellValueFactory(
                new PropertyValueFactory<>("email"));

        phoneColumn.setCellValueFactory(
                new PropertyValueFactory<>("phone"));

        //-----------------------------
        // Load Students
        //-----------------------------

        sms.loadStudents(FileHandler.loadStudents());

        studentList.setAll(sms.getStudents());

        studentTable.setItems(studentList);

        //-----------------------------
        // Row Selection
        //-----------------------------

        studentTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, oldStudent, newStudent) -> {

                    if(newStudent != null){

                        rollField.setText(newStudent.getRollNo());
                        nameField.setText(newStudent.getName());
                        departmentBox.setValue(newStudent.getDepartment());
                        semesterBox.setValue(newStudent.getSemester());
                        gradeField.setText(newStudent.getGrade());
                        emailField.setText(newStudent.getEmail());
                        phoneField.setText(newStudent.getPhone());

                    }

                });

        statusLabel.setText(
                "Students Loaded : "
                        + sms.getTotalStudents());

    }    //====================================
    // Add Student
    //====================================

    @FXML
    private void addStudent() {

        if (!validateInput()) {
            return;
        }

        Student student = new Student(
                rollField.getText().trim(),
                nameField.getText().trim(),
                departmentBox.getValue(),
                semesterBox.getValue(),
                gradeField.getText().trim(),
                emailField.getText().trim(),
                phoneField.getText().trim()
        );

        if (!sms.addStudent(student)) {

            showAlert(
                    "Duplicate Roll Number",
                    "A student with this Roll Number already exists."
            );

            return;
        }

        refreshTable();

        FileHandler.saveStudents(sms.getStudents());

        studentTable.getSelectionModel().select(student);
        studentTable.scrollTo(student);

        statusLabel.setText("Student Added Successfully");

        clearFields();
    }    //====================================
    // Update Student
    //====================================

    @FXML
    private void updateStudent() {

        Student selectedStudent =
                studentTable.getSelectionModel().getSelectedItem();

        if (selectedStudent == null) {

            showAlert(
                    "Update Error",
                    "Please select a student from the table."
            );

            return;
        }

        if (!validateInput()) {
            return;
        }

        // Roll Number is not updated because it is the unique ID

        selectedStudent.setName(
                nameField.getText().trim());

        selectedStudent.setDepartment(
                departmentBox.getValue());

        selectedStudent.setSemester(
                semesterBox.getValue());

        selectedStudent.setGrade(
                gradeField.getText().trim());

        selectedStudent.setEmail(
                emailField.getText().trim());

        selectedStudent.setPhone(
                phoneField.getText().trim());

        refreshTable();

        FileHandler.saveStudents(sms.getStudents());

        statusLabel.setText(
                "Student Updated Successfully");

        clearFields();
    }    //====================================
    // Delete Student
    //====================================

    @FXML
    private void deleteStudent() {

        Student selectedStudent =
                studentTable.getSelectionModel().getSelectedItem();

        if (selectedStudent == null) {

            showAlert(
                    "Delete Error",
                    "Please select a student to delete."
            );

            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);

        confirmation.setTitle("Delete Student");
        confirmation.setHeaderText(null);
        confirmation.setContentText(
                "Are you sure you want to delete this student?"
        );

        if (confirmation.showAndWait().orElse(ButtonType.CANCEL)
                == ButtonType.OK) {

            boolean deleted =
                    sms.deleteStudent(selectedStudent.getRollNo());

            if (deleted) {

                refreshTable();

                FileHandler.saveStudents(sms.getStudents());

                statusLabel.setText(
                        "Student Deleted Successfully"
                );

                clearFields();

            } else {

                showAlert(
                        "Delete Error",
                        "Student not found."
                );
            }
        }
    }    //====================================
    // Search Student
    //====================================

    @FXML
    private void searchStudent() {

        String keyword = searchField.getText().trim();

        if (keyword.isEmpty()) {

            showAlert(
                    "Search",
                    "Please enter Roll Number or Name."
            );

            return;
        }

        keyword = keyword.toLowerCase();

        studentTable.getSelectionModel().clearSelection();

        for (Student student : sms.getStudents()) {

            if (student.getRollNo().toLowerCase().contains(keyword)
                    || student.getName().toLowerCase().contains(keyword)) {

                studentTable.getSelectionModel().select(student);
                studentTable.scrollTo(student);

                statusLabel.setText(
                        "Student Found : " + student.getName()
                );

                return;
            }
        }

        showAlert(
                "Search",
                "No matching student found."
        );

        statusLabel.setText("Search Failed");
    }    //====================================
    // Sort Students
    //====================================

    @FXML
    private void sortStudents() {

        String option = sortBox.getValue();

        if (option == null) {

            showAlert(
                    "Sort",
                    "Please select a sorting option."
            );

            return;
        }

        switch (option) {

            case "Roll Number":

                sms.getStudents().sort(
                        (s1, s2) ->
                                s1.getRollNo()
                                        .compareToIgnoreCase(s2.getRollNo())
                );

                break;

            case "Name":

                sms.getStudents().sort(
                        (s1, s2) ->
                                s1.getName()
                                        .compareToIgnoreCase(s2.getName())
                );

                break;

            case "Department":

                sms.getStudents().sort(
                        (s1, s2) ->
                                s1.getDepartment()
                                        .compareToIgnoreCase(s2.getDepartment())
                );

                break;

            case "Semester":

                sms.getStudents().sort(
                        (s1, s2) ->
                                Integer.compare(
                                        Integer.parseInt(s1.getSemester()),
                                        Integer.parseInt(s2.getSemester()))
                );

                break;

            default:
                return;
        }

        refreshTable();

        statusLabel.setText(
                "Sorted by " + option
        );
    }    //====================================
    // Filter Students
    //====================================

    @FXML
    private void filterStudents() {

        String department = filterDepartmentBox.getValue();
        String semester = filterSemesterBox.getValue();

        ObservableList<Student> filteredList =
                FXCollections.observableArrayList();

        for (Student student : sms.getStudents()) {

            boolean departmentMatch =
                    department.equals("All")
                            || student.getDepartment().equalsIgnoreCase(department);

            boolean semesterMatch =
                    semester.equals("All")
                            || student.getSemester().equals(semester);

            if (departmentMatch && semesterMatch) {

                filteredList.add(student);

            }

        }

        studentTable.setItems(filteredList);

        statusLabel.setText(
                "Showing " + filteredList.size() + " Student(s)"
        );

    }    //====================================
    // Display All Students
    //====================================

    @FXML
    private void displayStudents() {

        studentTable.setItems(studentList);

        refreshTable();

        filterDepartmentBox.setValue("All");
        filterSemesterBox.setValue("All");
        sortBox.setValue("Roll Number");

        statusLabel.setText(
                "Total Students : " + sms.getTotalStudents()
        );
    }

    //====================================
    // Save Data
    //====================================

    @FXML
    private void saveData() {

        FileHandler.saveStudents(sms.getStudents());

        statusLabel.setText("Data Saved Successfully");

        showAlert(
                "Success",
                "Student data saved successfully."
        );
    }

    //====================================
    // Clear Fields
    //====================================

    @FXML
    private void clearFields() {

        rollField.clear();
        nameField.clear();
        gradeField.clear();
        emailField.clear();
        phoneField.clear();
        searchField.clear();

        departmentBox.setValue(null);
        semesterBox.setValue(null);

        // Reset filters
        filterDepartmentBox.setValue("All");
        filterSemesterBox.setValue("All");

        // Reset sorting
        sortBox.setValue("Roll Number");

        // Allow entering a new roll number
        rollField.setEditable(true);

        studentTable.getSelectionModel().clearSelection();

        statusLabel.setText("Ready");
    }

    //====================================
    // Refresh Table
    //====================================

    private void refreshTable() {

        studentList.setAll(sms.getStudents());

        studentTable.setItems(studentList);

        studentTable.refresh();
    }

    //====================================
    // Validate Input
    //====================================

    private boolean validateInput() {

        if (rollField.getText().trim().isEmpty()
                || nameField.getText().trim().isEmpty()
                || departmentBox.getValue() == null
                || semesterBox.getValue() == null
                || gradeField.getText().trim().isEmpty()
                || emailField.getText().trim().isEmpty()
                || phoneField.getText().trim().isEmpty()) {

            showAlert(
                    "Input Error",
                    "Please fill all fields."
            );

            return false;
        }

        // Roll Number validation (12 digits)

        if (!rollField.getText().matches("\\d{12}")) {

            showAlert(
                    "Invalid Roll Number",
                    "Roll Number must contain exactly 12 digits."
            );

            return false;
        }

        // Email validation

        if (!emailField.getText().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            showAlert(
                    "Invalid Email",
                    "Please enter a valid email address."
            );

            return false;
        }

        // Phone validation

        if (!phoneField.getText().matches("\\d{10}")) {

            showAlert(
                    "Invalid Phone Number",
                    "Phone number must contain exactly 10 digits."
            );

            return false;
        }

        return true;
    }

    //====================================
    // Show Alert
    //====================================

    private void showAlert(String title, String message) {

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

}