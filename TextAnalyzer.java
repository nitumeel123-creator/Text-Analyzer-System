import javax.swing.*;
import java.awt.*;

public class TextAnalyzer {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Text Analyzer System");
        frame.setSize(600, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(230, 240, 255));

        // Project Title
        JLabel title = new JLabel("TEXT ANALYZER SYSTEM");
        title.setBounds(120, 20, 400, 40);
        title.setFont(new Font("Arial", Font.BOLD, 25));
        frame.add(title);

        // Enter Text Label
        JLabel label = new JLabel("Enter Your Text:");
        label.setBounds(40, 80, 200, 30);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        frame.add(label);

        // Text Area
        JTextArea input = new JTextArea();
        input.setLineWrap(true);
        input.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(input);
        scroll.setBounds(40, 115, 500, 120);
        frame.add(scroll);

        // Analyze Button
        JButton analyze = new JButton("Analyze Text");
        analyze.setBounds(140, 250, 140, 40);
        frame.add(analyze);

        // Clear Button
        JButton clear = new JButton("Clear");
        clear.setBounds(310, 250, 120, 40);
        frame.add(clear);

        // Result Heading
        JLabel resultTitle = new JLabel("ANALYSIS RESULTS");
        resultTitle.setBounds(40, 310, 300, 30);
        resultTitle.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(resultTitle);

        // Result Area
        JTextArea result = new JTextArea();
        result.setEditable(false);
        result.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane resultScroll = new JScrollPane(result);
        resultScroll.setBounds(40, 345, 500, 130);
        frame.add(resultScroll);

        // Analyze Button Action
        analyze.addActionListener(e -> {

            String text = input.getText();

            if (text.trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter some text!");
                return;
            }

            int characters = text.length();
            int words = text.trim().split("\\s+").length;
            int vowels = 0;
            int consonants = 0;
            int spaces = 0;

            // Count vowels, consonants and spaces
            for (int i = 0; i < text.length(); i++) {

                char ch = Character.toLowerCase(text.charAt(i));

                if (ch == 'a' || ch == 'e' || ch == 'i'
                        || ch == 'o' || ch == 'u') {
                    vowels++;
                }
                else if (ch >= 'a' && ch <= 'z') {
                    consonants++;
                }
                else if (ch == ' ') {
                    spaces++;
                }
            }

            // Display Results
            result.setText(
                    "Total Characters: " + characters +
                    "\nTotal Words: " + words +
                    "\nTotal Vowels: " + vowels +
                    "\nTotal Consonants: " + consonants +
                    "\nTotal Spaces: " + spaces
            );
        });

        // Clear Button Action
        clear.addActionListener(e -> {
            input.setText("");
            result.setText("");
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}