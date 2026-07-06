/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

/**
 *
 * @author Asus VivoBook
 */
import database.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Penjualan;

public class PenjualanService {

    Connection conn = DatabaseConnection.getConnection();

    // Tambah Penjualan
    public void tambahPenjualan(Penjualan penjualan) {

        String sql = "INSERT INTO penjualan(id_produk, jumlah, total_harga) VALUES(?,?,?)";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, penjualan.getIdProduk());
            ps.setInt(2, penjualan.getJumlah());
            ps.setDouble(3, penjualan.getTotalHarga());

            ps.executeUpdate();

            System.out.println("Transaksi berhasil.");

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

    }

    // Riwayat Penjualan
    public void tampilRiwayat() {

        String sql = "SELECT * FROM v_laporan_penjualan";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== RIWAYAT PENJUALAN =====");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id_penjualan") + " | "
                        + rs.getString("nama_produk") + " | "
                        + rs.getInt("jumlah") + " | "
                        + rs.getDouble("total_harga") + " | "
                        + rs.getString("tanggal"));

            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

    }

}
