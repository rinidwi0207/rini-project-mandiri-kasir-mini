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
import model.Produk;

public class ProdukService {

    Connection conn = DatabaseConnection.getConnection();

    // Tambah Produk
    public void tambahProduk(Produk produk) {

        String sql = "CALL tambah_produk(?, ?, ?)";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, produk.getNamaProduk());
            ps.setDouble(2, produk.getHarga());
            ps.setInt(3, produk.getStok());

            ps.executeUpdate();

            System.out.println("Produk berhasil ditambahkan.");

        } catch (SQLException e) {
            System.out.println("Gagal menambah produk.");
            System.out.println(e.getMessage());
        }
    }

    // Lihat Produk
    public void tampilProduk() {

        String sql = "SELECT * FROM produk";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== DAFTAR PRODUK =====");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id_produk") + " | "
                        + rs.getString("nama_produk") + " | "
                        + rs.getDouble("harga") + " | "
                        + rs.getInt("stok"));

            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

}
