package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddRoom extends JFrame implements ActionListener {

    JTextField t2, t4;
    JComboBox<String> t3, t5, t6;
    JButton b1, b2;

    AddRoom() {

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 875, 490);
        panel.setBackground(new Color(3, 45, 48));
        panel.setLayout(null);
        add(panel);

        JLabel l1 = new JLabel("Add Rooms");
        l1.setBounds(194, 10, 200, 30);
        l1.setFont(new Font("Tahoma", Font.BOLD, 22));
        l1.setForeground(Color.WHITE);
        panel.add(l1);

        JLabel l2 = new JLabel("Room Number");
        l2.setBounds(64, 70, 150, 22);
        l2.setForeground(Color.WHITE);
        panel.add(l2);

        t2 = new JTextField();
        t2.setBounds(200, 70, 156, 20);
        panel.add(t2);

        JLabel l3 = new JLabel("Availability");
        l3.setBounds(64, 110, 150, 22);
        l3.setForeground(Color.WHITE);
        panel.add(l3);

        t3 = new JComboBox<>(new String[]{"Available", "Occupied"});
        t3.setBounds(200, 110, 156, 20);
        panel.add(t3);

        JLabel l4 = new JLabel("Price");
        l4.setBounds(64, 150, 150, 22);
        l4.setForeground(Color.WHITE);
        panel.add(l4);

        t4 = new JTextField();
        t4.setBounds(200, 150, 156, 20);
        panel.add(t4);

        JLabel l5 = new JLabel("Cleaning Status");
        l5.setBounds(64, 190, 150, 22);
        l5.setForeground(Color.WHITE);
        panel.add(l5);

        t5 = new JComboBox<>(new String[]{"Cleaned", "Dirty"});
        t5.setBounds(200, 190, 156, 20);
        panel.add(t5);

        JLabel l6 = new JLabel("Bed Type");
        l6.setBounds(64, 230, 150, 22);
        l6.setForeground(Color.WHITE);
        panel.add(l6);

        t6 = new JComboBox<>(new String[]{"Single Bed", "Double Bed"});
        t6.setBounds(200, 230, 156, 20);
        panel.add(t6);

        // ✅ ADD BUTTON
        b1 = new JButton("Add");
        b1.setBounds(64, 320, 120, 30);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        panel.add(b1);

        // ✅ BACK BUTTON
        b2 = new JButton("Back");
        b2.setBounds(200, 320, 120, 30);
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        panel.add(b2);

        // ✅ IMAGE (optional)
        try {
            ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/roomser.png"));
            Image image = imageIcon.getImage().getScaledInstance(300, 300, Image.SCALE_DEFAULT);
            JLabel label = new JLabel(new ImageIcon(image));
            label.setBounds(500, 60, 300, 300);
            panel.add(label);
        } catch (Exception e) {
            System.out.println("Image not found");
        }

        setUndecorated(true); // keep true if you want no title bar
        setLayout(null);
        setSize(885, 500);
        setLocation(20, 100);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == b1) {
            try {
                con c = new con();

                String room = t2.getText();
                String ava = (String) t3.getSelectedItem();
                String status = (String) t5.getSelectedItem();
                String price = t4.getText();
                String type = (String) t6.getSelectedItem();

                // ✅ INSERT QUERY (CORRECT)
                String query = "INSERT INTO room (roomnumber, availability, cleaning_status, price, bed_type) " +
                        "VALUES ('" + room + "','" + ava + "','" + status + "','" + price + "','" + type + "')";

                c.statement.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Room Successfully Added ✅");

                // clear fields (optional)
                t2.setText("");
                t4.setText("");

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        }

        if (e.getSource() == b2) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new AddRoom();
    }
}