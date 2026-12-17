package main01;
import javax.swing.SwingUtilities;
import ui.StudentManagementGUI;
public class Main {
   public static void main(String[] args) {
       SwingUtilities.invokeLater(() -> {
           new StudentManagementGUI();
       });
   }
}
