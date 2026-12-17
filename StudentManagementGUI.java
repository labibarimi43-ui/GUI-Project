package ui;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import model.Student;
import service.StudentService;


public class StudentManagementGUI extends JFrame {
	 private JTextField txtId;
	  private JTextField txtName;
	  private JTextField txtEmail;
	  private JTextField txtDepartment;
	  private JTextField txtCgpa;
	  private JButton btnAdd;
	  private JButton btnUpdate;
	  private JButton btnDelete;
	  private JButton btnSearch;
	  private JButton btnClear;
	  private JTable studentTable;
	  private DefaultTableModel tableModel;
	  private StudentService studentService;
	  public StudentManagementGUI() {
	      studentService = new StudentService();
	      setTitle("Student Management System");
	      setSize(1100, 650);
	      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	      setLocationRelativeTo(null);
	      JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
	      JLabel heading = new JLabel(
	          "STUDENT MANAGEMENT SYSTEM",
	          SwingConstants.CENTER
	      );
	      heading.setFont(new Font("Arial", Font.BOLD, 25));
	      mainPanel.add(heading, BorderLayout.NORTH);
	      JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 15));
	      formPanel.setBorder(
	          BorderFactory.createTitledBorder("Student Information")
	      );
	      formPanel.add(new JLabel("Student ID:"));
	      txtId = new JTextField();
	      formPanel.add(txtId);
	      formPanel.add(new JLabel("Student Name:"));
	      txtName = new JTextField();
	      formPanel.add(txtName);
	      formPanel.add(new JLabel("Email:"));
	      txtEmail = new JTextField();
	      formPanel.add(txtEmail);
	      formPanel.add(new JLabel("Department:"));
	      txtDepartment = new JTextField();
	      formPanel.add(txtDepartment);
	      formPanel.add(new JLabel("CGPA:"));
	      txtCgpa = new JTextField();
	      formPanel.add(txtCgpa);
	      String[] columns = {
	          "Student ID",
	          "Name",
	          "Email",
	          "Department",
	          "CGPA"
	      };
	      tableModel = new DefaultTableModel(columns, 0) {
	          @Override
	          public boolean isCellEditable(int row, int column) {
	              return false;
	          }
	      };
	      studentTable = new JTable(tableModel);
	      JScrollPane scrollPane = new JScrollPane(studentTable);
	      scrollPane.setBorder(
	          BorderFactory.createTitledBorder("Student Records")
	      );
	      JPanel centerPanel = new JPanel(
	          new GridLayout(1, 2, 15, 15)
	      );
	      centerPanel.add(formPanel);
	      centerPanel.add(scrollPane);
	      mainPanel.add(centerPanel, BorderLayout.CENTER);
	      JPanel buttonPanel = new JPanel(
	          new GridLayout(1, 5, 10, 10)
	      );
	      btnAdd = new JButton("Add Student");
	      btnUpdate = new JButton("Update");
	      btnDelete = new JButton("Delete");
	      btnSearch = new JButton("Search");
	      btnClear = new JButton("Clear");
	      buttonPanel.add(btnAdd);
	      buttonPanel.add(btnUpdate);
	      buttonPanel.add(btnDelete);
	      buttonPanel.add(btnSearch);
	      buttonPanel.add(btnClear);
	      mainPanel.add(buttonPanel, BorderLayout.SOUTH);
	      add(mainPanel);
	      btnAdd.addActionListener(e -> addStudent());
	      btnSearch.addActionListener(e -> searchStudent());
	      btnUpdate.addActionListener(e -> updateStudent());
	      btnDelete.addActionListener(e -> deleteStudent());
	      btnClear.addActionListener(e -> clearFields());
	      studentTable.getSelectionModel().addListSelectionListener(e -> {
	          if (!e.getValueIsAdjusting()) {
	              loadSelectedStudent();
	          }
	      });
	      setVisible(true);
	  }
	  private void addStudent() {
	      if (!validateFields()) {
	          return;
	      }
	      String id = txtId.getText().trim();
	      String name = txtName.getText().trim();
	      String email = txtEmail.getText().trim();
	      String department = txtDepartment.getText().trim();
	      double cgpa = Double.parseDouble(txtCgpa.getText().trim());
	      Student student = new Student(
	          id, name, email, department, cgpa
	      );
	      boolean added = studentService.addStudent(student);
	      if (added) {
	          refreshTable();
	          JOptionPane.showMessageDialog(
	              this,
	              "Student added successfully!"
	          );
	          clearFields();
	      } else {
	          JOptionPane.showMessageDialog(
	              this,
	              "Student ID already exists!"
	          );
	      }
	  }
	  private void searchStudent() {
	      String id = txtId.getText().trim();
	      if (id.isEmpty()) {
	          JOptionPane.showMessageDialog(
	              this,
	              "Please enter Student ID."
	          );
	          return;
	      }
	      Student student = studentService.searchStudent(id);
	      if (student != null) {
	          txtName.setText(student.getName());
	          txtEmail.setText(student.getEmail());
	          txtDepartment.setText(student.getDepartment());
	          txtCgpa.setText(
	              String.valueOf(student.getCgpa())
	          );
	          JOptionPane.showMessageDialog(
	              this,
	              "Student found successfully!"
	          );
	      } else {
	          JOptionPane.showMessageDialog(
	              this,
	              "Student not found!"
	          );
	      }
	  }
	  private void updateStudent() {
	      if (!validateFields()) {
	          return;
	      }
	      String id = txtId.getText().trim();
	      String name = txtName.getText().trim();
	      String email = txtEmail.getText().trim();
	      String department = txtDepartment.getText().trim();
	      double cgpa = Double.parseDouble(txtCgpa.getText().trim());
	      boolean updated = studentService.updateStudent(
	          id, name, email, department, cgpa
	      );
	      if (updated) {
	          refreshTable();
	          JOptionPane.showMessageDialog(
	              this,
	              "Student updated successfully!"
	          );
	          clearFields();
	      } else {
	          JOptionPane.showMessageDialog(
	              this,
	              "Student not found!"
	          );
	      }
	  }   private void deleteStudent() {
	      String id = txtId.getText().trim();
	      if (id.isEmpty()) {
	          JOptionPane.showMessageDialog(
	              this,
	              "Please enter Student ID."
	          );
	          return;
	      }
	      Student student = studentService.searchStudent(id);
	      if (student == null) {
	          JOptionPane.showMessageDialog(
	              this,
	              "Student not found!"
	          );
	          return;
	      }
	      int choice = JOptionPane.showConfirmDialog(
	          this,
	          "Are you sure you want to delete this student?",
	          "Delete Confirmation",
	          JOptionPane.YES_NO_OPTION
	      );
	      if (choice == JOptionPane.YES_OPTION) {
	          studentService.deleteStudent(id);
	          refreshTable();
	          JOptionPane.showMessageDialog(
	              this,
	              "Student deleted successfully!"
	          );
	          clearFields();
	      }
	  }
	  private void clearFields() {
	      txtId.setText("");
	      txtName.setText("");
	      txtEmail.setText("");
	      txtDepartment.setText("");
	      txtCgpa.setText("");
	      studentTable.clearSelection();
	  }
	  private boolean validateFields() {
	      String id = txtId.getText().trim();
	      String name = txtName.getText().trim();
	      String email = txtEmail.getText().trim();
	      String department = txtDepartment.getText().trim();
	      String cgpaText = txtCgpa.getText().trim();
	      if (id.isEmpty() || name.isEmpty() ||
	          email.isEmpty() || department.isEmpty() ||
	          cgpaText.isEmpty()) {
	          JOptionPane.showMessageDialog(
	              this,
	              "Please fill in all fields."
	          );
	          return false;
	      }
	      try {
	          double cgpa = Double.parseDouble(cgpaText);
	          if (cgpa < 0.0 || cgpa > 4.0) {
	              JOptionPane.showMessageDialog(
	                  this,
	                  "CGPA must be between 0.0 and 4.0."
	              );
	              return false;
	          }
	      } catch (NumberFormatException ex) {
	          JOptionPane.showMessageDialog(
	              this,
	              "Please enter a valid CGPA."
	          );
	          return false;
	      }
	      return true;
	  }
	  private void refreshTable() {
	      tableModel.setRowCount(0);
	      for (Student s : studentService.getAllStudents()) {
	          Object[] row = {
	              s.getStudentId(),
	              s.getName(),
	              s.getEmail(),
	              s.getDepartment(),
	              s.getCgpa()
	          };
	          tableModel.addRow(row);
	      }
	  }
	  private void loadSelectedStudent() {
	      int selectedRow = studentTable.getSelectedRow();
	      if (selectedRow >= 0) {
	          txtId.setText(
	              tableModel.getValueAt(selectedRow, 0).toString()
	          );
	          txtName.setText(
	              tableModel.getValueAt(selectedRow, 1).toString()
	          );
	          txtEmail.setText(
	              tableModel.getValueAt(selectedRow, 2).toString()
	          );
	          txtDepartment.setText(
	              tableModel.getValueAt(selectedRow, 3).toString()
	          );
	          txtCgpa.setText(
	              tableModel.getValueAt(selectedRow, 4).toString()
	          );
	      }
	  }

	

}
