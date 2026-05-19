/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 *
 * @author rrama
 */
public class MenuPage extends JFrame{
    
    private String username;
    
    public MenuPage (String username){
        this.username = username;
        initComponents();
    }
    private void initComponents() {
        setTitle("LogistikApp - Menu Utama");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 320);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 247, 250));
        mainPanel.setBorder(new EmptyBorder(30, 50, 30, 50));

        // Header
        JLabel lblWelcome = new JLabel("Selamat Datang, " + username + "!", SwingConstants.CENTER);
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblWelcome.setForeground(new Color(33, 37, 41));

        JLabel lblSub = new JLabel("Pilih menu kelola data:", SwingConstants.CENTER);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSub.setForeground(new Color(108, 117, 125));
        lblSub.setBorder(new EmptyBorder(6, 0, 20, 0));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(245, 247, 250));
        headerPanel.add(lblWelcome, BorderLayout.NORTH);
        headerPanel.add(lblSub, BorderLayout.SOUTH);

        // Buttons
        JPanel btnPanel = new JPanel(new GridLayout(3, 1, 0, 12));
        btnPanel.setBackground(new Color(245, 247, 250));

        JButton btnKendaraan = createMenuButton("  Data Kendaraan", new Color(13, 110, 253));
        JButton btnSopir = createMenuButton("  Data Sopir", new Color(25, 135, 84));
        JButton btnLogout = createMenuButton("  Logout", new Color(220, 53, 69));

        btnPanel.add(btnKendaraan);
        btnPanel.add(btnSopir);
        btnPanel.add(btnLogout);

        btnKendaraan.addActionListener(e -> {
            dispose();
            new KendaraanPage(username);
        });

        btnSopir.addActionListener(e -> {
            dispose();
            new SopirPage(username);
        });

        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "Yakin ingin logout?", "Konfirmasi Logout",
                JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new LoginPage();
            }
        });

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(btnPanel, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }

    private JButton createMenuButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        
        btn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(0, 42));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        
        // Tambahkan 2 baris ini agar warna background pasti muncul di semua OS
    btn.setOpaque(true);
    btn.setContentAreaFilled(true); 
    // Jika Anda ingin menghilangkan border default Swing, bisa tambahkan:
    // btn.setBorderPainted(false);
        return btn;
    }
}
