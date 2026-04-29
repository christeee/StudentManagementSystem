package com.student;

import javax.swing.*;
import java.sql.*;

public class StudentForm extends JFrame {

    JTextField nameField, emailField, courseField;

    public StudentForm() {
        setTitle("Student Management System");
        setSize(400, 300);
        setLayout(null);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(30, 30, 100, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(130, 30, 200, 25);
        add(nameField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(30, 70, 100, 25);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(130, 70, 200, 25);
        add(emailField);

        JLabel courseLabel = new JLabel("Course:");
        courseLabel.setBounds(30, 110, 100, 25);
        add(courseLabel);

        courseField = new JTextField();
        courseField.setBounds(130, 110, 200, 25);
        add(courseField);

        JButton addBtn = new JButton("Add");
        addBtn.setBounds(30, 160, 80, 30);
        add(addBtn);

        JButton viewBtn = new JButton("View");
        viewBtn.setBounds(120, 160, 80, 30);
        add(viewBtn);

        JButton updateBtn = new JButton("Update");
        updateBtn.setBounds(210, 160, 90, 30);
        add(updateBtn);

        JButton deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(310, 160, 90, 30);
        add(deleteBtn);

        // BUTTON ACTIONS

        addBtn.addActionListener(e -> {
            try (Connection conn = DBConnection.getConnection()) {
                String sql = "INSERT INTO students(name,email,course) VALUES(?,?,?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, nameField.getText());
                ps.setString(2, emailField.getText());
                ps.setString(3, courseField.getText());
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Added!");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        viewBtn.addActionListener(e -> {
            try (Connection conn = DBConnection.getConnection()) {
                ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM students");
                StringBuilder data = new StringBuilder();
                while (rs.next()) {
                    data.append(rs.getInt("id")).append(" ")
                        .append(rs.getString("name")).append(" ")
                        .append(rs.getString("email")).append(" ")
                        .append(rs.getString("course")).append("\n");
                }
                JOptionPane.showMessageDialog(this, data.toString());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        updateBtn.addActionListener(e -> {
            String id = JOptionPane.showInputDialog("Enter ID:");
            try (Connection conn = DBConnection.getConnection()) {
                String sql = "UPDATE students SET name=?,email=?,course=? WHERE id=?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, nameField.getText());
                ps.setString(2, emailField.getText());
                ps.setString(3, courseField.getText());
                ps.setInt(4, Integer.parseInt(id));
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Updated!");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        deleteBtn.addActionListener(e -> {
            String id = JOptionPane.showInputDialog("Enter ID:");
            try (Connection conn = DBConnection.getConnection()) {
                PreparedStatement ps = conn.prepareStatement("DELETE FROM students WHERE id=?");
                ps.setInt(1, Integer.parseInt(id));
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Deleted!");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new StudentForm();
    }
}