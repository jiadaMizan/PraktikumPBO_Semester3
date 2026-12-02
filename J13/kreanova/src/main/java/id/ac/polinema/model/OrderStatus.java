/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.model;

/**
 * Tahapan produksi pesanan pre-order, disamakan dengan alur pada versi web
 * Fastender/Kreanova (AdminOrderController).
 *
 * @author jiada
 */
public enum OrderStatus {
    MENUNGGU_KONFIRMASI("Menunggu Konfirmasi Admin"),
    PRODUKSI_DIMULAI("Produksi Dimulai"),
    SEDANG_DIKIRIM("Sedang Dikirim"),
    SELESAI("Selesai"),
    DIBATALKAN("Dibatalkan");

    private final String label;

    OrderStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}