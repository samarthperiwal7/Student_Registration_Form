import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StudentRegistrationForm extends JFrame implements ActionListener {
    JTextField nameField, emailField, courseField;
    JButton submitBtn, clearBtn;

    final String URL = "jdbc:mysql://localhost:3306/studentdb";
    final String USER = "root";
    final String PASS = "yourpassword";

    public StudentRegistrationForm() {
        setTitle("Student Registration Form");
        setSize(400, 300);
        setLayout(new GridLayout(5, 2, 10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Email:"));
        emailField = new JTextField();
        add(emailField);

        add(new JLabel("Course:"));
        courseField = new JTextField();
        add(courseField);

        submitBtn = new JButton("Submit");
        clearBtn = new JButton("Clear");
        add(submitBtn);
        add(clearBtn);

        submitBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitBtn) {
            String name = nameField.getText();
            String email = emailField.getText();
            String course = courseField.getText();

            if (name.isEmpty() || email.isEmpty() || course.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }

            try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO students(name, email, course) VALUES(?, ?, ?)");
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, course);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Student Registered Successfully!");
                clearFields();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database Error!");
            }
        } else if (e.getSource() == clearBtn) {
            clearFields();
        }
    }

    void clearFields() {
        nameField.setText("");
        emailField.setText("");
        courseField.setText("");
    }

    public static void main(String[] args) {
        new StudentRegistrationForm();
    }
}
