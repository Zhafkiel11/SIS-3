package scr;

import java.awt.*;
import java.io.*;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.TitledBorder;
import javax.swing.filechooser.FileNameExtensionFilter;

public class StudentProfile extends JFrame {
    protected JTextField txtID, txtFirst, txtMiddle, txtLast, txtAge, txtBirthday, txtContact, txtAddress;
    protected JTextField txtParent, txtParentContact, txtReligion, txtLastSchool;
    protected JComboBox<String> cmbCourse, cmbStatus, cmbSex;
    protected JLabel photoLabel;

    // Define theme colors for this specific form
    private static final Color FORM_BACKGROUND = new Color(240, 248, 255); // AliceBlue
    private static final Color FORM_TEXT_COLOR = new Color(40, 70, 110); // Dark Blue

    protected static final String DB_FILE = System.getProperty("user.home") + File.separator + "student_db.txt";
    protected String selectedImagePath = ""; // Initialize to empty string
    protected Runnable onAddCallback;

    public StudentProfile(Runnable onAddCallback) {
        setTitle("Student Profile");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(800, 800);
        this.onAddCallback = onAddCallback;
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        ImageIcon addIcon = UIUtils.loadScaledIcon("/photo/add.png", 32, 32);
        if (addIcon != null) {
            setIconImage(addIcon.getImage());
        }

        getContentPane().setBackground(FORM_BACKGROUND);

        // --- Top Panel ---
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(FORM_BACKGROUND);
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        JLabel titleLabel = new JLabel("Student Information", SwingConstants.LEFT);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(FORM_TEXT_COLOR);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 0));
        topPanel.add(titleLabel, BorderLayout.WEST);

        photoLabel = new JLabel();
        photoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        createAddPhotoBtn();
        topPanel.add(photoLabel, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // --- Form Panel ---
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(FORM_BACKGROUND);
        formPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 10, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --- Student ID and Name --- //
        // Set weights for columns. Column 1 (fields) should expand.
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.1; // Give a small weight to the label column
        formPanel.add(createLabel("STUDENT ID"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.9; // Give most of the weight to the input field column
        txtID = createTextField("ex. 123456");
        formPanel.add(txtID, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(createLabel("Full Name"), gbc);

        JPanel namePanel = new JPanel(new GridLayout(1, 3, 10, 0));
        namePanel.setBackground(FORM_BACKGROUND);
        txtFirst = createTextField("First");
        txtMiddle = createTextField("Middle");
        txtLast = createTextField("Last");
        namePanel.add(txtFirst);
        namePanel.add(txtMiddle);
        namePanel.add(txtLast);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        formPanel.add(namePanel, gbc);
        gbc.gridwidth = 1;

        // --- Personal Information ---
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2; // Span both columns
        gbc.weightx = 1.0; // The panel should take up the full width
        formPanel.add(createTitledPanel("Personal Information", createPersonalInfoPanel()), gbc);

        // --- Academic Information ---
        gbc.gridy = 3;
        formPanel.add(createTitledPanel("Academic Information", createAcademicInfoPanel()), gbc);

        // --- Parent/Guardian Information ---
        gbc.gridy = 4;
        formPanel.add(createTitledPanel("Parent/Guardian Information", createParentInfoPanel()), gbc);
        gbc.gridwidth = 1; // Reset gridwidth

        // --- Button Panel ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        buttonPanel.setBackground(FORM_BACKGROUND);

        JButton btnAdd = UIUtils.createStyledButton("Add Student", AppTheme.PRIMARY_COLOR);
        JButton btnClear = UIUtils.createStyledButton("Clear", new Color(108, 122, 137));
        JButton btnClose = UIUtils.createStyledButton("Close", AppTheme.DANGER_COLOR);

        btnAdd.addActionListener(e -> addStudent());
        btnClear.addActionListener(e -> clearFields());
        btnClose.addActionListener(e -> {
            // Before closing, trigger the refresh callback if it exists.
            // This ensures the student list updates if any students were added.
            if (onAddCallback != null) {
                onAddCallback.run();
            }
            Dashboard dashboard = Dashboard.getInstance();
            dashboard.setVisible(true);
            setVisible(false);
        });

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnClose);

        JScrollPane scrollForm = new JScrollPane(formPanel);
        scrollForm.getViewport().setBackground(FORM_BACKGROUND);
        scrollForm.setBorder(null);
        add(scrollForm, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private JPanel createPersonalInfoPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(FORM_BACKGROUND);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.1;
        panel.add(createLabel("Age"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.4;
        txtAge = createTextField("");
        panel.add(txtAge, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0.1;
        panel.add(createLabel("Sex"), gbc);
        gbc.gridx = 3;
        gbc.weightx = 0.4;
        cmbSex = new JComboBox<>(new String[]{"MALE", "FEMALE", "OTHER"});
        cmbSex.setBackground(FORM_BACKGROUND);
        panel.add(cmbSex, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.1;
        panel.add(createLabel("Birthday"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.4;
        txtBirthday = createTextField("YYYY-MM-DD");
        panel.add(txtBirthday, gbc);

        gbc.gridx = 2;
        panel.add(createLabel("Contact Number"), gbc);
        gbc.gridx = 3;
        txtContact = createTextField("");
        panel.add(txtContact, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.1;
        panel.add(createLabel("Religion"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.4;
        txtReligion = createTextField("");
        panel.add(txtReligion, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0.1;
        panel.add(createLabel("Address"), gbc);
        gbc.gridx = 3;
        gbc.weightx = 0.4;
        txtAddress = createTextField("");
        panel.add(txtAddress, gbc);

        return panel;
    }

    private JPanel createAcademicInfoPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(FORM_BACKGROUND);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.1;
        panel.add(createLabel("Course"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.4;
        cmbCourse = new JComboBox<>(new String[]{"COMPUTER ENGINEERING", "COMPUTER SCIENCE", "ENTREPRENEUR"});
        cmbCourse.setBackground(FORM_BACKGROUND);
        panel.add(cmbCourse, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0.1;
        panel.add(createLabel("Enrollment Status"), gbc);
        gbc.gridx = 3;
        gbc.weightx = 0.4;
        cmbStatus = new JComboBox<>(new String[]{"ENROLLED", "NOT ENROLLED"});
        cmbStatus.setBackground(FORM_BACKGROUND);
        panel.add(cmbStatus, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.1;
        panel.add(createLabel("Last School Year"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.4;
        txtLastSchool = createTextField("");
        panel.add(txtLastSchool, gbc);

        return panel;
    }

    private JPanel createParentInfoPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(FORM_BACKGROUND);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.1;
        panel.add(createLabel("Name of Parent"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.4;
        txtParent = createTextField("");
        panel.add(txtParent, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0.1;
        panel.add(createLabel("Contact No. of Parent"), gbc);
        gbc.gridx = 3;
        gbc.weightx = 0.4;
        txtParentContact = createTextField("");
        panel.add(txtParentContact, gbc);

        return panel;
    }

    private JPanel createTitledPanel(String title, JPanel content) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(FORM_BACKGROUND);
        TitledBorder border = BorderFactory.createTitledBorder(new SmoothLineBorder(AppTheme.BORDER_COLOR, 2), title);
        border.setTitleFont(new Font("Arial", Font.BOLD, 16));
        border.setTitleColor(FORM_TEXT_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0), border));
        panel.add(content, BorderLayout.CENTER);
        return panel;
    }

    private JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(FORM_TEXT_COLOR);
        lbl.setFont(new Font("Arial", Font.BOLD, 14));
        return lbl;
    }

    private JTextField createTextField(String placeholder) {
        JTextField txtField = new JTextField(15);
        txtField.setUI(new javax.swing.plaf.basic.BasicTextFieldUI());
        txtField.setBorder(new RoundedBorder(10));
        txtField.setText(placeholder);
        txtField.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (txtField.getText().equals(placeholder)) {
                    txtField.setText("");
                }
            }
            @Override
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (txtField.getText().isEmpty()) {
                    txtField.setText(placeholder);
                }
            }
        });
        return txtField;
    }

    protected void createAddPhotoBtn() {
        photoLabel.setText("ADD PHOTO");
        photoLabel.setFont(new Font("Arial", Font.BOLD, 14));
        photoLabel.setForeground(FORM_TEXT_COLOR);
        photoLabel.setPreferredSize(new Dimension(150, 150));
        photoLabel.setBorder(new RoundedBorder(10));
        photoLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        photoLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                chooseImage();
            }
        });
    }

    protected void chooseImage() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("Images", "jpg", "jpeg", "png", "gif"));
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            selectedImagePath = selectedFile.getAbsolutePath();
            displaySelectedImage();
        }
    }

    protected void displaySelectedImage() {
        if (selectedImagePath != null && !selectedImagePath.isEmpty() && new File(selectedImagePath).exists()) {
            ImageIcon imageIcon = new ImageIcon(new ImageIcon(selectedImagePath).getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH));
            photoLabel.setIcon(imageIcon);
            photoLabel.setText(null);
        } else {
            photoLabel.setIcon(null);
            photoLabel.setText("ADD PHOTO");
        }
    }

    protected void addStudent() {
        if (validateInput()) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(DB_FILE, true))) {
                String birthday = txtBirthday.getText().trim();
                if (birthday.equals("YYYY-MM-DD")) {
                    birthday = "";
                }
                bw.write(String.join(",",
                    txtID.getText().trim().toUpperCase(),
                    txtFirst.getText().trim().toUpperCase(),
                    txtMiddle.getText().trim().toUpperCase(),
                    txtLast.getText().trim().toUpperCase(),
                    txtAge.getText().trim(),
                    birthday,
                    cmbSex.getSelectedItem().toString(),
                    txtContact.getText().trim(),
                    cmbCourse.getSelectedItem().toString(),
                    cmbStatus.getSelectedItem().toString(),
                    txtParent.getText().trim(),
                    txtParentContact.getText().trim(),
                    txtReligion.getText().trim(),
                    txtLastSchool.getText().trim(),
                    txtAddress.getText().trim(),
                    selectedImagePath.trim()
                ));
                bw.newLine();
            JOptionPane.showMessageDialog(this, "Student added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

            if (onAddCallback != null) {
                onAddCallback.run();
            }
            clearFields();
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error saving student: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    protected boolean validateInput() {
        String id = txtID.getText().trim();
        String firstName = txtFirst.getText().trim();
        String lastName = txtLast.getText().trim();
        String age = txtAge.getText().trim();
        String birthday = txtBirthday.getText().trim();
        String contact = txtContact.getText().trim();
        String parentContact = txtParentContact.getText().trim();

        if (!id.matches("\\d{6}")) {
            JOptionPane.showMessageDialog(this, "Student ID must be exactly 6 digits.", "Invalid ID", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (isIdDuplicate(id)) {
            JOptionPane.showMessageDialog(this, "A student with ID " + id + " already exists.", "Duplicate ID", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        if (firstName.isEmpty() || lastName.isEmpty() || firstName.equals("First") || lastName.equals("Last")) {
            JOptionPane.showMessageDialog(this, "First Name and Last Name cannot be empty.", "Required Fields", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        if (!age.isEmpty() && !age.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Age must be a valid number.", "Invalid Age", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (!contact.isEmpty() && !contact.matches("^\\d{1,11}$")) {
            JOptionPane.showMessageDialog(this, "Contact Number must contain only digits.", "Invalid Contact", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (!parentContact.isEmpty() && !parentContact.matches("^\\d{1,11}$")) {
            JOptionPane.showMessageDialog(this, "Parent Contact Number must contain only digits.", "Invalid Contact", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        if (!birthday.isEmpty() && !birthday.equals("YYYY-MM-DD") && !birthday.matches("^\\d{4}-\\d{2}-\\d{2}$")) {
            JOptionPane.showMessageDialog(this, "Birthday format must be YYYY-MM-DD.", "Invalid Date Format", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        return true;
    }

    protected boolean isIdDuplicate(String id) {
        try (BufferedReader reader = new BufferedReader(new FileReader(DB_FILE))) {
            return reader.lines().anyMatch(line -> line.startsWith(id + ","));
        } catch (IOException e) {
            return false; 
        }
    }

    protected void clearFields() {
        txtID.setText("");
        txtFirst.setText("First");
        txtMiddle.setText("Middle");
        txtLast.setText("Last");
        txtAge.setText("");
        txtBirthday.setText("YYYY-MM-DD");
        txtContact.setText("");
        txtAddress.setText("");
        txtParent.setText("");
        txtParentContact.setText("");
        txtReligion.setText("");
        txtLastSchool.setText("");
        cmbSex.setSelectedIndex(0);
        cmbCourse.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
        selectedImagePath = "";
        displaySelectedImage();
        txtID.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentProfile(null).setVisible(true));
    }
}