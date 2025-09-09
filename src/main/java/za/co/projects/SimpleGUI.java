package za.co.wethimkcode;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.font.TextAttribute;
import java.util.*;

public class SimpleGUI {

    public static void main(String[] args) {

        // Create frame
        JFrame frame = new JFrame("To Do List");
        frame.setSize(300, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); // Absolute layout

        // Text field
        JTextField textField = new JTextField();
        textField.setBounds(20, 20, 150, 25);

        // Save button
        JButton button = new JButton("Save!");
        button.setBounds(180, 20, 80, 25);

        // Panel to hold tasks (scrollable)
        JPanel taskPanel = new JPanel();
        taskPanel.setLayout(new BoxLayout(taskPanel, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(taskPanel);
        scrollPane.setBounds(20, 60, 240, 280); // Adjust height for scroll

        // Add components to frame
        frame.add(textField);
        frame.add(button);
        frame.add(scrollPane);

        // Button action to add new task
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String taskText = textField.getText();
                if (!taskText.isEmpty()) {
                    JCheckBox taskCheckBox = new JCheckBox(taskText);
                    taskCheckBox.setFont(new Font("Arial", Font.PLAIN, 14));
                    taskPanel.add(taskCheckBox);
                    textField.setText("");

                    // Add listener for strikethrough
                    taskCheckBox.addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent e) {
                            if (taskCheckBox.isSelected()) {
                                // Apply strikethrough
                                Font font = taskCheckBox.getFont();
                                Map<TextAttribute, Object> attributes = new HashMap<>(font.getAttributes());
                                attributes.put(TextAttribute.STRIKETHROUGH, TextAttribute.STRIKETHROUGH_ON);
                                taskCheckBox.setFont(font.deriveFont(attributes));
                            } else {
                                // Remove strikethrough
                                taskCheckBox.setFont(new Font("Arial", Font.PLAIN, 14));
                            }
                        }
                    });

                    taskPanel.revalidate();
                    taskPanel.repaint();
                }
            }
        });

        // Show frame
        frame.setVisible(true);
    }
}
