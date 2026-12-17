package model;

public class Student extends Person {
	   private String studentId;
	   private String department;
	   private double cgpa;
	   public Student(String studentId, String name,
	                  String email, String department,
	                  double cgpa) {
	       super(name, email);
	       this.studentId = studentId;
	       this.department = department;
	       this.cgpa = cgpa;
	   }
	   public String getStudentId() {
	       return studentId;
	   }
	   public String getDepartment() {
	       return department;
	   }
	   public double getCgpa() {
	       return cgpa;
	   }
	   public void setDepartment(String department) {
	       this.department = department;
	   }
	   public void setCgpa(double cgpa) {
	       this.cgpa = cgpa;
	   }
	   @Override
	   public void displayDetails() {
	       System.out.println("Student ID: " + studentId);
	       System.out.println("Name: " + getName());
	       System.out.println("Email: " + getEmail());
	       System.out.println("Department: " + department);
	       System.out.println("CGPA: " + cgpa);
	   }
	}
