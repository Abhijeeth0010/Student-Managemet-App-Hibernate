package com.kodnest.hibernate4.Student_Management_System.gui;

import javax.swing.*;
import java.awt.*;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.kodnest.hibernate4.Student_Management_System.*;


public class UpdateStudentPanel extends JPanel {

    private JTextField idField, nameField, ageField, rollNoField, passwordField;
    private JButton fetchBtn, updateBtn;

    public UpdateStudentPanel() {

        setLayout(null);
        setBackground(new Color(36, 37, 42));

        JLabel title = new JLabel("Update Student", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setBounds(0, 20, 800, 40);
        add(title);

        // Labels + Fields
        JLabel idLabel = createLabel("Student ID:", 80);
        add(idLabel);

        idField = createField(80);
        add(idField);

        fetchBtn = new JButton("Fetch");
        fetchBtn.setBounds(500, 80, 120, 32);
        styleButton(fetchBtn);
        add(fetchBtn);

        JLabel nameLabel = createLabel("Name:", 150);
        add(nameLabel);

        nameField = createField(150);
        add(nameField);

        JLabel ageLabel = createLabel("Age:", 220);
        add(ageLabel);

        ageField = createField(220);
        add(ageField);

        JLabel rollLabel = createLabel("Roll No:", 290);
        add(rollLabel);

        rollNoField = createField(290);
        add(rollNoField);

        JLabel passLabel = createLabel("Password:", 360);
        add(passLabel);

        passwordField = createField(360);
        add(passwordField);

        // UPDATE BUTTON
        updateBtn = new JButton("Update Student");
        updateBtn.setBounds(280, 440, 200, 40);
        styleButton(updateBtn);
        add(updateBtn);

        // ACTIONS
        fetchBtn.addActionListener(e -> fetchStudent());
        updateBtn.addActionListener(e -> updateStudent());
    }

    private JLabel createLabel(String text, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Arial", Font.BOLD, 16));
        lbl.setForeground(Color.WHITE);
        lbl.setBounds(150, y, 150, 30);
        return lbl;
    }

    private JTextField createField(int y) {
        JTextField tf = new JTextField();
        tf.setBounds(300, y, 180, 32);
        tf.setFont(new Font("Arial", Font.PLAIN, 15));
        return tf;
    }

    private void styleButton(JButton btn) {
        btn.setBackground(new Color(70, 130, 180));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setFocusPainted(false);
    }

    // FETCH STUDENT
    private void fetchStudent() {
        String idStr = idField.getText();

        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Student ID first!");
            return;
        }

        int id = Integer.parseInt(idStr);

        Session session = HibernateUtil.getSessionFactory().openSession();
        Student s = session.get(Student.class, id);
        session.close();

        if (s == null) {
            JOptionPane.showMessageDialog(this, "Student not found!");
            return;
        }

        nameField.setText(s.getStudent_Name());
        ageField.setText(String.valueOf(s.getStudent_Age()));
        rollNoField.setText(s.getRoll_No());
        passwordField.setText(s.getPassword());
    }

    // UPDATE STUDENT
    private void updateStudent() {

        if (nameField.getText().isEmpty() || ageField.getText().isEmpty()
                || rollNoField.getText().isEmpty() || passwordField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fill all fields!");
            return;
        }

        int id = Integer.parseInt(idField.getText());
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Student s = session.get(Student.class, id);

        if (s == null) {
            JOptionPane.showMessageDialog(this, "Student not found!");
            session.close();
            return;
        }

        // Update values
        s.setStudent_Name(nameField.getText());
        s.setStudent_Age(Integer.parseInt(ageField.getText()));
        s.setRoll_No(rollNoField.getText());
        s.setPassword(passwordField.getText());

        session.persist(s);
        tx.commit();
        session.close();

        JOptionPane.showMessageDialog(this, "Student Updated Successfully!");
    }
}
