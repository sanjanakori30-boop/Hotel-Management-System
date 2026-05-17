package Hotel.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class PickUp extends JFrame {

    Choice c;
    JTable table;

    PickUp() {

        JPanel panel = new JPanel();
        panel.setBackground(new Color(3, 45, 48));
        panel.setBounds(5, 5, 790, 590);
        panel.setLayout(null);
        add(panel);

        JLabel pus = new JLabel("Pick Up Service");
        pus.setBounds(280, 20, 250, 30);
        pus.setForeground(Color.WHITE);
        pus.setFont(new Font("Tahoma", Font.BOLD, 22));
        panel.add(pus);

        JLabel TOC = new JLabel("Type Of Car");
        TOC.setBounds(50, 90, 120, 20);
        TOC.setForeground(Color.WHITE);
        TOC.setFont(new Font("Tahoma", Font.PLAIN, 14));
        panel.add(TOC);

        c = new Choice();
        c.setBounds(180, 90, 180, 25);
        panel.add(c);

        // Load dropdown data
        try {
            con C = new con();
            ResultSet rs = C.statement.executeQuery("select distinct carname from driver1");
            while (rs.next()) {
                c.add(rs.getString("carname"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Table
        table = new JTable();
        table.setBounds(10, 240, 760, 200); // 🔥 reduced height
        table.setBackground(new Color(3, 45, 48));
        table.setForeground(Color.WHITE);
        panel.add(table);

        // Load all data
        try {
            con C = new con();
            ResultSet rs = C.statement.executeQuery("select * from driver1");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Labels
        JLabel name = new JLabel("Name");
        name.setBounds(30, 210, 60, 20);
        name.setForeground(Color.WHITE);
        panel.add(name);

        JLabel age = new JLabel("Age");
        age.setBounds(130, 210, 60, 20);
        age.setForeground(Color.WHITE);
        panel.add(age);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(210, 210, 80, 20);
        gender.setForeground(Color.WHITE);
        panel.add(gender);

        JLabel company = new JLabel("Company");
        company.setBounds(320, 210, 100, 20);
        company.setForeground(Color.WHITE);
        panel.add(company);

        JLabel carname = new JLabel("Car Name");
        carname.setBounds(450, 210, 100, 20);
        carname.setForeground(Color.WHITE);
        panel.add(carname);

        JLabel available = new JLabel("Available");
        available.setBounds(570, 210, 100, 20);
        available.setForeground(Color.WHITE);
        panel.add(available);

        JLabel location = new JLabel("Location");
        location.setBounds(680, 210, 100, 20);
        location.setForeground(Color.WHITE);
        panel.add(location);

        // Display Button
        JButton display = new JButton("Display");
        display.setBounds(220, 480, 120, 30); // 🔥 properly placed
        display.setBackground(Color.BLACK);
        display.setForeground(Color.WHITE);
        panel.add(display);
        display.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    con C = new con();
                    String q = "select * from driver1 where carname='" + c.getSelectedItem() + "'";
                    ResultSet rs = C.statement.executeQuery(q);
                    table.setModel(DbUtils.resultSetToTableModel(rs));
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        // Back Button
        JButton back = new JButton("Back");
        back.setBounds(400, 480, 120, 30); // 🔥 aligned with display
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        panel.add(back);

        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        setLayout(null);
        setSize(800,600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new PickUp();
    }
}