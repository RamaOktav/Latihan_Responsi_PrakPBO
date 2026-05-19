/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;
import controller.KendaraanController;
import model.Kendaraan;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 *
 * @author rrama
 */
public class KendaraanPage extends JFrame {
    
    private String username;
    private KendaraanController controller;

    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtCari;

    public KendaraanPage(String username) {
        this.username = username;
        this.controller = new KendaraanController();
        initComponents();
        loadData();
    }

    private void initComponents() {
        setTitle("Kelola Data Kendaraan");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // ===== TOP PANEL =====
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);

        JLabel lblTitle = new JLabel("Tabel Data Kendaraan");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setForeground(new Color(33, 37, 41));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        searchPanel.setBackground(Color.WHITE);
        JLabel lblCari = new JLabel("Cari:");
        lblCari.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtCari = new JTextField(16);
        txtCari.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JButton btnCari = createButton("Cari Data", new Color(13, 110, 253));
        btnCari.addActionListener(e -> doSearch());
        txtCari.addActionListener(e -> doSearch());

        searchPanel.add(lblCari);
        searchPanel.add(txtCari);
        searchPanel.add(btnCari);

        topPanel.add(lblTitle, BorderLayout.WEST);
        topPanel.add(searchPanel, BorderLayout.EAST);

        // ===== TABLE =====
        String[] columns = {"ID", "Plat Nomor", "Jenis", "Merk"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(26);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(248, 249, 250));
        table.setSelectionBackground(new Color(207, 226, 255));
        table.setGridColor(new Color(222, 226, 230));
        table.getColumnModel().getColumn(0).setPreferredWidth(40);
        table.getColumnModel().getColumn(1).setPreferredWidth(130);
        table.getColumnModel().getColumn(2).setPreferredWidth(130);
        table.getColumnModel().getColumn(3).setPreferredWidth(130);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(222, 226, 230)));

        // ===== BOTTOM BUTTONS =====
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnPanel.setBackground(Color.WHITE);

        JButton btnTambah = createButton("Tambah", new Color(25, 135, 84));
        JButton btnEdit = createButton("Edit", new Color(255, 193, 7));
        JButton btnHapus = createButton("Hapus", new Color(220, 53, 69));
        JButton btnKembali = createButton("Kembali ke Menu", new Color(108, 117, 125));

        btnEdit.setForeground(Color.BLACK);

        btnTambah.addActionListener(e -> showFormDialog(null));
        btnEdit.addActionListener(e -> doEdit());
        btnHapus.addActionListener(e -> doHapus());
        btnKembali.addActionListener(e -> {
            dispose();
            new MenuPage(username);
        });

        btnPanel.add(btnTambah);
        btnPanel.add(btnEdit);
        btnPanel.add(btnHapus);
        btnPanel.add(btnKembali);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(btnPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private void loadData() {
        populateTable(controller.getAllKendaraan());
    }

    private void doSearch() {
        String keyword = txtCari.getText().trim();
        if (keyword.isEmpty()) {
            loadData();
        } else {
            populateTable(controller.searchKendaraan(keyword));
        }
    }

    private void populateTable(List<Kendaraan> list) {
        tableModel.setRowCount(0);
        for (Kendaraan k : list) {
            tableModel.addRow(new Object[]{k.getId(), k.getNoPlat(), k.getJenis(), k.getMerk()});
        }
    }

    private void showFormDialog(Kendaraan existing) {
        JDialog dialog = new JDialog(this, existing == null ? "Tambah Kendaraan" : "Edit Kendaraan", true);
        dialog.setSize(380, 280);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new EmptyBorder(20, 25, 10, 25));
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 0, 5, 0);
        gbc.weightx = 1;

        JTextField txtPlat = new JTextField(existing != null ? existing.getNoPlat(): "");
        String[] jenisOptions = {"Truk", "Pickup", "Van"};
        JComboBox<String> cmbJenis = new JComboBox<>(jenisOptions);
        if (existing != null) cmbJenis.setSelectedItem(existing.getJenis());
        JTextField txtMerk = new JTextField(existing != null ? existing.getMerk() : "");

        addFormRow(formPanel, gbc, 0, "Plat Nomor:", txtPlat);
        addFormRow(formPanel, gbc, 2, "Jenis Kendaraan:", cmbJenis);
        addFormRow(formPanel, gbc, 4, "Merk:", txtMerk);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnPanel.setBackground(Color.WHITE);
        JButton btnSimpan = createButton("Simpan", new Color(13, 110, 253));
        JButton btnBatal = createButton("Batal", new Color(108, 117, 125));

        btnBatal.addActionListener(e -> dialog.dispose());
        btnSimpan.addActionListener(e -> {
            String plat = txtPlat.getText().trim();
            String jenis = (String) cmbJenis.getSelectedItem();
            String merk = txtMerk.getText().trim();

            if (plat.isEmpty() || merk.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Semua field wajib diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
                return;
            }

            boolean success;
            if (existing == null) {
                success = controller.tambahKendaraan(new Kendaraan(plat, jenis, merk));
            } else {
                existing.setNoPlat(plat);
                existing.setJenis(jenis);
                existing.setMerk(merk);
                success = controller.editKendaraan(existing);
            }

            if (success) {
                JOptionPane.showMessageDialog(dialog, "Data berhasil disimpan!");
                dialog.dispose();
                loadData();
            } else {
                JOptionPane.showMessageDialog(dialog, "Gagal menyimpan data!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnPanel.add(btnSimpan);
        btnPanel.add(btnBatal);
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        dialog.getContentPane().setBackground(Color.WHITE);
        dialog.setVisible(true);
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, int row, String label, JComponent field) {
        gbc.gridy = row;
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(lbl, gbc);
        gbc.gridy = row + 1;
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        if (field instanceof JTextField) {
            ((JTextField) field).setPreferredSize(new Dimension(0, 30));
        }
        panel.add(field, gbc);
    }

    private void doEdit() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin diedit!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        String plat = (String) tableModel.getValueAt(row, 1);
        String jenis = (String) tableModel.getValueAt(row, 2);
        String merk = (String) tableModel.getValueAt(row, 3);
        showFormDialog(new Kendaraan(id, plat, jenis, merk));
    }

    private void doHapus() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        String plat = (String) tableModel.getValueAt(row, 1);
        int confirm = JOptionPane.showConfirmDialog(this,
            "Hapus kendaraan dengan plat " + plat + "?", "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            if (controller.hapusKendaraan(id)) {
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private JButton createButton(String text, Color color) {
    JButton btn = new JButton(text);
    btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
    btn.setBackground(color);
    btn.setForeground(Color.WHITE);
    
    // Tambahkan 3 baris ini untuk fix warna di Windows
    btn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
    btn.setOpaque(true);
    btn.setBorderPainted(false);
    
    btn.setFocusPainted(false);
    btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    btn.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
    return btn;
}
}
