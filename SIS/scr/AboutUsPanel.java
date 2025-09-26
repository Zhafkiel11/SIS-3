package scr;

import java.awt.*;
import javax.swing.*;

public class AboutUsPanel extends JFrame {

    public AboutUsPanel() {
        setTitle("About Us");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Load icon
        ImageIcon aboutIcon = UIUtils.loadScaledIcon("/photo/about.png", 32, 32);
        if (aboutIcon != null) {
            setIconImage(aboutIcon.getImage());
        }

        getContentPane().setBackground(AppTheme.BACKGROUND_COLOR);

        // Header
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        headerPanel.setBackground(AppTheme.PRIMARY_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel iconLabel = new JLabel(aboutIcon);
        JLabel titleLabel = new JLabel("About the Developers", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(iconLabel);
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);

        // Content Panel
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setBackground(AppTheme.BACKGROUND_COLOR);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        // Add some placeholder content
        addInfoRow(contentPanel, gbc, 0, "Project:", "Student Information System (SIS)");
        addInfoRow(contentPanel, gbc, 1, "Version:", "1.0.0");
        addInfoRow(contentPanel, gbc, 2, "Lead Developer:", "Hangdaan Ashley");
        addInfoRow(contentPanel, gbc, 3, "UI/UX Designer:", "Esguerra John Rafael");
        addInfoRow(contentPanel, gbc, 4, "Other Member: ", "Perez Roy Quintin ");
        addInfoRow(contentPanel, gbc, 5, "", "Regalado Reymark");
        addInfoRow(contentPanel, gbc, 6, "Contact Email:", "contact@sisproject.com");
        addInfoRow(contentPanel, gbc, 7, "Website:", "www.sisproject.com");

        add(contentPanel, BorderLayout.CENTER);

        // Footer with a close button
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footerPanel.setBackground(AppTheme.BACKGROUND_COLOR);
        
        // Create a custom rounded button using a JPanel
        JPanel closeButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        closeButtonPanel.setBackground(AppTheme.PRIMARY_COLOR); // Steel Blue
        closeButtonPanel.setOpaque(false);
        closeButtonPanel.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        closeButtonPanel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel closeButtonLabel = new JLabel("Close");
        closeButtonLabel.setFont(new Font("Arial", Font.BOLD, 14));
        closeButtonLabel.setForeground(Color.WHITE);
        closeButtonPanel.add(closeButtonLabel);

        closeButtonPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Dashboard.getInstance().setVisible(true);
                setVisible(false); // Hide this window
            }
        });

        footerPanel.add(closeButtonPanel);
        add(footerPanel, BorderLayout.SOUTH);
    }

    private void addInfoRow(JPanel panel, GridBagConstraints gbc, int row, String label, String value) {
        gbc.gridx = 0;
        gbc.gridy = row;
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(lbl, gbc);

        gbc.gridx = 1;
        JLabel val = new JLabel(value);
        val.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(val, gbc);
    }
}