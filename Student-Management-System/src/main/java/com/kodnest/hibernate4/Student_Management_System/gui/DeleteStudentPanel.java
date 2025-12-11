package com.kodnest.hibernate4.Student_Management_System.gui;

import javax.swing.*;
import java.awt.*;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.kodnest.hibernate4.Student_Management_System.Student;
import com.kodnest.hibernate4.Student_Management_System.HibernateUtil;

public class DeleteStudentPanel extends JPanel {

    private JTextField idField;
    private JButton deleteBtn;

    public DeleteStudentPanel() {

        setLayout(null);
        setBackground(new Color(36, 37, 42));

        JLabel title = new JLabel("Delete Student", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setBounds(0, 30, 800, 40);
        add(title);

        JLabel idLabel = new JLabel("Enter Student ID:");
        idLabel.setFont(new Font("Arial", Font.BOLD, 16));
        idLabel.setForeground(Color.WHITE);
        idLabel.setBounds(200, 150, 160, 30);
        add(idLabel);

        idField = new JTextField();
        idField.setBounds(360, 150, 180, 32);
        idField.setFont(new Font("Arial", Font.PLAIN, 15));
        add(idField);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(320, 240, 160, 40);
        styleButton(deleteBtn);
        add(deleteBtn);

        deleteBtn.addActionListener(e -> deleteStudent());
    }

    private void styleButton(JButton btn) {
        btn.setBackground(new Color(178, 34, 34));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setFocusPainted(false);
    }

    private void deleteStudent() {

        String idStr = idField.getText();

        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Student ID!");
            return;
        }

        int id = Integer.parseInt(idStr);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete Student ID " + id + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Student s = session.get(Student.class, id);

        if (s == null) {
            JOptionPane.showMessageDialog(this, "Student not found!");
            session.close();
            return;
        }

        session.remove(s);
        tx.commit();
        session.close();

        JOptionPane.showMessageDialog(this, "Student Deleted Successfully!");
        idField.setText("");
    }
}
