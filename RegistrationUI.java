import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistrationUI extends JFrame {
    private JTextField usernameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JButton registerButton;
    private JButton backButton;
    private JLabel messageLabel;

    public RegistrationUI() {
        setTitle("HabitQuest - Register");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Logo/Title
        JLabel logoLabel = new JLabel("🎯 HabitQuest");
        logoLabel.setFont(new Font("Arial", Font.BOLD, 28));
        logoLabel.setForeground(new Color(70, 130, 180));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(logoLabel, gbc);

        // Title
        JLabel titleLabel = new JLabel("Create Your Account");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(titleLabel, gbc);

        // Separator
        JSeparator sep1 = new JSeparator();
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(5, 10, 15, 10);
        panel.add(sep1, gbc);
        gbc.insets = new Insets(10, 10, 10, 10);

        // Username label
        JLabel usernameLabel = new JLabel("Username:");
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(usernameLabel, gbc);

        // Username field
        usernameField = new JTextField(15);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 1;
        gbc.gridy = 3;
        panel.add(usernameField, gbc);

        // Email label
        JLabel emailLabel = new JLabel("Email:");
        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(emailLabel, gbc);

        // Email field
        emailField = new JTextField(15);
        emailField.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 1;
        gbc.gridy = 4;
        panel.add(emailField, gbc);

        // Password label
        JLabel passwordLabel = new JLabel("Password:");
        gbc.gridx = 0;
        gbc.gridy = 5;
        panel.add(passwordLabel, gbc);

        // Password field
        passwordField = new JPasswordField(15);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 1;
        gbc.gridy = 5;
        panel.add(passwordField, gbc);

        // Confirm Password label
        JLabel confirmLabel = new JLabel("Confirm Password:");
        gbc.gridx = 0;
        gbc.gridy = 6;
        panel.add(confirmLabel, gbc);

        // Confirm Password field
        confirmPasswordField = new JPasswordField(15);
        confirmPasswordField.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 1;
        gbc.gridy = 6;
        panel.add(confirmPasswordField, gbc);

        // Register button
        registerButton = new JButton("📝 Register");
        registerButton.setBackground(new Color(100, 150, 100));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFont(new Font("Arial", Font.BOLD, 12));
        registerButton.setPreferredSize(new Dimension(100, 35));
        registerButton.addActionListener(new RegisterButtonListener());
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(15, 10, 5, 10);
        panel.add(registerButton, gbc);

        // Back button
        backButton = new JButton("← Back");
        backButton.setBackground(new Color(150, 150, 150));
        backButton.setForeground(Color.WHITE);
        backButton.setFont(new Font("Arial", Font.BOLD, 12));
        backButton.setPreferredSize(new Dimension(100, 35));
        backButton.addActionListener(new BackButtonListener());
        gbc.gridx = 1;
        gbc.gridy = 7;
        panel.add(backButton, gbc);

        // Message label
        messageLabel = new JLabel("");
        messageLabel.setForeground(Color.RED);
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(10, 10, 10, 10);
        panel.add(messageLabel, gbc);

        // Password requirements label
        JLabel reqLabel = new JLabel("Password: 6+ chars, 1 uppercase, 1 lowercase, 1 digit");
        reqLabel.setFont(new Font("Arial", Font.PLAIN, 10));
        reqLabel.setForeground(Color.GRAY);
        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(reqLabel, gbc);

        add(panel);
        setVisible(true);
    }

    private class RegisterButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = usernameField.getText().trim();
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword());
            String confirmPassword = new String(confirmPasswordField.getPassword());

            // Validation
            if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
                messageLabel.setText("All fields are required");
                messageLabel.setForeground(Color.RED);
                return;
            }

            if (!PasswordUtil.isValidEmail(email)) {
                messageLabel.setText("Invalid email format");
                messageLabel.setForeground(Color.RED);
                return;
            }

            if (!password.equals(confirmPassword)) {
                messageLabel.setText("Passwords do not match");
                messageLabel.setForeground(Color.RED);
                return;
            }

            if (!PasswordUtil.isPasswordStrong(password)) {
                messageLabel.setText("Password not strong enough");
                messageLabel.setForeground(Color.RED);
                return;
            }

            if (UserDAO.userExists(username)) {
                messageLabel.setText("Username already exists");
                messageLabel.setForeground(Color.RED);
                return;
            }

            if (UserDAO.emailExists(email)) {
                messageLabel.setText("Email already exists");
                messageLabel.setForeground(Color.RED);
                return;
            }

            // Register user
            if (UserDAO.registerUser(username, email, password)) {
                messageLabel.setText("Registration successful!");
                messageLabel.setForeground(new Color(0, 150, 0));
                JOptionPane.showMessageDialog(RegistrationUI.this, "Account created! Please login.");
                new LoginUI();
                dispose();
            } else {
                messageLabel.setText("Registration failed");
                messageLabel.setForeground(Color.RED);
            }
        }
    }

    private class BackButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            new LoginUI();
            dispose();
        }
    }
}
