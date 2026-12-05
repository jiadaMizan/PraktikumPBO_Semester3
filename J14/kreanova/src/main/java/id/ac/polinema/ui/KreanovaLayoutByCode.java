/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.ui;

import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author jiada
 */
public class KreanovaLayoutByCode extends JFrame {

    public KreanovaLayoutByCode() {
        super("Kreanova - Detail Pesanan (Kode)");
        JPanel panel = new JPanel(new GridLayout(2, 2, 6, 6));
        panel.setBorder(BorderFactory.createTitledBorder("Detail Pesanan"));
        panel.add(new JLabel("Produk:"));
        panel.add(new JTextField("Hoodie Kreanova", 12));
        panel.add(new JLabel("Jumlah:"));
        panel.add(new JTextField("2", 12));
        add(panel);
        pack();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new KreanovaLayoutByCode().setVisible(true));
    }
}