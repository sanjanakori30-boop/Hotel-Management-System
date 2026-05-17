package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import java.util.Date;

public class CheckOut extends JFrame {

    CheckOut(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,790,390);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        JLabel title = new JLabel("Check-Out");
        title.setBounds(300,20,200,30);
        title.setFont(new Font("Tahoma",Font.BOLD,22));
        title.setForeground(Color.WHITE);
        panel.add(title);

        // Customer ID
        JLabel userId = new JLabel("Customer Id");
        userId.setBounds(30,80,120,30);
        userId.setForeground(Color.WHITE);
        panel.add(userId);

        Choice customer = new Choice();
        customer.setBounds(200,80,150,25);
        panel.add(customer);

        // Room Number
        JLabel roomNum = new JLabel("Room Number");
        roomNum.setBounds(30,130,150,30);
        roomNum.setForeground(Color.WHITE);
        panel.add(roomNum);

        JTextField txtRoomNumber = new JTextField();
        txtRoomNumber.setBounds(200,130,150,30);
        txtRoomNumber.setEditable(false); // read-only
        panel.add(txtRoomNumber);

        // Check-In Time
        JLabel checkIn = new JLabel("Check-In Time");
        checkIn.setBounds(30,180,150,30);
        checkIn.setForeground(Color.WHITE);
        panel.add(checkIn);

        JTextField txtCheckInTime = new JTextField();
        txtCheckInTime.setBounds(200,180,200,30);
        txtCheckInTime.setEditable(false);
        panel.add(txtCheckInTime);

        // Check-Out Time
        JLabel checkOutLabel = new JLabel("Check-Out Time");
        checkOutLabel.setBounds(30,230,150,30);
        checkOutLabel.setForeground(Color.WHITE);
        panel.add(checkOutLabel);

        JTextField txtCheckOutTime = new JTextField();
        txtCheckOutTime.setBounds(200,230,200,30);
        txtCheckOutTime.setEditable(false);
        panel.add(txtCheckOutTime);

        // Load customers
        try {
            con c = new con();
            ResultSet rs = c.statement.executeQuery("select * from customer");
            while(rs.next()){
                customer.add(rs.getString("number"));
            }
        } catch (Exception e){
            e.printStackTrace();
        }

        // Buttons
        JButton btnCheck = new JButton("Check");
        btnCheck.setBounds(300,300,120,30);
        btnCheck.setBackground(Color.BLACK);
        btnCheck.setForeground(Color.WHITE);
        panel.add(btnCheck);

        JButton btnCheckOut = new JButton("Check-Out");
        btnCheckOut.setBounds(30,300,120,30);
        btnCheckOut.setBackground(Color.BLACK);
        btnCheckOut.setForeground(Color.WHITE);
        panel.add(btnCheckOut);

        JButton back = new JButton("Back");
        back.setBounds(170,300,120,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        panel.add(back);

        // ================= CHECK BUTTON =================
        btnCheck.addActionListener(e -> {
            try {
                con c = new con();
                ResultSet rs = c.statement.executeQuery(
                        "select * from customer where number='"+customer.getSelectedItem()+"'"
                );

                if (rs.next()){
                    txtRoomNumber.setText(rs.getString("room"));
                    txtCheckInTime.setText(rs.getString("checkintime"));
                }

                txtCheckOutTime.setText(new Date().toString());

            } catch (Exception ex){
                ex.printStackTrace();
            }
        });

        // ================= CHECKOUT BUTTON =================
        btnCheckOut.addActionListener(e -> {
            try {
                con c = new con();

                String room = txtRoomNumber.getText();

                // Delete customer
                c.statement.executeUpdate(
                        "delete from customer where number='"+customer.getSelectedItem()+"'"
                );

                // Update room availability
                c.statement.executeUpdate(
                        "update room set availability='Available' where roomnumber='"+room+"'"
                );

                JOptionPane.showMessageDialog(null, "Check-Out Successful");

                setVisible(false);
                new CheckOut();

            } catch (Exception ex){
                ex.printStackTrace();
            }
        });

        // Back button
        back.addActionListener(e -> setVisible(false));

        // Frame settings
        setUndecorated(true);
        setLayout(null);
        setSize(800,400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new CheckOut();
    }
}