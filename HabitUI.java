import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
//import java.util.DefaultListModel;

public class HabitUI extends JFrame {
    private ArrayList<Habit> habits;
    private DefaultListModel<String> listModel;
    private JList<String> habitList;
    private JLabel statsLabel;
    private String currentUser;

    public HabitUI(String username) {
        this.currentUser = username;
        this.habits = new ArrayList<>();

        setTitle("HabitQuest - " + username);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 600);
        setLocationRelativeTo(null);
        setResizable(true);

        // Main panel with border layout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(240, 240, 240));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Top panel - Title and user info
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(70, 130, 180));

        JLabel titleLabel = new JLabel("HabitQuest - Habit Tracker");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setForeground(Color.WHITE);

        JLabel userLabel = new JLabel("User: " + username);
        userLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        userLabel.setForeground(Color.WHITE);

        topPanel.add(titleLabel, BorderLayout.WEST);
        topPanel.add(userLabel, BorderLayout.EAST);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // Center panel - Habit list
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(new Color(240, 240, 240));

        JLabel listLabel = new JLabel("Your Habits:");
        listLabel.setFont(new Font("Arial", Font.BOLD, 14));

        listModel = new DefaultListModel<>();
        habitList = new JList<>(listModel);
        habitList.setFont(new Font("Arial", Font.PLAIN, 12));
        habitList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        habitList.setBackground(new Color(255, 255, 255));
        habitList.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

        JScrollPane scrollPane = new JScrollPane(habitList);
        scrollPane.setPreferredSize(new Dimension(600, 300));

        centerPanel.add(listLabel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Stats panel
        statsLabel = new JLabel("Total Habits: 0 | Total Points: 0");
        statsLabel.setFont(new Font("Arial", Font.BOLD, 12));
        statsLabel.setForeground(new Color(0, 100, 0));
        statsLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        mainPanel.add(statsLabel, BorderLayout.SOUTH);

        // Button panel
        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        buttonPanel.setBackground(new Color(240, 240, 240));

        JButton addBtn = new JButton("➕ Add Habit");
        addBtn.setFont(new Font("Arial", Font.BOLD, 12));
        addBtn.setBackground(new Color(100, 150, 100));
        addBtn.setForeground(Color.WHITE);
        addBtn.addActionListener(e -> addHabit());

        JButton checkInBtn = new JButton("✓ Check-in");
        checkInBtn.setFont(new Font("Arial", Font.BOLD, 12));
        checkInBtn.setBackground(new Color(70, 130, 180));
        checkInBtn.setForeground(Color.WHITE);
        checkInBtn.addActionListener(e -> checkInHabit());

        JButton viewBtn = new JButton("👁 View Details");
        viewBtn.setFont(new Font("Arial", Font.BOLD, 12));
        viewBtn.setBackground(new Color(180, 140, 70));
        viewBtn.setForeground(Color.WHITE);
        viewBtn.addActionListener(e -> viewHabitDetails());

        JButton deleteBtn = new JButton("🗑 Delete");
        deleteBtn.setFont(new Font("Arial", Font.BOLD, 12));
        deleteBtn.setBackground(new Color(200, 80, 80));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.addActionListener(e -> deleteHabit());

        JButton refreshBtn = new JButton("🔄 Refresh");
        refreshBtn.setFont(new Font("Arial", Font.BOLD, 12));
        refreshBtn.setBackground(new Color(100, 100, 150));
        refreshBtn.setForeground(Color.WHITE);
        refreshBtn.addActionListener(e -> refreshList());

        JButton logoutBtn = new JButton("🚪 Logout");
        logoutBtn.setFont(new Font("Arial", Font.BOLD, 12));
        logoutBtn.setBackground(new Color(150, 50, 50));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.addActionListener(e -> logout());

        buttonPanel.add(addBtn);
        buttonPanel.add(checkInBtn);
        buttonPanel.add(viewBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(refreshBtn);
        buttonPanel.add(logoutBtn);

        mainPanel.add(buttonPanel, BorderLayout.EAST);

        add(mainPanel);
        setVisible(true);
    }

    private void addHabit() {
        JDialog dialog = new JDialog(this, "Add Habit", true);
        dialog.setSize(350, 250);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Habit name
        JLabel nameLabel = new JLabel("Habit Name:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(nameLabel, gbc);

        JTextField nameField = new JTextField(15);
        gbc.gridx = 1;
        gbc.gridy = 0;
        panel.add(nameField, gbc);

        // Start time
        JLabel startLabel = new JLabel("Start Time (HHMM):");
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(startLabel, gbc);

        JTextField startField = new JTextField(15);
        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(startField, gbc);

        // End time
        JLabel endLabel = new JLabel("End Time (HHMM):");
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(endLabel, gbc);

        JTextField endField = new JTextField(15);
        gbc.gridx = 1;
        gbc.gridy = 2;
        panel.add(endField, gbc);

        // Buttons
        JButton saveBtn = new JButton("Save");
        saveBtn.setBackground(new Color(100, 150, 100));
        saveBtn.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        panel.add(saveBtn, gbc);

        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.setBackground(new Color(150, 150, 150));
        cancelBtn.setForeground(Color.WHITE);
        gbc.gridx = 1;
        gbc.gridy = 3;
        panel.add(cancelBtn, gbc);

        saveBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Habit name can't be empty!");
                return;
            }

            try {
                int startTime = Integer.parseInt(startField.getText().trim());
                int endTime = Integer.parseInt(endField.getText().trim());

                if (!isValidTime(startTime) || !isValidTime(endTime)) {
                    JOptionPane.showMessageDialog(dialog, "Invalid time! Use HHMM format (0000-2359)");
                    return;
                }

                habits.add(new Habit(name, startTime, endTime));
                JOptionPane.showMessageDialog(dialog, "Habit added successfully!");
                dialog.dispose();
                refreshList();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter valid numbers for times");
            }
        });

        cancelBtn.addActionListener(e -> dialog.dispose());

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void checkInHabit() {
        int selectedIndex = habitList.getSelectedIndex();
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, "Please select a habit!");
            return;
        }

        Habit habit = habits.get(selectedIndex);

        JDialog dialog = new JDialog(this, "Check-in: " + habit.getName(), true);
        dialog.setSize(300, 200);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel timeLabel = new JLabel("Current Time (HHMM):");
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(timeLabel, gbc);

        JTextField timeField = new JTextField(15);
        gbc.gridx = 1;
        gbc.gridy = 0;
        panel.add(timeField, gbc);

        JLabel completeLabel = new JLabel("Completed?");
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(completeLabel, gbc);

        JComboBox<String> completeCombo = new JComboBox<>(new String[]{"Yes", "No"});
        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(completeCombo, gbc);

        JButton submitBtn = new JButton("Submit");
        submitBtn.setBackground(new Color(70, 130, 180));
        submitBtn.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        panel.add(submitBtn, gbc);

        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.setBackground(new Color(150, 150, 150));
        cancelBtn.setForeground(Color.WHITE);
        gbc.gridx = 1;
        gbc.gridy = 2;
        panel.add(cancelBtn, gbc);

        submitBtn.addActionListener(e -> {
            try {
                int currentTime = Integer.parseInt(timeField.getText().trim());

                if (!isValidTime(currentTime)) {
                    JOptionPane.showMessageDialog(dialog, "Invalid time!");
                    return;
                }

                if (!habit.isTimeInRange(currentTime)) {
                    JOptionPane.showMessageDialog(dialog, "Not within habit time range!\nHabit time: " + 
                        String.format("%04d", habit.getStartTime()) + "-" + String.format("%04d", habit.getEndTime()));
                    return;
                }

                boolean completed = completeCombo.getSelectedIndex() == 0;

                if (completed) {
                    habit.setPoints(habit.getPoints() + 10);
                    habit.setStreak(habit.getStreak() + 1);

                    if (habit.getStreak() % 7 == 0) {
                        habit.setPoints(habit.getPoints() + 10);
                        JOptionPane.showMessageDialog(dialog, "BONUS! +10 points for " + habit.getStreak() + "-day streak!");
                    } else {
                        JOptionPane.showMessageDialog(dialog, "Great! +10 points");
                    }
                } else {
                    habit.setPoints(Math.max(0, habit.getPoints() - 5));
                    habit.setStreak(0);
                    JOptionPane.showMessageDialog(dialog, "Failed! -5 points");
                }

                dialog.dispose();
                refreshList();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter a valid time");
            }
        });

        cancelBtn.addActionListener(e -> dialog.dispose());

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void viewHabitDetails() {
        int selectedIndex = habitList.getSelectedIndex();
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, "Please select a habit!");
            return;
        }

        Habit habit = habits.get(selectedIndex);

        String details = "Habit: " + habit.getName() + "\n" +
                "Time Range: " + String.format("%04d", habit.getStartTime()) + "-" + String.format("%04d", habit.getEndTime()) + "\n" +
                "Streak: " + habit.getStreak() + " days\n" +
                "Points: " + habit.getPoints();

        JOptionPane.showMessageDialog(this, details, "Habit Details", JOptionPane.INFORMATION_MESSAGE);
    }

    private void deleteHabit() {
        int selectedIndex = habitList.getSelectedIndex();
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, "Please select a habit!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Delete this habit?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            habits.remove(selectedIndex);
            refreshList();
            JOptionPane.showMessageDialog(this, "Habit deleted!");
        }
    }

    private void refreshList() {
        listModel.clear();
        int totalPoints = 0;
        for (Habit h : habits) {
            listModel.addElement(h.toString());
            totalPoints += h.getPoints();
        }
        statsLabel.setText("Total Habits: " + habits.size() + " | Total Points: " + totalPoints);
    }

    private boolean isValidTime(int time) {
        int hh = time / 100;
        int mm = time % 100;
        return time >= 0 && time <= 2359 && hh <= 23 && mm <= 59;
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            new LoginUI();
            dispose();
        }
    }
}
