package com.kodnest.hibernate4.Student_Management_System.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.kodnest.hibernate4.Student_Management_System.Student;
import com.kodnest.hibernate4.Student_Management_System.HibernateUtil;

public class AddStudentPanel extends JPanel {

    private JTextField txtId, txtName, txtAge, txtRoll, txtPassword;

    public AddStudentPanel() {

        setLayout(null);
        setBackground(new Color(30, 30, 30)); // Dark theme

        JLabel title = new JLabel("Add Student");
        title.setBounds(300, 20, 300, 40);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        add(title);

        JLabel lblId = createLabel("Student ID:", 180, 100);
        JLabel lblName = createLabel("Name:", 180, 150);
        JLabel lblAge = createLabel("Age:", 180, 200);
        JLabel lblRoll = createLabel("Roll No:", 180, 250);
        JLabel lblPassword = createLabel("Password:", 180, 300);

        add(lblId);
        add(lblName);
        add(lblAge);
        add(lblRoll);
        add(lblPassword);

        txtId = createTextField(320, 100);
        txtName = createTextField(320, 150);
        txtAge = createTextField(320, 200);
        txtRoll = createTextField(320, 250);
        txtPassword = createTextField(320, 300);

        add(txtId);
        add(txtName);
        add(txtAge);
        add(txtRoll);
        add(txtPassword);

        JButton btnSave = new JButton("Save Student");
        btnSave.setBounds(300, 370, 180, 40);
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnSave.setBackground(new Color(70, 130, 180));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFocusPainted(false);

        add(btnSave);

        btnSave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveStudent();
            }
        });
    }

    private JLabel createLabel(String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setBounds(x, y, 120, 30);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        return lbl;
    }

    private JTextField createTextField(int x, int y) {
        JTextField txt = new JTextField();
        txt.setBounds(x, y, 220, 30);
        txt.setBackground(new Color(50, 50, 50));
        txt.setForeground(Color.WHITE);
        txt.setCaretColor(Color.WHITE);
        txt.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        return txt;
    }

    private void saveStudent() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String name = txtName.getText();
            int age = Integer.parseInt(txtAge.getText());
            String roll = txtRoll.getText();
            String password = txtPassword.getText();

            Student st = new Student(id, name, age, roll, password);

            Session session = HibernateUtil.getSessionFactory().openSession();
            Transaction tx = session.beginTransaction();

            session.persist(st);

            tx.commit();
            session.close();

            JOptionPane.showMessageDialog(this, "Student Added Successfully!");

            clearFields();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtAge.setText("");
        txtRoll.setText("");
        txtPassword.setText("");
    }
}
