package scr;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Dashboard extends JFrame {
    private JLabel logoLabel;
    private static Dashboard instance;
    
    private StudentList studentListInstance; // Keep a reference to the StudentList window
    
    public Dashboard() {
        instance = this;
        setTitle("Student Information System - Administrator Dashboard");
        setSize(1000, 800);

        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Set a solid, professional background color
        getContentPane().setBackground(AppTheme.BACKGROUND_COLOR);

        // Create header
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        // Create side navigation panel
        JPanel sideNavPanel = createSideNavPanel();
        add(sideNavPanel, BorderLayout.WEST);

        // Create main dashboard panel
        JPanel mainPanel = createMainPanel();
        add(mainPanel, BorderLayout.CENTER);

        // Footer is no longer needed as logout/exit is in the side panel
        // JPanel footerPanel = createFooterPanel();
        // add(footerPanel, BorderLayout.SOUTH);
    }

    public static synchronized Dashboard getInstance() {
        if (instance == null) {
            instance = new Dashboard();
        }
        return instance;
    }

    public void setStudentListInstance(StudentList studentListInstance) {
        this.studentListInstance = studentListInstance;
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(AppTheme.PRIMARY_COLOR);
        headerPanel.setPreferredSize(new Dimension(900, 120));

        // Logo panel
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        logoPanel.setOpaque(false);

        logoLabel = new JLabel();
        loadLogo();
        logoPanel.add(logoLabel);

        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);

        JLabel titleLabel = new JLabel("Student Information System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(AppTheme.TEXT_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Administrator Dashboard");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitleLabel.setForeground(AppTheme.TEXT_COLOR.brighter());
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        titlePanel.add(Box.createVerticalStrut(20));
        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitleLabel);
        headerPanel.add(logoPanel, BorderLayout.WEST);
        headerPanel.add(titlePanel, BorderLayout.CENTER);

        return headerPanel;
    }

    private JPanel createSideNavPanel() {
        JPanel sidePanel = new JPanel(new BorderLayout());
        sidePanel.setPreferredSize(new Dimension(200, 0));
        sidePanel.setBackground(AppTheme.PRIMARY_COLOR.darker());
        sidePanel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Color.BLACK.brighter()));

        // Panel for top items (Account, Courses)
        JPanel topItemsPanel = new JPanel();
        topItemsPanel.setLayout(new BoxLayout(topItemsPanel, BoxLayout.Y_AXIS));
        topItemsPanel.setOpaque(false);
        topItemsPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        topItemsPanel.add(createSideNavButton("Account", "/photo/student.png", this::showAccount));
        topItemsPanel.add(Box.createVerticalStrut(10));
        topItemsPanel.add(createSideNavButton("Current Courses", "/photo/list.png", this::showCourses));

        // Panel for bottom item (Exit)
        JPanel bottomItemsPanel = new JPanel(new BorderLayout());
        bottomItemsPanel.setOpaque(false);
        bottomItemsPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        bottomItemsPanel.add(createSideNavButton("Exit", "/photo/log-out.png", this::exitApplication), BorderLayout.SOUTH);

        sidePanel.add(topItemsPanel, BorderLayout.NORTH);
        sidePanel.add(bottomItemsPanel, BorderLayout.SOUTH);

        return sidePanel;
    }

    private JPanel createSideNavButton(String text, String iconPath, Runnable action) {
        JPanel navButton = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        navButton.setBackground(AppTheme.PRIMARY_COLOR.darker());
        navButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50)); // Constrain height
        navButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        Icon icon = UIUtils.loadScaledIcon(iconPath, 24, 24);
        JLabel iconLabel = new JLabel(icon);

        JLabel textLabel = new JLabel(text);
        textLabel.setFont(new Font("Arial", Font.BOLD, 16));
        textLabel.setForeground(Color.WHITE);

        navButton.add(iconLabel);
        navButton.add(textLabel);

        navButton.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { action.run(); }
            public void mouseEntered(MouseEvent e) { navButton.setBackground(AppTheme.PRIMARY_COLOR); }
            public void mouseExited(MouseEvent e) { navButton.setBackground(AppTheme.PRIMARY_COLOR.darker()); }
        });

        return navButton;
    }

    private JPanel createMainPanel() {
        JPanel mainPanel = new JPanel();
        mainPanel.setOpaque(false);
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);

        // First row of buttons
        gbc.gridx = 0;
        gbc.gridy = 0;
        mainPanel.add(createDashboardButton("See Information", "/photo/search.png", this::showInformation), gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        mainPanel.add(createDashboardButton("Add Student", "/photo/student.png", this::addStudent), gbc); 

        gbc.gridx = 2;
        gbc.gridy = 0;
        mainPanel.add(createDashboardButton("About Us", "/photo/about.png", this::showAboutUs), gbc);

        return mainPanel;
    }
    
    private JPanel createDashboardButton(String text, String iconPath, Runnable action) {
        JPanel buttonPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                // A cleaner painting approach for a smoother look
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // Use the panel's current background color, which changes on hover
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25); // Increased radius for a softer corner
                g2.dispose();
                // Let the superclass paint the text and icon on top
                super.paintComponent(g);
            }
        };

        buttonPanel.setLayout(new BorderLayout());
        buttonPanel.setBackground(AppTheme.PRIMARY_COLOR);
        buttonPanel.setPreferredSize(new Dimension(180, 120));
        buttonPanel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        buttonPanel.setOpaque(false); // Important for custom painting

        Icon icon = UIUtils.loadScaledIcon(iconPath, 36, 36);
        JLabel iconLabel = new JLabel(icon, SwingConstants.CENTER);
        if (icon == null) {
            iconLabel.setText("?"); // Fallback if icon not found
            iconLabel.setFont(new Font("Arial", Font.BOLD, 36));
        }
        iconLabel.setForeground(AppTheme.TEXT_COLOR);

        JLabel textLabel = new JLabel(text, SwingConstants.CENTER);
        textLabel.setFont(new Font("Arial", Font.BOLD, 14));
        textLabel.setForeground(AppTheme.TEXT_COLOR);

        buttonPanel.add(iconLabel, BorderLayout.CENTER);
        buttonPanel.add(textLabel, BorderLayout.SOUTH);

        buttonPanel.addMouseListener(new MouseAdapter() {
            Color originalColor = AppTheme.PRIMARY_COLOR;
            @Override
            public void mouseEntered(MouseEvent e) {
                buttonPanel.setBackground(AppTheme.PRIMARY_COLOR.darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                buttonPanel.setBackground(originalColor);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                action.run();
            }
        });

        return buttonPanel;
    }

    private void loadLogo() {
        Icon logoIcon = UIUtils.loadScaledIcon("/photo/AICSlogo.png", 80, 80);
        if (logoIcon != null) {
            logoLabel.setIcon(logoIcon);
            logoLabel.setText("");
        } else {
            // Fallback if logo is not found
            logoLabel.setText("AICS");
            logoLabel.setFont(new Font("Arial", Font.BOLD, 16));
            logoLabel.setForeground(AppTheme.TEXT_COLOR);
            logoLabel.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(AppTheme.TEXT_COLOR, 2),
                    BorderFactory.createEmptyBorder(10, 15, 10, 15)
            ));
            logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
            logoLabel.setVerticalAlignment(SwingConstants.CENTER);
            logoLabel.setPreferredSize(new Dimension(80, 80));
        }
    }

    // Dashboard button actions
    private void showInformation() {
        // If the window doesn't exist or has been closed, create a new one.
        if (studentListInstance == null || !studentListInstance.isDisplayable()) {
            studentListInstance = new StudentList();
        }
        studentListInstance.setVisible(true);
        studentListInstance.toFront(); // Bring the window to the front
        setVisible(false); // Hide the dashboard
    }


    private void addStudent() {
        // Create a callback that refreshes the student list if it's open
        Runnable onAddSuccess = () -> {
            if (studentListInstance != null && studentListInstance.isDisplayable()) {
                studentListInstance.refreshTableData();
            }
        };
        StudentProfile profile = new StudentProfile(onAddSuccess);
        profile.setTitle("Add New Student");
        profile.setVisible(true);
        setVisible(false); // Hide the dashboard
    }

    private void showAboutUs() {
        AboutUsPanel aboutPanel = new AboutUsPanel();
        aboutPanel.setVisible(true);
        setVisible(false); // Hide the dashboard
    }

    // --- Placeholder actions for new side-nav buttons ---
    private void showAccount() {
        JOptionPane.showMessageDialog(this, "Account feature coming soon!", "Info", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showCourses() {
        JOptionPane.showMessageDialog(this, "Current Courses feature coming soon!", "Info", JOptionPane.INFORMATION_MESSAGE);
    }

    private void exitApplication() {
        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to exit the application?",
                "Exit Confirmation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> Dashboard.getInstance().setVisible(true));
    }
}