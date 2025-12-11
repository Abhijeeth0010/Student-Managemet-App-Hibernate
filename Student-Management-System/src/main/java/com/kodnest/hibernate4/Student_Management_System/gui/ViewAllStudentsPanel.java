package com.kodnest.hibernate4.Student_Management_System.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.kodnest.hibernate4.Student_Management_System.*;

public class ViewAllStudentsPanel extends JPanel {

    private JTable table;
    private DefaultTableModel model;

    public ViewAllStudentsPanel() {

        setLayout(new BorderLayout());
        setBackground(new Color(36, 37, 42));

        JLabel title = new JLabel("View All Students", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        // TABLE
        String[] columns = {"ID", "Name", "Age", "Roll No", "Password"};
        model = new DefaultTableModel(columns, 0);

        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setForeground(Color.WHITE);
        table.setBackground(new Color(60, 63, 65));
        table.setGridColor(Color.GRAY);

        JScrollPane scrollPane = new JScrollPane(table);

        // BUTTON
        JButton loadBtn = new JButton("Load Students");
        loadBtn.setBackground(new Color(70, 130, 180));
        loadBtn.setForeground(Color.WHITE);
        loadBtn.setFont(new Font("Arial", Font.BOLD, 16));

        loadBtn.addActionListener(e -> loadStudents());

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(36, 37, 42));
        bottomPanel.add(loadBtn);

        add(title, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void loadStudents() {
        model.setRowCount(0); // Clear old data

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        List<Student> students = session.createQuery("from Student", Student.class).list();

        for (Student s : students) {
            model.addRow(new Object[]{
                    s.getStudent_Id(),
                    s.getStudent_Name(),
                    s.getStudent_Age(),
                    s.getRoll_No(),
                    s.getPassword()
            });
        }

        tx.commit();
        session.close();
    }
}
