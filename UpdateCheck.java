package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class UpdateCheck extends JFrame {

    UpdateCheck(){

        // Layout to remove white space
        setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel, BorderLayout.CENTER);

        // Image
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/updated.png"));
        Image image = imageIcon.getImage().getScaledInstance(300,300,Image.SCALE_DEFAULT);
        JLabel label = new JLabel(new ImageIcon(image));
        label.setBounds(500,60,300,300);
        panel.add(label);

        // Title
        JLabel label1 = new JLabel("Check-In Details");
        label1.setBounds(124,11,222,25);
        label1.setFont(new Font("Tahoma",Font.BOLD,20));
        label1.setForeground(Color.WHITE);
        panel.add(label1);

        // ID
        JLabel label2 = new JLabel("ID :");
        label2.setBounds(25,88,100,14);
        label2.setFont(new Font("Tahoma",Font.PLAIN,14));
        label2.setForeground(Color.WHITE);
        panel.add(label2);

        Choice c = new Choice();
        c.setBounds(248,85,140,20);
        panel.add(c);

        try{
            con C = new con();
            ResultSet rs = C.statement.executeQuery("select * from customer");
            while(rs.next()){
                c.add(rs.getString("number"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Fields
        JLabel label3 = new JLabel("Room Number :");
        label3.setBounds(25,129,150,14);
        label3.setForeground(Color.WHITE);
        panel.add(label3);

        JTextField textField3 = new JTextField();
        textField3.setBounds(248,129,140,20);
        panel.add(textField3);

        JLabel label4 = new JLabel("Name :");
        label4.setBounds(25,174,150,14);
        label4.setForeground(Color.WHITE);
        panel.add(label4);

        JTextField textField4 = new JTextField();
        textField4.setBounds(248,174,140,20);
        panel.add(textField4);

        JLabel label5 = new JLabel("Checked-in :");
        label5.setBounds(25,216,150,14);
        label5.setForeground(Color.WHITE);
        panel.add(label5);

        JTextField textField5 = new JTextField();
        textField5.setBounds(248,216,140,20);
        panel.add(textField5);

        JLabel label6 = new JLabel("Amount Paid(Rs) :");
        label6.setBounds(25,261,150,14);
        label6.setForeground(Color.WHITE);
        panel.add(label6);

        JTextField textField6 = new JTextField();
        textField6.setBounds(248,261,140,20);
        panel.add(textField6);

        JLabel label7 = new JLabel("Pending Amount(Rs) :");
        label7.setBounds(25,302,180,14);
        label7.setForeground(Color.WHITE);
        panel.add(label7);

        JTextField textField7 = new JTextField();
        textField7.setBounds(248,302,140,20);
        panel.add(textField7);

        // Buttons
        JButton update = new JButton("Update");
        update.setBounds(56,378,89,23);
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        panel.add(update);



        JButton back = new JButton("Back");
        back.setBounds(168,378,89,23);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        panel.add(back);

        JButton check = new JButton("Check");
        check.setBounds(281,378,89,23);
        check.setBackground(Color.BLACK);
        check.setForeground(Color.WHITE);
        panel.add(check);

        // Back button
        back.addActionListener(e -> setVisible(false));

        // Check button
        check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = c.getSelectedItem();

                try{
                    con conn = new con();

                    ResultSet rs = conn.statement.executeQuery(
                            "select * from customer where number='" + id + "'"
                    );

                    while (rs.next()){
                        textField3.setText(rs.getString("room"));
                        textField4.setText(rs.getString("name"));
                        textField5.setText(rs.getString("checkintime"));
                        textField6.setText(rs.getString("deposit"));
                    }

                    ResultSet rs2 = conn.statement.executeQuery(
                            "select * from room where roomnumber='" + textField3.getText() + "'"
                    );

                    while (rs2.next()){
                        int price = Integer.parseInt(rs2.getString("price"));
                        int paid = Integer.parseInt(textField6.getText());
                        textField7.setText(String.valueOf(price - paid));
                    }

                } catch (Exception ex){
                    ex.printStackTrace();
                }
            }
        });

        // Update button (FIXED)
        update.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    con conn = new con();

                    String id = c.getSelectedItem();
                    String room = textField3.getText();
                    String name = textField4.getText();
                    String checkIn = textField5.getText();
                    String amount = textField6.getText();

                    String query = "UPDATE customer SET room='" + room +
                            "', name='" + name +
                            "', checkintime='" + checkIn +
                            "', deposit='" + amount +
                            "' WHERE number='" + id + "'";

                    conn.statement.executeUpdate(query);

                    JOptionPane.showMessageDialog(null, "Updated Successfully");

                } catch (Exception ex){
                    ex.printStackTrace();
                }
            }
        });

        // Frame settings
        setSize(950,500);
        setLocationRelativeTo(null); // center
        setVisible(true);
    }

    public static void main(String[] args) {
        new UpdateCheck();
    }
}