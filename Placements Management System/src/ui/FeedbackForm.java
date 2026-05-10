package ui;

import javax.swing.*;
import java.awt.*;
import dao.FeedbackDAO;

public class FeedbackForm extends JPanel {

    private int selectedRating = 0;
    private JPanel[] starBoxes;

    public FeedbackForm() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(50, 0, 60, 0));

        JLabel fbTitle = new JLabel("Your Feedback");
        fbTitle.setFont(new Font("Segoe UI", Font.BOLD, 36));
        fbTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        fbTitle.setForeground(new Color(30, 30, 30));

        JLabel fbSubtitle = new JLabel("We value your feedback to improve our services");
        fbSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        fbSubtitle.setForeground(Color.GRAY);
        fbSubtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Stars in Boxes (Photo jaisa)
        JPanel starsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        starsPanel.setBackground(Color.WHITE);
        
        starBoxes = new JPanel[5];
        for (int i = 0; i < 5; i++) {
            final int rating = i + 1;
            
            starBoxes[i] = new JPanel();
            starBoxes[i].setPreferredSize(new Dimension(50, 50));
            starBoxes[i].setBackground(Color.WHITE);
            starBoxes[i].setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
            starBoxes[i].setLayout(new BorderLayout());
            starBoxes[i].setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            
            JLabel star = new JLabel("★", SwingConstants.CENTER);
            star.setFont(new Font("Arial", Font.BOLD, 28));
            star.setForeground(Color.LIGHT_GRAY);
            
            starBoxes[i].add(star);
            
            starBoxes[i].addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseClicked(java.awt.event.MouseEvent evt) {
                    selectedRating = rating;
                    updateStars();
                }
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    hoverStars(rating);
                }
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    updateStars();
                }
            });
            
            starsPanel.add(starBoxes[i]);
        }

        JTextField fbInput = new JTextField("Write your feedback here...");
        fbInput.setMaximumSize(new Dimension(500, 45));
        fbInput.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        fbInput.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        fbInput.setForeground(Color.GRAY);

        fbInput.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (fbInput.getText().equals("Write your feedback here...")) {
                    fbInput.setText("");
                    fbInput.setForeground(Color.BLACK);
                }
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (fbInput.getText().isEmpty()) {
                    fbInput.setForeground(Color.GRAY);
                    fbInput.setText("Write your feedback here...");
                }
            }
        });

        JPanel namePanel = new JPanel();
        namePanel.setBackground(Color.WHITE);
        
        JLabel userIcon = new JLabel("👤");
        userIcon.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        namePanel.add(userIcon);
        
        JComboBox<String> nameBox = new JComboBox<>(new String[]{"Anonymous", "Student", "Company", "Alumni"});
        nameBox.setPreferredSize(new Dimension(150, 35));
        nameBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        namePanel.add(nameBox);

        JButton submitBtn = new JButton("Submit Feedback");
        submitBtn.setBackground(new Color(0, 123, 255));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        submitBtn.setFocusPainted(false);
        submitBtn.setBorder(BorderFactory.createEmptyBorder(12, 40, 12, 40));
        submitBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        submitBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        submitBtn.addActionListener(e -> {
            if (selectedRating == 0) {
                JOptionPane.showMessageDialog(this, "Please select a rating!", "Rating Required", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String message = fbInput.getText();
            if (message.isEmpty() || message.equals("Write your feedback here...")) {
                JOptionPane.showMessageDialog(this, "Please write your feedback!", "Feedback Required", JOptionPane.WARNING_MESSAGE);
                return;
            }

            FeedbackDAO dao = new FeedbackDAO();
            dao.saveFeedback(nameBox.getSelectedItem().toString(), selectedRating, message);
            
            JOptionPane.showMessageDialog(this, "Thank you for your valuable feedback!", "Feedback Submitted", JOptionPane.INFORMATION_MESSAGE);
            
            selectedRating = 0;
            updateStars();
            fbInput.setText("Write your feedback here...");
            fbInput.setForeground(Color.GRAY);
            nameBox.setSelectedIndex(0);
        });

        add(fbTitle);
        add(Box.createVerticalStrut(10));
        add(fbSubtitle);
        add(Box.createVerticalStrut(20));
        add(starsPanel);
        add(Box.createVerticalStrut(20));
        add(fbInput);
        add(Box.createVerticalStrut(15));
        add(namePanel);
        add(Box.createVerticalStrut(20));
        add(submitBtn);
    }

    private void updateStars() {
        for (int i = 0; i < 5; i++) {
            JLabel star = (JLabel) starBoxes[i].getComponent(0);
            if (i < selectedRating) {
                star.setForeground(new Color(255, 193, 7));
                starBoxes[i].setBackground(new Color(255, 248, 225));
            } else {
                star.setForeground(Color.LIGHT_GRAY);
                starBoxes[i].setBackground(Color.WHITE);
            }
        }
    }

    private void hoverStars(int rating) {
        for (int i = 0; i < 5; i++) {
            JLabel star = (JLabel) starBoxes[i].getComponent(0);
            if (i < rating) {
                star.setForeground(new Color(255, 193, 7));
                starBoxes[i].setBackground(new Color(255, 248, 225));
            } else {
                star.setForeground(Color.LIGHT_GRAY);
                starBoxes[i].setBackground(Color.WHITE);
            }
        }
    }
}