package com.kodnest.hibernate4.Student_Management_System.gui;

import javax.swing.*;
import java.awt.*;


public class MainFrame extends JFrame {

    private JPanel mainPanel;

    public MainFrame() {

        setTitle("Student Management System - Hibernate");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ------- TOP MENU BAR -------
        JPanel menuPanel = new JPanel();
        menuPanel.setBackground(new Color(30, 31, 36));
        menuPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 25, 15));

        JButton btnAdd = createMenuButton("Add Student");
        JButton btnViewId = createMenuButton("View By ID");
        JButton btnViewAll = createMenuButton("View All");
        JButton btnUpdate = createMenuButton("Update Student");
        JButton btnDelete = createMenuButton("Delete Student");

        menuPanel.add(btnAdd);
        menuPanel.add(btnViewId);
        menuPanel.add(btnViewAll);
        menuPanel.add(btnUpdate);
        menuPanel.add(btnDelete);

        add(menuPanel, BorderLayout.NORTH);

        // ------- MAIN CONTENT PANEL -------
        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);

        // Default screen
        switchPanel(new WelcomePanel());

        // ------- BUTTON ACTIONS -------
        btnAdd.addActionListener(e -> switchPanel(new AddStudentPanel()));
        btnViewId.addActionListener(e -> switchPanel(new ViewStudentByIdPanel()));
        btnViewAll.addActionListener(e -> switchPanel(new ViewAllStudentsPanel()));
        btnUpdate.addActionListener(e -> switchPanel(new UpdateStudentPanel()));
        btnDelete.addActionListener(e -> switchPanel(new DeleteStudentPanel()));
    }

    // Panel Switcher
    private void switchPanel(JPanel newPanel) {
        mainPanel.removeAll();
        mainPanel.add(newPanel, BorderLayout.CENTER);
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    // Styled Buttons
    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(150, 35));
        btn.setBackground(new Color(46, 134, 193));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setFocusPainted(false);
        return btn;
    }

    // ------- OPTIONAL WELCOME SCREEN -------
    private static class WelcomePanel extends JPanel {
        public WelcomePanel() {
            setBackground(new Color(36, 37, 42));
            setLayout(null);

            JLabel title = new JLabel("Student Management System (Hibernate)", SwingConstants.CENTER);
            title.setForeground(Color.WHITE);
            title.setFont(new Font("Arial", Font.BOLD, 26));
            title.setBounds(0, 200, 900, 50);
            add(title);
        }
    }

    // ------- LAUNCH GUI -------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
