
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;

public class StudentResultProcessing extends JFrame {

    // White UI colour theme
    private static final Color BACKGROUND = new Color(245, 247, 250);
    private static final Color PANEL = Color.WHITE;
    private static final Color INPUT = Color.WHITE;
    private static final Color TEXT = new Color(35, 45, 60);
    private static final Color ACCENT = new Color(55, 125, 210);

    ArrayList<Student> students = new ArrayList<>();

    JTextField nameField, rollField;
    JTextField[] marksFields = new JTextField[5];
    JTextArea resultArea;

    Student currentStudent;
    boolean isSaved = false;

    String[] subjects = {
            "Java",
            "Data Structures",
            "Mathematics",
            "Computer Networks",
            "Digital Marketing"
    };

    // Student class
    class Student {
        String name, roll, grade;
        int total, rank;
        double percentage, cgpa;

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

        applyDialogTheme();
        setTitle("Student Result Processing System");
        setSize(700, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(BACKGROUND);

        // Heading
        JLabel heading = new JLabel(
                "STUDENT RESULT PROCESSING SYSTEM",
                JLabel.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setForeground(TEXT);
        add(heading, BorderLayout.NORTH);

        // Input fields
        JPanel inputPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        inputPanel.setBackground(PANEL);

        inputPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
        );

        inputPanel.add(createLabel("Student Name:"));
        nameField = createTextField();
        inputPanel.add(nameField);

        inputPanel.add(createLabel("Roll Number:"));
        rollField = createTextField();
        inputPanel.add(rollField);

        for (int i = 0; i < 5; i++) {
            inputPanel.add(createLabel(subjects[i] + " Marks:"));
            marksFields[i] = createTextField();
            inputPanel.add(marksFields[i]);
        }

        // Buttons
        JButton calculateButton = createButton("Calculate Result");
        JButton saveButton = createButton("Save Report");
        JButton viewButton = createButton("View Saved Reports");
        JButton clearButton = createButton("Clear");

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(PANEL);

        buttonPanel.add(calculateButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(clearButton);

        // Output area
        resultArea = new JTextArea(12, 50);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        resultArea.setEditable(false);
        resultArea.setBackground(INPUT);
        resultArea.setForeground(TEXT);
        resultArea.setCaretColor(TEXT);
        resultArea.setSelectionColor(ACCENT);
        resultArea.setSelectedTextColor(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.getViewport().setBackground(INPUT);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 226, 235)));

        JPanel outputPanel = new JPanel(new BorderLayout(5, 5));
        outputPanel.setBackground(PANEL);
        outputPanel.setBorder(
                BorderFactory.createEmptyBorder(5, 15, 10, 15)
        );

        outputPanel.add(scrollPane, BorderLayout.CENTER);
        outputPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Main center panel
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(BACKGROUND);
        centerPanel.add(inputPanel, BorderLayout.NORTH);
        centerPanel.add(outputPanel, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // Button actions
        calculateButton.addActionListener(e -> calculateResult());
        saveButton.addActionListener(e -> saveReport());
        viewButton.addActionListener(e -> viewReports());
        clearButton.addActionListener(e -> clearFields());

        setVisible(true);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(TEXT);
        return label;
    }

    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setBackground(INPUT);
        field.setForeground(TEXT);
        field.setCaretColor(TEXT);
        field.setSelectionColor(ACCENT);
        field.setSelectedTextColor(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 218, 230)),
                BorderFactory.createEmptyBorder(5, 7, 5, 7)
        ));
        return field;
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(ACCENT);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(9, 14, 9, 14));
        return button;
    }

    private void applyDialogTheme() {
        UIManager.put("OptionPane.background", PANEL);
        UIManager.put("Panel.background", PANEL);
        UIManager.put("OptionPane.messageForeground", TEXT);
        UIManager.put("Button.background", ACCENT);
        UIManager.put("Button.foreground", Color.WHITE);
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

            // Check duplicate roll number
            for (Student s : students) {
                if (s.roll.equalsIgnoreCase(roll)) {
                    JOptionPane.showMessageDialog(this,
                            "Roll number already exists!");
                    return;
                }
            }

            int total = 0;

            // Read and validate marks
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

            // Calculate percentage and CGPA
            double percentage = total / 5.0;
            double cgpa = percentage / 10.0;

            // Calculate grade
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

            // Create student object
            Student student = new Student(
                    name, roll, total, percentage, cgpa, grade
            );

            students.add(student);
            currentStudent = student;
            isSaved = false;

            // Sort students by total marks
            ArrayList<Student> sortedStudents =
                    new ArrayList<>(students);

            sortedStudents.sort(
                    Comparator.comparingInt(
                            (Student s) -> s.total
                    ).reversed()
            );

            // Calculate rank with equal marks receiving equal rank
            int rank = 0;
            int previousMarks = -1;

            for (int i = 0; i < sortedStudents.size(); i++) {

                Student s = sortedStudents.get(i);

                if (i == 0 || s.total != previousMarks) {
                    rank = i + 1;
                }

                s.rank = rank;
                previousMarks = s.total;
            }

            // Display report card
            displayReport(student);

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter valid numeric marks in all fields.");
        }
    }

    // Display report card
    void displayReport(Student s) {

        resultArea.setText(
                "========== STUDENT REPORT CARD ==========\n\n" +
                        "Student Name : " + s.name + "\n" +
                        "Roll Number  : " + s.roll + "\n\n" +
                        "Total Marks  : " + s.total + " / 500\n" +
                        "Percentage   : " +
                        String.format("%.2f", s.percentage) + "%\n" +
                        "Grade        : " + s.grade + "\n" +
                        "CGPA         : " +
                        String.format("%.2f", s.cgpa) + "\n" +
                        "Class Rank   : " + s.rank + "\n\n" +
                        "=========================================="
        );
    }

    // Save report into file
    void saveReport() {

        if (currentStudent == null) {
            JOptionPane.showMessageDialog(this,
                    "Please calculate the result first.");
            return;
        }

        if (isSaved) {
            JOptionPane.showMessageDialog(this,
                    "This report is already saved.");
            return;
        }

        try {
            FileWriter writer =
                    new FileWriter("ReportCards.txt", true);

            writer.write(resultArea.getText());
            writer.write("\n\n");

            writer.close();

            isSaved = true;

            JOptionPane.showMessageDialog(this,
                    "Report card saved successfully!");

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(this,
                    "Error while saving the report.");
        }
    }

    // View saved reports
    void viewReports() {

        try {
            BufferedReader reader =
                    new BufferedReader(
                            new FileReader("ReportCards.txt")
                    );

            String line;
            StringBuilder data = new StringBuilder();

            while ((line = reader.readLine()) != null) {
                data.append(line).append("\n");
            }

            reader.close();

            if (data.length() == 0) {
                resultArea.setText("No saved reports found.");
            } else {
                resultArea.setText(data.toString());
            }

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(this,
                    "No saved report file found yet.");
        }
    }

    // Clear fields
    void clearFields() {

        nameField.setText("");
        rollField.setText("");

        for (int i = 0; i < 5; i++) {
            marksFields[i].setText("");
        }

        resultArea.setText("");
        currentStudent = null;
        isSaved = false;
    }

    // Main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                () -> new StudentResultProcessing()
        );
    }
}
