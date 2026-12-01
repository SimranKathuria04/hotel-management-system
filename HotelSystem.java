import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class HotelSystem extends JFrame {

    // 1. Database Address & Login Details
    private static final String URL = "jdbc:mysql://localhost:3306/simple_hotel";
    private static final String USER = "root";
    private static final String PASSWORD = "YOUR_MYSQL_PASSWORD"; // <-- CHANGE THIS!

    // 2. Front Desk Screen Elements (Swing Components)
    private JTextField txtId, txtName, txtRoom, txtPhone;
    private JTable table;
    private DefaultTableModel tableModel;

    public HotelSystem() {
        setTitle("Simple Hotel Management System (CRUD)");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // --- TOP PANEL: Input Boxes ---
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Guest Details"));

        formPanel.add(new JLabel("Booking ID (Only for Update/Delete):"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Guest Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Room Number:"));
        txtRoom = new JTextField();
        formPanel.add(txtRoom);

        formPanel.add(new JLabel("Phone Number:"));
        txtPhone = new JTextField();
        formPanel.add(txtPhone);

        add(formPanel, BorderLayout.NORTH);

        // --- CENTER PANEL: Table to Display Bookings (READ) ---
        tableModel = new DefaultTableModel(new String[]{"ID", "Guest Name", "Room No", "Phone"}, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // --- BOTTOM PANEL: Action Buttons ---
        JPanel btnPanel = new JPanel(new FlowLayout());
        JButton btnAdd = new JButton("Book Room (Create)");
        JButton btnView = new JButton("Refresh List (Read)");
        JButton btnUpdate = new JButton("Change Room (Update)");
        JButton btnDelete = new JButton("Check Out (Delete)");

        btnPanel.add(btnAdd);
        btnPanel.add(btnView);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        add(btnPanel, BorderLayout.SOUTH);

        // --- BUTTON ACTIONS ---
        btnAdd.addActionListener(e -> createBooking());
        btnView.addActionListener(e -> readBookings());
        btnUpdate.addActionListener(e -> updateBooking());
        btnDelete.addActionListener(e -> deleteBooking());

        // Load existing guests as soon as the window opens
        readBookings();
    }

    // Helper method to call the JDBC Messenger
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // 1. CREATE: Add a new booking
    private void createBooking() {
        String sql = "INSERT INTO bookings (guest_name, room_number, phone) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, txtName.getText());
            stmt.setInt(2, Integer.parseInt(txtRoom.getText()));
            stmt.setString(3, txtPhone.getText());

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Room Booked Successfully!");
            clearFields();
            readBookings(); // Refresh the table
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    // 2. READ: Fetch all bookings and show them in the table
    private void readBookings() {
        tableModel.setRowCount(0); // Clear old rows from screen
        String sql = "SELECT * FROM bookings";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                tableModel.addRow(new Object[]{
                    rs.getInt("booking_id"),
                    rs.getString("guest_name"),
                    rs.getInt("room_number"),
                    rs.getString("phone")
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Database Connection Failed: " + ex.getMessage());
        }
    }

    // 3. UPDATE: Change a room number using Booking ID
    private void updateBooking() {
        String sql = "UPDATE bookings SET room_number = ? WHERE booking_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, Integer.parseInt(txtRoom.getText()));
            stmt.setInt(2, Integer.parseInt(txtId.getText()));

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Room Updated!");
                clearFields();
                readBookings();
            } else {
                JOptionPane.showMessageDialog(this, "Booking ID not found.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    // 4. DELETE: Remove a guest record using Booking ID
    private void deleteBooking() {
        String sql = "DELETE FROM bookings WHERE booking_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, Integer.parseInt(txtId.getText()));

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Guest Checked Out (Deleted)!");
                clearFields();
                readBookings();
            } else {
                JOptionPane.showMessageDialog(this, "Booking ID not found.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtRoom.setText("");
        txtPhone.setText("");
    }

    public static void main(String[] args) {
        // Start the Swing Window
        SwingUtilities.invokeLater(() -> new HotelSystem().setVisible(true));
    }
}