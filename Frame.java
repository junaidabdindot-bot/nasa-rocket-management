package Frame;

import Entity.Rocket;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;
import java.io.*;

public class Frame extends JFrame implements ActionListener {
    private Rocket selectedRocket = null;
    private JTextField tfMissionName, tfLaunchDate, tfLaunchTime, tfLaunchSite;
    private DefaultTableModel tableModel;
    private JTable table;
    private int selectedRow = -1;

    public Frame() {
        super("NASA Rocket Management System");
        setBounds(30, 20, 1200, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);

        JLabel background = new JLabel(new ImageIcon("Picture/background.jpg"));
        background.setBounds(0, 0, 1200, 650);
        setContentPane(background);
        background.setLayout(null);

        createTitle(background);
        createNasaLogo(background);
        createRocketCards(background);
        createLaunchDetails(background);
        createMissionTable(background);
       
        loadMissionsFromFile();
        setVisible(true);
    }

    private void createTitle(JLabel bg) {
        JLabel title = new JLabel("NASA ROCKET MANAGEMENT SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Cambria", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        title.setBounds(0, 15, 1200, 50);
        bg.add(title);
    }

    private void createNasaLogo(JLabel bg) {
        JLabel logo = new JLabel(new ImageIcon("Picture/nasa_logo.jpg"));
        logo.setBounds(30, 5, 80, 80);
        bg.add(logo);
    }

    private void createRocketCards(JLabel bg) {
        String[][] rockets = {
            {"Falcon 9", "Falcon 9 FT", "Booster", "Ready", "falcon9.jpg"},
            {"SLS", "SLS Block 1", "Heavy Lift", "Ready", "sls.jpg"},
            {"Atlas V", "Atlas V 551", "Booster", "Ready", "atlasv.jpg"},
            {"Delta IV Heavy", "Delta IV Heavy", "Heavy Lift", "Ready", "deltaiv.jpg"},
            {"New Shepard", "New Shepard", "Suborbital", "Ready", "newshepard.jpg"}
        };

        int x = 35;
        for (String[] r : rockets) {
            JPanel card = new JPanel(null);
            card.setBounds(x, 90, 205, 265);
            card.setBackground(new Color(0, 0, 0, 190));
            card.setBorder(BorderFactory.createLineBorder(new Color(0, 191, 255), 2));

            JLabel image = new JLabel(new ImageIcon(new ImageIcon("Picture/" + r[4]).getImage().getScaledInstance(180, 125, Image.SCALE_SMOOTH)));
            image.setBounds(12, 10, 180, 125);
            card.add(image);

            JLabel name = new JLabel(r[0], SwingConstants.CENTER);
            name.setFont(new Font("Cambria", Font.BOLD, 15));
            name.setForeground(Color.WHITE);
            name.setBounds(0, 140, 205, 25);
            card.add(name);

            JLabel model = new JLabel("Model: " + r[1], SwingConstants.CENTER);
            model.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            model.setForeground(Color.LIGHT_GRAY);
            model.setBounds(0, 165, 205, 18);
            card.add(model);

            JLabel type = new JLabel("Type: " + r[2], SwingConstants.CENTER);
            type.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            type.setForeground(Color.LIGHT_GRAY);
            type.setBounds(0, 183, 205, 18);
            card.add(type);

            JLabel status = new JLabel("Status: " + r[3], SwingConstants.CENTER);
            status.setForeground(new Color(50, 255, 50));
            status.setFont(new Font("Cambria", Font.BOLD, 12));
            status.setBounds(0, 203, 205, 18);
            card.add(status);

            JButton select = new JButton("Select Rocket");
            select.setBounds(42, 228, 120, 28);
            select.setBackground(new Color(0, 51, 153));
            select.setForeground(Color.WHITE);
            select.setFont(new Font("Cambria", Font.BOLD, 12));
            select.setFocusPainted(false);
            select.setBorder(null);
            select.addActionListener(e -> {
                selectedRocket = new Rocket(r[0], r[1], r[2], r[3]);
                JOptionPane.showMessageDialog(this, r[0] + " Selected!");
            });
            card.add(select);

            bg.add(card);
            x += 222;
        }
    }

    private void createLaunchDetails(JLabel bg) {
        JPanel panel = new JPanel(null);
        panel.setBounds(35, 365, 1130, 125);
        panel.setBackground(new Color(0, 0, 0, 200));
        bg.add(panel);

        JLabel title = new JLabel("LAUNCH DETAILS");
        title.setFont(new Font("Cambria", Font.BOLD, 18));
        title.setForeground(Color.WHITE);
        title.setBounds(15, 5, 200, 25);
        panel.add(title);

        addField(panel, "Mission Name:", 15, 35, tfMissionName = new JTextField(""));
        addField(panel, "Launch Date:", 15, 75, tfLaunchDate = new JTextField(""));
        addField(panel, "Launch Time:", 440, 35, tfLaunchTime = new JTextField(""));
        addField(panel, "Launch Site:", 440, 75, tfLaunchSite = new JTextField(""));

        // === Buttons Configuration ===
        int btnX = 950;
        int btnWidth = 160;
        int btnHeight = 24;
        int spacing = 26;

        Color buttonBlue = new Color(0, 51, 153);
        Color buttonRed = new Color(153, 0, 0);

        JButton clear = new JButton("Clear Selection");
        clear.setBounds(btnX, 12, btnWidth, btnHeight);
        clear.setBackground(buttonBlue);
        clear.setForeground(Color.WHITE);
        clear.setFont(new Font("Cambria", Font.BOLD, 12));
        clear.setFocusPainted(false);
        clear.setBorder(null);
        clear.addActionListener(e -> clearFields());
        panel.add(clear);

        JButton schedule = new JButton("Schedule Launch");
        schedule.setBounds(btnX, 12 + spacing, btnWidth, btnHeight);
        schedule.setBackground(buttonBlue);
        schedule.setForeground(Color.WHITE);
        schedule.setFont(new Font("Cambria", Font.BOLD, 12));
        schedule.setFocusPainted(false);
        schedule.setBorder(null);
        schedule.addActionListener(this);
        panel.add(schedule);

        JButton update = new JButton("Update Mission");
        update.setBounds(btnX, 12 + spacing * 2, btnWidth, btnHeight);
        update.setBackground(buttonBlue);
        update.setForeground(Color.WHITE);
        update.setFont(new Font("Cambria", Font.BOLD, 12));
        update.setFocusPainted(false);
        update.setBorder(null);
        update.addActionListener(e -> updateMission());
        panel.add(update);

        JButton delete = new JButton("Delete Mission");
        delete.setBounds(btnX, 12 + spacing * 3, btnWidth, btnHeight);
        delete.setBackground(buttonRed);
        delete.setForeground(Color.WHITE);
        delete.setFont(new Font("Cambria", Font.BOLD, 12));
        delete.setFocusPainted(false);
        delete.setBorder(null);
        delete.addActionListener(e -> deleteMission());
        panel.add(delete);
    }
	
    private void addField(JPanel p, String lblText, int x, int y, JTextField tf) {
        JLabel lbl = new JLabel(lblText);
        lbl.setForeground(Color.WHITE);
        lbl.setBounds(x, y, 110, 25);
        p.add(lbl);

        tf.setBounds(x + 115, y, 250, 25);
        tf.setBackground(new Color(30, 30, 30));
        tf.setForeground(Color.WHITE);
        tf.setCaretColor(Color.WHITE);
        tf.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80)));
        p.add(tf);
    }

    private void createMissionTable(JLabel bg) {
        JLabel title = new JLabel("MISSION LIST");
        title.setFont(new Font("Cambria", Font.BOLD, 18));
        title.setForeground(Color.WHITE);
        title.setBounds(35, 495, 200, 25);
        bg.add(title);

        String[] columns = {"Mission Name", "Rocket", "Launch Date", "Launch Time", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                selectedRow = table.getSelectedRow();
                tfMissionName.setText((String) tableModel.getValueAt(selectedRow, 0));
                tfLaunchDate.setText((String) tableModel.getValueAt(selectedRow, 2));
                tfLaunchTime.setText((String) tableModel.getValueAt(selectedRow, 3));
            }
        });

        Color spaceBlue = new Color(0, 20, 40);
        table.setBackground(spaceBlue);
        table.setForeground(new Color(0, 255, 127));
        table.setGridColor(new Color(0, 102, 204));
        table.setRowHeight(25);

        JTableHeader header = table.getTableHeader();
        header.setBackground(new Color(0, 50, 100));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Cambria", Font.BOLD, 13));

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(35, 520, 1130, 85);
        scroll.getViewport().setBackground(spaceBlue);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204)));
        bg.add(scroll);
    }

    private void loadMissionsFromFile() {
        try {
            File file = new File("./Data/missions.txt");
            if (file.exists()) {
                BufferedReader br = new BufferedReader(new FileReader(file));
                String line;
                while ((line = br.readLine()) != null) {
                    String[] data = line.split(",");
                    if (data.length == 5) tableModel.addRow(data);
                }
                br.close();
            }
        } catch (Exception e) {}
    }

    private void clearFields() {
        selectedRocket = null;
        selectedRow = -1;
        tfMissionName.setText("");
        tfLaunchDate.setText("");
        tfLaunchTime.setText("");
        tfLaunchSite.setText("");
    }

    private void updateMission() {
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a mission from the table to update!");
            return;
        }
        if (tfMissionName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mission Name cannot be empty!");
            return;
        }

        tableModel.setValueAt(tfMissionName.getText(), selectedRow, 0);
        tableModel.setValueAt(tfLaunchDate.getText(), selectedRow, 2);
        tableModel.setValueAt(tfLaunchTime.getText(), selectedRow, 3);

        saveAllMissionsToFile();
        JOptionPane.showMessageDialog(this, "Mission Updated Successfully!");
        clearFields();
    }

    private void deleteMission() {
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a mission from the table to delete!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this mission?", 
            "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            tableModel.removeRow(selectedRow);
            saveAllMissionsToFile();
            JOptionPane.showMessageDialog(this, "Mission Deleted Successfully!");
            clearFields();
        }
    }

    private void saveAllMissionsToFile() {
        try {
            File file = new File("./Data/missions.txt");
            FileWriter fw = new FileWriter(file, false);
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                fw.write(tableModel.getValueAt(i, 0) + "," +
                        tableModel.getValueAt(i, 1) + "," +
                        tableModel.getValueAt(i, 2) + "," +
                        tableModel.getValueAt(i, 3) + "," +
                        tableModel.getValueAt(i, 4) + "\n");
            }
            fw.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving to file!");
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (selectedRocket == null) {
            JOptionPane.showMessageDialog(this, "Please select a rocket first!");
            return;
        }
        if (tfMissionName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in the mission name!");
            return;
        }

        selectedRocket.saveMission(tfMissionName.getText(), 
                                 tfLaunchDate.getText(), 
                                 tfLaunchTime.getText(), 
                                 tfLaunchSite.getText());

        tableModel.addRow(new Object[]{
            tfMissionName.getText(), 
            selectedRocket.getRocketName(), 
            tfLaunchDate.getText(), 
            tfLaunchTime.getText(), 
            "Scheduled"
        });

        JOptionPane.showMessageDialog(this, "Mission Scheduled!");
        clearFields();
    }
}