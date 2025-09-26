package scr;

import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class UpdateInfo extends StudentProfile {

    public UpdateInfo(ArrayList<String> studentData, Runnable onUpdateCallback) {
        // Call the parent constructor and pass the refresh callback up to it.
        super(onUpdateCallback);

        setTitle("Student Information Update Form");

        // Set window icon
        ImageIcon updateIcon = UIUtils.loadScaledIcon("/photo/updatestudent.png", 32, 32);
        if (updateIcon != null) {
            setIconImage(updateIcon.getImage());
        }

        // Modify the inherited components
        txtID.setEditable(false);
        txtID.setBackground(new Color(230, 230, 230));
        photoLabel.setText("EDIT PHOTO");

        // Replace the bottom button panel
        Component[] components = this.getContentPane().getComponents();
        for (Component component : components) {
            if (component instanceof JPanel && ((BorderLayout)this.getContentPane().getLayout()).getConstraints(component) == BorderLayout.SOUTH) {
                this.remove(component);
            }
        }
        add(createUpdateBottomPanel(), BorderLayout.SOUTH);

        populateForm(studentData);
    }
    
    private JPanel createUpdateBottomPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        buttonPanel.setBackground(AppTheme.BACKGROUND_COLOR);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        JButton btnUpdate = UIUtils.createStyledButton("Update Student", AppTheme.PRIMARY_COLOR);
        btnUpdate.addActionListener(e -> addStudent()); // Call the overridden addStudent method

        JButton btnCancel = UIUtils.createStyledButton("Cancel", new Color(108, 122, 137));
        btnCancel.addActionListener(e -> dispose());

        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnCancel);
        return buttonPanel;
    }
    
    private void populateForm(ArrayList<String> data) {
        // Helper to safely get data from the list, returning "" if the index is out of bounds.
        // This prevents crashes if a student record has missing fields.
        txtID.setText(data.size() > 0 ? data.get(0) : "");
        txtFirst.setText(data.size() > 1 ? data.get(1) : "");
        txtMiddle.setText(data.size() > 2 ? data.get(2) : "");
        txtLast.setText(data.size() > 3 ? data.get(3) : "");
        String age = data.size() > 4 ? data.get(4) : "";
        txtAge.setText(age.equals("0") ? "" : age); // Don't show "0" for age
        String birthday = data.size() > 5 ? data.get(5) : "";
        txtBirthday.setText(birthday.equals("YYYY-MM-DD") ? "" : birthday); // Handle placeholder

        selectComboBoxItemIgnoreCase(cmbSex, data.size() > 6 ? data.get(6) : null);
        txtContact.setText(data.size() > 7 ? data.get(7) : "");
        selectComboBoxItemIgnoreCase(cmbCourse, data.size() > 8 ? data.get(8) : null);

        selectComboBoxItemIgnoreCase(cmbStatus, data.size() > 9 ? data.get(9) : null);
        txtParent.setText(data.size() > 10 ? data.get(10) : "");
        txtParentContact.setText(data.size() > 11 ? data.get(11) : "");
        txtReligion.setText(data.size() > 12 ? data.get(12) : "");
        txtLastSchool.setText(data.size() > 13 ? data.get(13) : "");
        txtAddress.setText(data.size() > 14 ? data.get(14) : ""); // Correctly populate address

        selectedImagePath = (data.size() > 15) ? data.get(15) : ""; // Photo path is at index 15
        displaySelectedImage();
    }

    private void selectComboBoxItemIgnoreCase(JComboBox<String> comboBox, String valueToSelect) {
        if (valueToSelect == null) return;
        for (int i = 0; i < comboBox.getItemCount(); i++) {
            if (comboBox.getItemAt(i).equalsIgnoreCase(valueToSelect.trim())) {
                comboBox.setSelectedIndex(i);
                return;
            }
        }
    }

    // --- START: NEW HELPER METHOD FOR DATA CLEANUP ---
    /**
     * Safely converts an object to a trimmed string, returning an empty string if the object is null.
     * This prevents NullPointerExceptions and cleans up whitespace.
     */
    private String safeGet(Object input) {
        if (input == null) return "";
        return input.toString().trim();
    }
    // --- END: NEW HELPER METHOD ---
    
    // --- START: MODIFIED updateStudent METHOD ---
    @Override
    protected void addStudent() { // Rename to addStudent and override the parent method
        // First, validate the input fields before attempting to save.
        if (!validateInput()) {
            return; // Stop the update if validation fails.
        }

        String studentIdToUpdate = txtID.getText().trim();
        if (studentIdToUpdate.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Student ID is missing. Cannot update.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        List<String> fileContent = new ArrayList<>();
        boolean studentFound = false;

        // Read the entire file into memory
        try (BufferedReader reader = new BufferedReader(new FileReader(DB_FILE))) {
            String currentLine;
            while ((currentLine = reader.readLine()) != null) {
                String[] data = currentLine.split(",", -1);
                if (data.length > 0 && data[0].equals(studentIdToUpdate)) {
                    studentFound = true;
                    // This is the line to update, so we build the new line from the form fields
                    String updatedLine = String.join(",",
                            safeGet(txtID.getText()).toUpperCase(),
                            safeGet(txtFirst.getText()).toUpperCase(),
                            safeGet(txtMiddle.getText()).toUpperCase(),
                            safeGet(txtLast.getText()).toUpperCase(),
                            safeGet(txtAge.getText()),
                            safeGet(txtBirthday.getText()),
                            safeGet(cmbSex.getSelectedItem()).toUpperCase(),
                            safeGet(txtContact.getText()),
                            safeGet(cmbCourse.getSelectedItem()).toUpperCase(),
                            safeGet(cmbStatus.getSelectedItem()).toUpperCase(),
                            safeGet(txtParent.getText()).toUpperCase(),
                            safeGet(txtParentContact.getText()),
                            safeGet(txtReligion.getText()).toUpperCase(),
                            safeGet(txtLastSchool.getText()).toUpperCase(),
                            safeGet(txtAddress.getText()), // Add address to the updated line
                            selectedImagePath != null ? selectedImagePath.trim() : ""
                    );
                    fileContent.add(updatedLine);
                } else {
                    // This is not the line to update, so add it as is
                    fileContent.add(currentLine);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error reading database: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!studentFound) {
            JOptionPane.showMessageDialog(this, "Could not find student with ID " + studentIdToUpdate + " to update.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Write the modified content back to the file, overwriting it
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(DB_FILE, false))) {
            for (String line : fileContent) {
                bw.write(line);
                bw.newLine();
            }
            JOptionPane.showMessageDialog(this, "Student updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving updated student data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            // Use the callback from the parent class (StudentProfile)
            if (onAddCallback != null) {
                onAddCallback.run();
            }
            dispose();
        }
    }

    /**
     * Overrides the parent validation method. This version performs the same checks
     * but crucially SKIPS the duplicate ID check, as the ID is expected to exist
     * during an update operation.
     */
    @Override
    protected boolean isIdDuplicate(String id) {
        // For an update form, the ID is expected to exist, so we bypass the duplicate check
        // by always returning 'false' (i.e., "it's not a duplicate that would block saving").
        return false;
    }

}