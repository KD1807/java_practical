import javax.swing.*;
import java.awt.*;
import java.io.*;

public class Practical12 {

    static JTextField name, roll, m1, m2, m3;
    static JTextArea result;

    public static void main(String[] args) {

        JFrame f = new JFrame("Student Result Processing System");
        f.setSize(650, 650);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setLayout(new BorderLayout(10, 10));

        // HEADER
        JLabel title = new JLabel(
                "STUDENT RESULT PROCESSING SYSTEM",
                JLabel.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);

        JPanel header = new JPanel();
        header.setBackground(new Color(35, 70, 120));
        header.setPreferredSize(new Dimension(650, 65));
        header.add(title);

        f.add(header, BorderLayout.NORTH);

        // FORM PANEL
        JPanel form = new JPanel(new GridLayout(5, 2, 10, 12));

        form.setBorder(BorderFactory.createTitledBorder(
                "Student Details"));

        name = new JTextField();
        roll = new JTextField();
        m1 = new JTextField();
        m2 = new JTextField();
        m3 = new JTextField();

        form.add(new JLabel("Student Name:"));
        form.add(name);

        form.add(new JLabel("Roll Number:"));
        form.add(roll);

        form.add(new JLabel("Subject 1 Marks:"));
        form.add(m1);

        form.add(new JLabel("Subject 2 Marks:"));
        form.add(m2);

        form.add(new JLabel("Subject 3 Marks:"));
        form.add(m3);

        // BUTTONS
        JButton calculate = new JButton("Calculate Result");
        JButton save = new JButton("Save Result");
        JButton clear = new JButton("Clear");

        calculate.setBackground(new Color(35, 100, 180));
        calculate.setForeground(Color.WHITE);

        save.setBackground(new Color(40, 140, 90));
        save.setForeground(Color.WHITE);

        clear.setBackground(new Color(180, 70, 70));
        clear.setForeground(Color.WHITE);

        JPanel buttons = new JPanel();
        buttons.add(calculate);
        buttons.add(save);
        buttons.add(clear);

        // RESULT AREA
        result = new JTextArea();
        result.setFont(new Font("Monospaced", Font.PLAIN, 14));
        result.setEditable(false);

        JScrollPane sp = new JScrollPane(result);

        // CENTER PANEL - SPACE FIX
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        center.setBorder(BorderFactory.createEmptyBorder(
                15, 20, 15, 20));

        form.setMaximumSize(new Dimension(550, 220));
        form.setAlignmentX(Component.CENTER_ALIGNMENT);

        buttons.setMaximumSize(new Dimension(550, 45));
        buttons.setAlignmentX(Component.CENTER_ALIGNMENT);

        sp.setPreferredSize(new Dimension(550, 180));
        sp.setMaximumSize(new Dimension(550, 180));
        sp.setAlignmentX(Component.CENTER_ALIGNMENT);

        center.add(form);
        center.add(Box.createVerticalStrut(12));
        center.add(buttons);
        center.add(Box.createVerticalStrut(12));
        center.add(sp);

        f.add(center, BorderLayout.CENTER);

        // CALCULATE BUTTON
        calculate.addActionListener(e -> calculateResult());

        // SAVE BUTTON
        save.addActionListener(e -> saveResult());

        // CLEAR BUTTON
        clear.addActionListener(e -> {

            name.setText("");
            roll.setText("");
            m1.setText("");
            m2.setText("");
            m3.setText("");
            result.setText("");
        });

        f.setVisible(true);
    }

    // CALCULATE RESULT
    static void calculateResult() {

        try {

            if (name.getText().trim().isEmpty()
                    || roll.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                        null, "Enter Student Name and Roll Number");
                return;
            }

            int a = Integer.parseInt(m1.getText());
            int b = Integer.parseInt(m2.getText());
            int c = Integer.parseInt(m3.getText());

            if (a < 0 || a > 100 || b < 0 || b > 100
                    || c < 0 || c > 100) {

                JOptionPane.showMessageDialog(
                        null, "Marks must be between 0 and 100");
                return;
            }

            int total = a + b + c;
            double percentage = total / 3.0;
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
                grade = "Fail";

            result.setText(
                    "          STUDENT REPORT\n" +
                    "----------------------------------\n" +
                    "Name       : " + name.getText() + "\n" +
                    "Roll No    : " + roll.getText() + "\n" +
                    "----------------------------------\n" +
                    "Subject 1  : " + a + "\n" +
                    "Subject 2  : " + b + "\n" +
                    "Subject 3  : " + c + "\n" +
                    "----------------------------------\n" +
                    "Total      : " + total + "/300\n" +
                    "Percentage : " +
                    String.format("%.2f", percentage) + "%\n" +
                    "Grade      : " + grade + "\n" +
                    "CGPA       : " +
                    String.format("%.2f", cgpa) + "\n" +
                    "Status     : " +
                    (percentage >= 40 ? "PASS" : "FAIL")
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    null, "Please enter valid marks!");
        }
    }

    // SAVE RESULT TO FILE
    static void saveResult() {

        if (result.getText().isEmpty()) {

            JOptionPane.showMessageDialog(
                    null, "First calculate the result!");
            return;
        }
        try {

            FileWriter fw = new FileWriter("result.txt");

            fw.write(result.getText());

            fw.close();

            JOptionPane.showMessageDialog(
                    null, "Result saved successfully!");
} catch (IOException ex) {
            JOptionPane.showMessageDialog(
                    null, "Error while saving file!");
        }
    }
}
