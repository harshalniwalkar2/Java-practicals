
import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

public class StudentResultProcessing extends JFrame {

    // Store student records
    ArrayList<Student> students = new ArrayList<>();

    JTextField nameField, rollField;
    JTextField[] marksFields = new JTextField[5];
    JTextArea resultArea;

    String[] subjects = {
            "Java", "Data Structures", "Mathematics",
            "Computer Networks", "Digital Marketing"
    };

    // Student class
    class Student {
        String name, roll;
        int total;
        double percentage, cgpa;
        String grade;
        int rank;

        Student(String name, String roll, int total,
                double percentage, double cgpa, String grade) {
            this.name = name;
            this.roll = roll;
            this.total = total;
            this.percentage = percentage;
            this.cgpa = cgpa;
            this.grade = grade;
        }
    }

    // Constructor
    StudentResultProcessing() {

        setTitle("Student Result Processing System");
        setSize(650, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
                "STUDENT RESULT PROCESSING SYSTEM",
                JLabel.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        add(heading, BorderLayout.NORTH);

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(8, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        inputPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Roll Number:"));
        rollField = new JTextField();
        inputPanel.add(rollField);

        for (int i = 0; i < 5; i++) {
            inputPanel.add(new JLabel(subjects[i] + " Marks:"));
            marksFields[i] = new JTextField();
            inputPanel.add(marksFields[i]);
        }

        JButton calculateButton = new JButton("Calculate Result");
        JButton saveButton = new JButton("Save Report");
        JButton clearButton = new JButton("Clear");

        inputPanel.add(calculateButton);
        inputPanel.add(saveButton);

        add(inputPanel, BorderLayout.CENTER);

        // Output area
        resultArea = new JTextArea(10, 40);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        resultArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(resultArea);
        add(scrollPane, BorderLayout.SOUTH);

        // Button actions
        calculateButton.addActionListener(e -> calculateResult());
        saveButton.addActionListener(e -> saveReport());
        clearButton.addActionListener(e -> clearFields());

        // Add clear button
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(clearButton);
        add(bottomPanel, BorderLayout.PAGE_END);

        setVisible(true);
    }

    // Calculate result
    void calculateResult() {

        try {
            String name = nameField.getText().trim();
            String roll = rollField.getText().trim();

            if (name.isEmpty() || roll.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter student name and roll number.");
                return;
            }

            for (Student s : students) {
                if (s.roll.equalsIgnoreCase(roll)) {
                    JOptionPane.showMessageDialog(this,
                            "Roll number already exists!");
                    return;
                }
            }

            int total = 0;

            for (int i = 0; i < 5; i++) {
                int marks = Integer.parseInt(
                        marksFields[i].getText().trim()
                );

                if (marks < 0 || marks > 100) {
                    JOptionPane.showMessageDialog(this,
                            "Marks must be between 0 and 100.");
                    return;
                }

                total += marks;
            }

            double percentage = total / 5.0;
            double cgpa = percentage / 9.5;

            String grade;

            if (percentage >= 90)
                grade = "A+";
            else if (percentage >= 80)
                grade = "A";
            else if (percentage >= 70)
                grade = "B";
            else if (percentage >= 60)
                grade = "C";
            else if (percentage >= 40)
                grade = "D";
            else
                grade = "F";

            Student student = new Student(
                    name, roll, total, percentage, cgpa, grade
            );

            students.add(student);

            // Calculate rank
            ArrayList<Student> sortedStudents =
                    new ArrayList<>(students);

            sortedStudents.sort(
                    Comparator.comparingInt((Student s) -> s.total)
                            .reversed()
            );

            for (int i = 0; i < sortedStudents.size(); i++) {
                sortedStudents.get(i).rank = i + 1;
            }

            // Display report card
            resultArea.setText(
                    "========== STUDENT REPORT CARD ==========\n\n" +
                            "Student Name : " + name + "\n" +
                            "Roll Number  : " + roll + "\n\n" +
                            "Total Marks  : " + total + " / 500\n" +
                            "Percentage   : " + String.format("%.2f", percentage) + "%\n" +
                            "Grade        : " + grade + "\n" +
                            "CGPA         : " + String.format("%.2f", cgpa) + "\n" +
                            "Class Rank   : " + student.rank + "\n\n" +
                            "=========================================="
            );

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid numeric marks in all subjects.");
        }
    }

    // Save report card into file
    void saveReport() {

        if (resultArea.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please calculate the result first.");
            return;
        }

        try {
            FileWriter writer =
                    new FileWriter("ReportCards.txt", true);

            writer.write(resultArea.getText());
            writer.write("\n\n");

            writer.close();

            JOptionPane.showMessageDialog(this,
                    "Report card saved successfully!");

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error while saving the file.");
        }
    }

    // Clear input fields
    void clearFields() {

        nameField.setText("");
        rollField.setText("");

        for (int i = 0; i < 5; i++) {
            marksFields[i].setText("");
        }

        resultArea.setText("");
    }

    // Main method
    public static void main(String[] args) {
        new StudentResultProcessing();
    }
}
