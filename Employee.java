package Hotel.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Employee extends JFrame {

    JButton back;
    JTable table;

    Employee() {

        // -------- FRAME BACKGROUND (WHITE OUTER BORDER EFFECT) --------
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        // -------- MAIN PANEL --------
        JPanel panel = new JPanel();
        panel.setBounds(10, 10, 980, 580);
        panel.setBackground(new Color(0, 51, 51)); // DARK TEAL
        panel.setLayout(null);
        panel.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3)); // WHITE BORDER
        add(panel);

        // -------- TABLE --------
        table = new JTable();

        // Table Styling
        table.setBackground(new Color(0, 51, 51));
        table.setForeground(Color.WHITE);
        table.setGridColor(Color.GRAY);
        table.setRowHeight(25);
        table.setFont(new Font("Tahoma", Font.PLAIN, 14));

        // Selection color
        table.setSelectionBackground(new Color(0, 102, 102));
        table.setSelectionForeground(Color.WHITE);

        // -------- SCROLL PANE --------
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 50, 940, 380);
        scrollPane.getViewport().setBackground(new Color(0, 51, 51));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());        panel.add(scrollPane);

        // -------- TABLE HEADER --------
        JTableHeader header = table.getTableHeader();
        header.setBackground(new Color(0, 70, 70));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Tahoma", Font.BOLD, 16));

        // -------- DATABASE --------
        try {
            con c = new con();
            String query = "SELECT * FROM Employee";
            ResultSet rs = c.statement.executeQuery(query);
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }

        // -------- BACK BUTTON --------
        back = new JButton("BACK");
        back.setBounds(430, 470, 120, 35); // CENTERED
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFocusPainted(false);
        panel.add(back);

        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        // -------- FRAME SETTINGS --------
        setUndecorated(true);
        setSize(1000, 600);
        setLocationRelativeTo(null); // CENTER SCREEN
        setVisible(true);
    }

    public static void main(String[] args) {
        new Employee();
    }
}