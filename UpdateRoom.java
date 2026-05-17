package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class UpdateRoom extends JFrame {

    UpdateRoom(){

        setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel, BorderLayout.CENTER);

        // Image
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/update.png"));
        Image image = imageIcon.getImage().getScaledInstance(300,300,Image.SCALE_DEFAULT);
        JLabel imageLabel = new JLabel(new ImageIcon(image));
        imageLabel.setBounds(500,60,300,300);
        panel.add(imageLabel);

        // Title
        JLabel title = new JLabel("Update Room Status");
        title.setBounds(124,11,300,25);
        title.setFont(new Font("Tahoma",Font.BOLD,20));
        title.setForeground(Color.WHITE);
        panel.add(title);

        // Customer ID
        JLabel idLabel = new JLabel("Customer ID :");
        idLabel.setBounds(25,88,120,14);
        idLabel.setForeground(Color.WHITE);
        panel.add(idLabel);

        Choice choice = new Choice();
        choice.setBounds(248,85,140,20);
        panel.add(choice);

        // Load customer IDs
        try{
            con c = new con();
            ResultSet rs = c.statement.executeQuery("select number from customer");
            while(rs.next()){
                choice.add(rs.getString("number"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Room Number
        JLabel roomLabel = new JLabel("Room Number :");
        roomLabel.setBounds(25,129,150,14);
        roomLabel.setForeground(Color.WHITE);
        panel.add(roomLabel);

        JTextField roomField = new JTextField();
        roomField.setBounds(248,129,140,20);
        panel.add(roomField);

        // Availability
        JLabel availLabel = new JLabel("Availability :");
        availLabel.setBounds(25,174,150,14);
        availLabel.setForeground(Color.WHITE);
        panel.add(availLabel);

        JTextField availField = new JTextField();
        availField.setBounds(248,174,140,20);
        panel.add(availField);

        // Cleaning Status
        JLabel cleanLabel = new JLabel("Cleaning Status :");
        cleanLabel.setBounds(25,216,150,14);
        cleanLabel.setForeground(Color.WHITE);
        panel.add(cleanLabel);

        JTextField cleanField = new JTextField();
        cleanField.setBounds(248,216,140,20);
        panel.add(cleanField);

        // Buttons
        JButton check = new JButton("Check");
        check.setBounds(281,378,89,23);
        check.setBackground(Color.BLACK);     // ✅ black background
        check.setForeground(Color.WHITE);     // ✅ white text
        panel.add(check);

        JButton update = new JButton("Update");
        update.setBounds(120,315,89,23);
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        panel.add(update);

        JButton back = new JButton("Back");
        back.setBounds(180,355,89,23);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        panel.add(back);

        // Back button
        back.addActionListener(e -> setVisible(false));

        // ✅ CHECK BUTTON (WORKING)
        check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = choice.getSelectedItem();

                try{
                    con conn = new con();

                    // Get room from customer
                    ResultSet rs = conn.statement.executeQuery(
                            "select room from customer where number='" + id + "'"
                    );

                    String room = "";
                    if(rs.next()){
                        room = rs.getString("room");
                        roomField.setText(room);
                    }

                    // Get room details
                    ResultSet rs2 = conn.statement.executeQuery(
                            "select * from room where roomnumber='" + room + "'"
                    );

                    if(rs2.next()){
                        availField.setText(rs2.getString("availability"));
                        cleanField.setText(rs2.getString("cleaning_status")); // ✅ fixed
                    }

                } catch (Exception ex){
                    ex.printStackTrace();
                }
            }
        });

        // ✅ UPDATE BUTTON (WORKING)
        update.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    con conn = new con();

                    String room = roomField.getText();
                    String availability = availField.getText();
                    String clean = cleanField.getText();

                    String query = "UPDATE room SET availability='" + availability +
                            "', cleaning_status='" + clean + "' WHERE roomnumber='" + room + "'";

                    conn.statement.executeUpdate(query);

                    JOptionPane.showMessageDialog(null, "Room Updated Successfully");

                } catch (Exception ex){
                    ex.printStackTrace();
                }
            }
        });

        // Frame settings
        setSize(950,450);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new UpdateRoom();
    }
}