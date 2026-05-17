package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;

public class Reception extends JFrame {

    Reception(){

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(280,5,1200,820);
        panel.setBackground(new Color(3,45,48));
        add(panel);

        JPanel panel1 = new JPanel();
        panel1.setLayout(null);
        panel1.setBounds(5,5,270,820);
        panel1.setBackground(new Color(3,45,48));
        add(panel1);

        // Right image
        ImageIcon i111 = new ImageIcon(ClassLoader.getSystemResource("icon/cccc.gif"));
        Image i22 = i111.getImage().getScaledInstance(800,800,Image.SCALE_DEFAULT);
        JLabel label11 = new JLabel(new ImageIcon(i22));
        label11.setBounds(300,20,800,600);
        panel.add(label11);

        // Left image
        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icon/login.gif"));
        Image i2 = i11.getImage().getScaledInstance(250,250,Image.SCALE_DEFAULT);
        JLabel label1 = new JLabel(new ImageIcon(i2));
        label1.setBounds(15,460,250,250);
        panel1.add(label1);

        // Buttons
        JButton btnNCF = new JButton("New Customer Form");
        btnNCF.setBounds(30,30,200,30);
        styleButton(btnNCF);
        panel1.add(btnNCF);
        btnNCF.addActionListener(e -> new NewCustomer());

        JButton btnRoom = new JButton("Room");
        btnRoom.setBounds(30,70,200,30);
        styleButton(btnRoom);
        panel1.add(btnRoom);
        btnRoom.addActionListener(e -> new Room());

        JButton btnDepartment = new JButton("Department");
        btnDepartment.setBounds(30,110,200,30);
        styleButton(btnDepartment);
        panel1.add(btnDepartment);
        btnDepartment.addActionListener(e -> new Department());

        JButton btnAEI = new JButton("All Employee Info");
        btnAEI.setBounds(30,150,200,30);
        styleButton(btnAEI);
        panel1.add(btnAEI);
        btnAEI.addActionListener(e -> new Employee());

        JButton btnCI = new JButton("Customer Info");
        btnCI.setBounds(30,190,200,30);
        styleButton(btnCI);
        panel1.add(btnCI);
        btnCI.addActionListener(e -> new CustomerInfo());

        JButton btnMI = new JButton("Manager Info");
        btnMI.setBounds(30,230,200,30);
        styleButton(btnMI);
        panel1.add(btnMI);
        btnMI.addActionListener(e -> new ManagerInfo());

        JButton btnCO = new JButton("Check Out");
        btnCO.setBounds(30,270,200,30);
        styleButton(btnCO);
        panel1.add(btnCO);
        btnCO.addActionListener(e -> new CheckOut());

        JButton btnUC = new JButton("Update Check-In Details");
        btnUC.setBounds(30,310,200,30);
        styleButton(btnUC);
        panel1.add(btnUC);
        btnUC.addActionListener(e -> new UpdateCheck()); // ✅ FIXED

        JButton btnURS = new JButton("Update Room Status");
        btnURS.setBounds(30,350,200,30);
        styleButton(btnURS);
        panel1.add(btnURS);
        btnURS.addActionListener(e -> new UpdateRoom());

        JButton btnPUS = new JButton("Pick up Service");
        btnPUS.setBounds(30,390,200,30);
        styleButton(btnPUS);
        panel1.add(btnPUS);
        btnPUS.addActionListener(e -> new PickUp());

        JButton btnSR = new JButton("Search Room");
        btnSR.setBounds(30,430,200,30);
        styleButton(btnSR);
        panel1.add(btnSR);
        btnSR.addActionListener(e -> new SearchRoom());

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(1500,900);


        setLocationRelativeTo(null);

        setVisible(true);
    }

    private void styleButton(JButton btn){
        btn.setBackground(Color.BLACK);
        btn.setForeground(Color.WHITE);
    }

    public static void main(String[] args) {
        new Reception();
    }
}