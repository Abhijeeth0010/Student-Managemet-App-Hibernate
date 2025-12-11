package com.kodnest.hibernate4.Student_Management_System.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import org.hibernate.Session;

import com.kodnest.hibernate4.Student_Management_System.*;

public class ViewStudentByIdPanel extends JPanel {

    private JTextField txtId;
    private JTextArea resultArea;

    public ViewStudentByIdPanel() {

        setLayout(null);
        setBackground(new Color(30, 30, 30)); // Dark theme

        JLabel title = new JLabel("Search Student by ID");
        title.setBounds(250, 20, 400, 40);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        add(title);

        JLabel lblId = createLabel("Enter Student ID:", 180, 120);
        add(lblId);

        txtId = createTextField(350, 120);
        add(txtId);

        JButton btnSearch = new JButton("Search");
        btnSearch.setBounds(320, 180, 150, 40);
        btnSearch.setBackground(new Color(70, 130, 180));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnSearch.setFocusPainted(false);
        add(btnSearch);

        // Result area
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setBackground(new Color(50, 50, 50));
        resultArea.setForeground(Color.WHITE);
        resultArea.setFont(new Font("Consolas", Font.PLAIN, 16));

        JScrollPane scroll = new JScrollPane(resultArea);
        scroll.setBounds(120, 260, 540, 200);
        scroll.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        add(scroll);

        btnSearch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                fetchStudent();
            }
        });
    }

    private JLabel createLabel(String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setBounds(x, y, 180, 30);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        return lbl;
    }

    private JTextField createTextField(int x, int y) {
        JTextField txt = new JTextField();
        txt.setBounds(x, y, 200, 30);
        txt.setBackground(new Color(50, 50, 50));
        txt.setForeground(Color.WHITE);
        txt.setCaretColor(Color.WHITE);
        txt.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        return txt;
    }

    private void fetchStudent() {
        try {
            int id = Integer.parseInt(txtId.getText());

            Session session = HibernateUtil.getSessionFactory().openSession();
            Student st = session.get(Student.class, id);
            session.close();

            if (st == null) {
                resultArea.setText("❌ No student found with ID: " + id);
                return;
            }

            StringBuilder sb = new StringBuilder();
            sb.append("✔ Student Found\n");
            sb.append("-----------------------------\n");
            sb.append("ID           : " + st.getStudent_Id() + "\n");
            sb.append("Name         : " + st.getStudent_Name() + "\n");
            sb.append("Age          : " + st.getStudent_Age() + "\n");
            sb.append("Roll Number  : " + st.getRoll_No() + "\n");
            sb.append("Password     : " + st.getPassword() + "\n");

            resultArea.setText(sb.toString());

        } catch (Exception ex) {
            resultArea.setText("Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
