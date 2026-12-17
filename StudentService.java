package service;

import java.util.ArrayList;
import model.Student;
public class StudentService {
  private ArrayList<Student> students = new ArrayList<>();
  public boolean addStudent(Student student) {
      if (searchStudent(student.getStudentId()) != null) {
          return false;
      }
      students.add(student);
      return true;
  }
  public ArrayList<Student> getAllStudents() {
      return students;
  }
  public Student searchStudent(String id) {
      for (Student s : students) {
          if (s.getStudentId().equalsIgnoreCase(id)) {
              return s;
          }
      }
      return null;
  }
  public boolean updateStudent(String id, String name,
                               String email, String department,
                               double cgpa) {
      Student s = searchStudent(id);
      if (s != null) {
          s.setName(name);
          s.setEmail(email);
          s.setDepartment(department);
          s.setCgpa(cgpa);
          return true;
      }
      return false;
  }
  public boolean deleteStudent(String id) {
      Student s = searchStudent(id);
      if (s != null) {
          students.remove(s);
          return true;
      }
      return false;
  }
}
