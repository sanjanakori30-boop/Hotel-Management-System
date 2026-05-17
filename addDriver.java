package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class addDriver extends JFrame implements ActionListener {

    JTextField nameText, ageText, carCText, carNText, locText;
    JComboBox<String> comboBox, comboBox1;
    JButton add, back;

    addDriver() {

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 890, 490);
        panel.setBackground(new Color(3, 45, 48));
        panel.setLayout(null);
        add(panel);

        JLabel label = new JLabel("ADD DRIVERS");
        label.setBounds(194, 10, 200, 22);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Tahoma", Font.BOLD, 22));
        panel.add(label);

        JLabel name = new JLabel("NAME");
        name.setBounds(64, 70, 102, 22);
        name.setForeground(Color.WHITE);
        panel.add(name);

        nameText = new JTextField();
        nameText.setBounds(174, 70, 156, 20);
        panel.add(nameText);

        JLabel age = new JLabel("AGE");
        age.setBounds(64, 110, 102, 22);
        age.setForeground(Color.WHITE);
        panel.add(age);

        ageText = new JTextField();
        ageText.setBounds(174, 110, 156, 20);
        panel.add(ageText);

        JLabel gender = new JLabel("GENDER");
        gender.setBounds(64, 150, 102, 22);
        gender.setForeground(Color.WHITE);
        panel.add(gender);

        comboBox = new JComboBox<>(new String[]{"MALE", "FEMALE"});
        comboBox.setBounds(176, 150, 154, 20);
        panel.add(comboBox);

        JLabel carC = new JLabel("Car Company");
        carC.setBounds(64, 190, 120, 22);
        carC.setForeground(Color.WHITE);
        panel.add(carC);

        carCText = new JTextField();
        carCText.setBounds(174, 190, 156, 20);
        panel.add(carCText);

        JLabel carN = new JLabel("Car Name");
        carN.setBounds(64, 230, 120, 22);
        carN.setForeground(Color.WHITE);
        panel.add(carN);

        carNText = new JTextField();
        carNText.setBounds(174, 230, 156, 20);
        panel.add(carNText);

        JLabel available = new JLabel("AVAILABLE");
        available.setBounds(64, 270, 102, 22);
        available.setForeground(Color.WHITE);
        panel.add(available);

        comboBox1 = new JComboBox<>(new String[]{"YES", "NO"});
        comboBox1.setBounds(176, 270, 154, 20);
        panel.add(comboBox1);

        JLabel loc = new JLabel("LOCATION");
        loc.setBounds(64, 310, 102, 22);
        loc.setForeground(Color.WHITE);
        panel.add(loc);

        locText = new JTextField();
        locText.setBounds(174, 310, 156, 20);
        panel.add(locText);

        // ✅ ADD BUTTON
        add = new JButton("ADD");
        add.setBounds(64, 380, 111, 33);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.setFocusPainted(false);
        add.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2)); // white border
        add.setOpaque(true);
        add.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add.addActionListener(this);
        panel.add(add);

        // ✅ BACK BUTTON
        back = new JButton("BACK");
        back.setBounds(198, 380, 111, 33);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFocusPainted(false);
        back.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2)); // white border
        back.setOpaque(true);
        back.setCursor(new Cursor(Cursor.HAND_CURSOR));
        back.addActionListener(this);
        panel.add(back);

        // Image
        try {
            ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/license.png"));
            Image image = imageIcon.getImage().getScaledInstance(300, 300, Image.SCALE_DEFAULT);
            JLabel label1 = new JLabel(new ImageIcon(image));
            label1.setBounds(500, 60, 300, 300);
            panel.add(label1);
        } catch (Exception e) {
            System.out.println("Image not found");
        }

        setUndecorated(true);
        setLayout(null);
        setSize(900, 500);

        // ✅ LEFT SIDE MIDDLE POSITION
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = 0;
        int y = (screenSize.height - getHeight()) / 2;
        setLocation(x, y);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == add) {
            String name = nameText.getText();
            String age = ageText.getText();
            String gender = (String) comboBox.getSelectedItem();
            String company = carCText.getText();
            String carname = carNText.getText();
            String available = (String) comboBox1.getSelectedItem();
            String location = locText.getText();

            try {
                con c = new con();
                String q = "INSERT INTO driver1(name, age, gender, company, carname, available, location) " +
                        "VALUES ('" + name + "','" + age + "','" + gender + "','" + company + "','" + carname + "','" + available + "','" + location + "')";

                c.statement.executeUpdate(q);

                JOptionPane.showMessageDialog(null, "Driver Added Successfully ✅");
                setVisible(false);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new addDriver();
    }
}