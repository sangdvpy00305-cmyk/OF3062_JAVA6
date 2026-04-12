package lab5.java6.lab5.client;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lab5.java6.lab5.entity.Student;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.Map;

public class StudentCrudFrame extends JFrame {
    private final String host = "http://localhost:8080/firebase";
    private final ObjectMapper mapper = new ObjectMapper();

    private final JTextField txtId = new JTextField();
    private final JTextField txtName = new JTextField();
    private final JTextField txtMark = new JTextField();
    private final JComboBox<String> cboGender = new JComboBox<>(new String[]{"Nam", "Nữ"});
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new Object[]{"Key", "Mã", "Tên", "Điểm", "Giới tính"}, 0
    );
    private final JTable table = new JTable(tableModel);

    public StudentCrudFrame() {
        setTitle("Lab5 - CRUD Sinh viên");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        initUi();
        loadStudents();
    }

    private void initUi() {
        var form = new JPanel(new GridLayout(4, 2, 8, 8));
        form.add(new JLabel("Mã sinh viên"));
        form.add(txtId);
        form.add(new JLabel("Họ tên"));
        form.add(txtName);
        form.add(new JLabel("Điểm"));
        form.add(txtMark);
        form.add(new JLabel("Giới tính"));
        form.add(cboGender);

        var action = new JPanel();
        var btnCreate = new JButton("Create");
        var btnUpdate = new JButton("Update");
        var btnDelete = new JButton("Delete");
        var btnReset = new JButton("Reset");
        action.add(btnCreate);
        action.add(btnUpdate);
        action.add(btnDelete);
        action.add(btnReset);

        var north = new JPanel(new BorderLayout(8, 8));
        north.add(form, BorderLayout.CENTER);
        north.add(action, BorderLayout.SOUTH);
        add(north, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    fillFormBySelectedRow();
                }
            }
        });

        btnCreate.addActionListener(e -> createStudent());
        btnUpdate.addActionListener(e -> updateStudent());
        btnDelete.addActionListener(e -> deleteStudent());
        btnReset.addActionListener(e -> clearForm());
    }

    private void loadStudents() {
        try {
            var connection = HttpClient.openConnection("GET", host + "/students.json");
            var response = HttpClient.readData(connection);
            Map<String, Student> studentMap = mapper.readValue(response, new TypeReference<>() {
            });
            tableModel.setRowCount(0);
            if (studentMap != null) {
                for (var entry : studentMap.entrySet()) {
                    var key = entry.getKey();
                    var student = entry.getValue();
                    tableModel.addRow(new Object[]{
                            key,
                            student.getId(),
                            student.getName(),
                            student.getMark(),
                            student.isGender() ? "Nam" : "Nữ"
                    });
                }
            }
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void fillFormBySelectedRow() {
        int row = table.getSelectedRow();
        if (row < 0) {
            return;
        }
        txtId.setText(String.valueOf(tableModel.getValueAt(row, 1)));
        txtName.setText(String.valueOf(tableModel.getValueAt(row, 2)));
        txtMark.setText(String.valueOf(tableModel.getValueAt(row, 3)));
        cboGender.setSelectedItem(tableModel.getValueAt(row, 4));
    }

    private Student readForm() {
        var id = txtId.getText().trim();
        var name = txtName.getText().trim();
        var mark = Double.parseDouble(txtMark.getText().trim());
        var gender = "Nam".equals(cboGender.getSelectedItem());
        return new Student(id, name, mark, gender);
    }

    private void createStudent() {
        try {
            var student = readForm();
            var data = mapper.writeValueAsBytes(student);
            var connection = HttpClient.openConnection("POST", host + "/students.json");
            HttpClient.writeData(connection, data);
            clearForm();
            loadStudents();
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void updateStudent() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Hãy chọn sinh viên trong bảng để cập nhật");
            return;
        }
        try {
            var key = String.valueOf(tableModel.getValueAt(row, 0));
            var student = readForm();
            var data = mapper.writeValueAsBytes(student);
            var connection = HttpClient.openConnection("PUT", host + "/students/" + key + ".json");
            HttpClient.writeData(connection, data);
            loadStudents();
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void deleteStudent() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Hãy chọn sinh viên trong bảng để xóa");
            return;
        }
        try {
            var key = String.valueOf(tableModel.getValueAt(row, 0));
            var connection = HttpClient.openConnection("DELETE", host + "/students/" + key + ".json");
            HttpClient.readData(connection);
            clearForm();
            loadStudents();
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void clearForm() {
        txtId.setText("");
        txtName.setText("");
        txtMark.setText("");
        cboGender.setSelectedIndex(0);
    }

    private void showError(Exception ex) {
        var message = ex.getMessage();
        if (message == null || message.isBlank()) {
            message = ex.getClass().getSimpleName();
        }
        JOptionPane.showMessageDialog(this, message, "Lỗi", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentCrudFrame().setVisible(true));
    }
}
