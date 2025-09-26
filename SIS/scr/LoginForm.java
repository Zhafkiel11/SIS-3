package scr;
import java.awt.*;
import java.util.regex.Pattern;
import javax.swing.*;

public class LoginForm extends JFrame {
    private final JTextField txtEmail;
    private final JPasswordField txtPassword;
    private final JButton btnLogin;
    private final JButton btnCancel;
    private final JButton btnRegister;

    // Static variables to store registered credentials
    public static String registeredEmail = "admin@example.com";
    public static String registeredPassword = "123456";

    public LoginForm() {
        setTitle("Login");
        setSize(420, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());

        // Set window icon
        Icon loginIcon = UIUtils.loadScaledIcon("/photo/log in.png", 32, 32);
        if (loginIcon != null) {
            setIconImage(((ImageIcon) loginIcon).getImage());
        }

        JPanel mainPanel = createRoundedPanel();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Logo
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        JLabel logoLabel = new JLabel();
        Icon logoIcon = UIUtils.loadScaledIcon("/photo/AICSlogo.png", 80, 80);
        if (logoIcon != null) {
            logoLabel.setIcon(logoIcon);
        }
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(logoLabel, gbc);

        // Title
        JLabel lblTitle = new JLabel("Student Login", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(new Color(40, 70, 110));
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        mainPanel.add(lblTitle, gbc);

        // Email
        gbc.gridwidth = 1;
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 0; gbc.gridy = 2;
        mainPanel.add(lblEmail, gbc);

        txtEmail = new JTextField(20);
        txtEmail.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1; gbc.gridy = 2;
        mainPanel.add(txtEmail, gbc);
        txtEmail.setBorder(new RoundedBorder(9)); // Text field border round

        // Password
        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 0; gbc.gridy = 3;
        mainPanel.add(lblPassword, gbc);

        txtPassword = new JPasswordField(20);
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1; gbc.gridy = 3;
        mainPanel.add(txtPassword, gbc);
        txtPassword.setBorder(new RoundedBorder(9)); // Text field border round



        // Buttons
        btnLogin = UIUtils.createStyledButton("Login", AppTheme.PRIMARY_COLOR);
        btnCancel = UIUtils.createStyledButton("Cancel", new Color(108, 122, 137));
        btnRegister = UIUtils.createStyledButton("Register", new Color(46, 204, 113));

        JPanel panelButtons = new JPanel();
        panelButtons.setOpaque(false);
        panelButtons.add(btnLogin);
        panelButtons.add(btnCancel);
        panelButtons.add(btnRegister);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        mainPanel.add(panelButtons, gbc);

        add(mainPanel);

        // Actions
        btnLogin.addActionListener(e -> loginAction());
        btnCancel.addActionListener(e -> System.exit(0));
        btnRegister.addActionListener(e -> {
            new RegisterForm().setVisible(true);
            dispose();
        });
    }

    private JPanel createRoundedPanel() {
        JPanel panel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(240, 248, 255));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            }
        };
        panel.setPreferredSize(new Dimension(380, 340));
        panel.setOpaque(false);
        return panel;
    }

    private void loginAction() {
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both email and password.",
                    "Login Incomplete", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Check if email is correct first
        if (email.equals(registeredEmail)) {
            // If email is correct, check password
            if (password.equals(registeredPassword)) {
                JOptionPane.showMessageDialog(this, "Login successful!");
                SwingUtilities.invokeLater(() -> {
                    new Dashboard().setVisible(true);
                });
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "The password you entered is incorrect.",
                        "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "The email address you entered is not registered.",
                    "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginForm().setVisible(true));
    }
}

// ===================== REGISTER FORM =====================
class RegisterForm extends JFrame {
    private final JTextField txtName;
    private final JTextField txtEmail;
    private final JPasswordField txtPassword;
    private final JPasswordField txtConfirm;
    private final JButton btnRegister;
    private final JButton btnBack;

    public RegisterForm() {
        setTitle("Register");
        setSize(420, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());

        JPanel mainPanel = createRoundedPanel();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Logo
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        JLabel logoLabel = new JLabel();
        Icon logoIcon = UIUtils.loadScaledIcon("/photo/AICSlogo.png", 80, 80);
        if (logoIcon != null) {
            logoLabel.setIcon(logoIcon);
        }
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(logoLabel, gbc);

        // Title
        JLabel lblTitle = new JLabel("Register", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(new Color(40, 70, 110));
        gbc.gridy = 1;
        mainPanel.add(lblTitle, gbc);

        gbc.gridwidth = 1; gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 2;
        mainPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        txtName = new JTextField(20);
        txtName.setBorder(new RoundedBorder(9));
        mainPanel.add(txtName, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        mainPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        txtEmail = new JTextField(20);
        txtEmail.setBorder(new RoundedBorder(9));
        mainPanel.add(txtEmail, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        mainPanel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        txtPassword = new JPasswordField(20);
        txtPassword.setBorder(new RoundedBorder(9));
        mainPanel.add(txtPassword, gbc);

        gbc.gridx = 0; gbc.gridy = 5;
        mainPanel.add(new JLabel("Confirm Password:"), gbc);
        gbc.gridx = 1;
        txtConfirm = new JPasswordField(20);
        txtConfirm.setBorder(new RoundedBorder(9));
        mainPanel.add(txtConfirm, gbc);

        // Use the centralized UI utility for consistent button styling
        btnRegister = UIUtils.createStyledButton("Register", new Color(46, 204, 113));
        btnBack = UIUtils.createStyledButton("Back to Login", new Color(108, 122, 137));


        JPanel panelButtons = new JPanel();
        panelButtons.setOpaque(false);
        panelButtons.add(btnRegister);
        panelButtons.add(btnBack);

        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(panelButtons, gbc);

        add(mainPanel);

        btnRegister.addActionListener(e -> registerAction());
        btnBack.addActionListener(e -> {
            new LoginForm().setVisible(true);
            dispose();
        });
    }

    private JPanel createRoundedPanel() {
        JPanel panel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(240, 248, 255));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            }
        };
        panel.setPreferredSize(new Dimension(380, 400));
        panel.setOpaque(false);
        return panel;
    }

    private void registerAction() {
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword());
        String confirm = new String(txtConfirm.getPassword());

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Email validation using regex
        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";
        if (!Pattern.compile(emailRegex).matcher(email).matches()) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address (e.g., user@example.com).", "Invalid Email Format", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!password.equals(confirm)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Store registered credentials for LoginForm
        LoginForm.registeredEmail = email;
        LoginForm.registeredPassword = password;

        JOptionPane.showMessageDialog(this, "Registration successful for " + name + "!");
        new LoginForm().setVisible(true);
        dispose();
    }
}
