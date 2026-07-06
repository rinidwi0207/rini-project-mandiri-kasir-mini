/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Asus VivoBook
 */
import java.util.Scanner;
import model.Produk;
import model.Penjualan;
import service.ProdukService;
import service.PenjualanService;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ProdukService produkService = new ProdukService();
        PenjualanService penjualanService = new PenjualanService();

        int pilihan;

        do {

            System.out.println("\n==============================");
            System.out.println("APLIKASI MANAJEMEN KASIR MINI");
            System.out.println("==============================");
            System.out.println("1. Kelola Produk");
            System.out.println("2. Transaksi Penjualan");
            System.out.println("3. Keluar");
            System.out.print("Pilih Menu : ");

            pilihan = input.nextInt();

            switch (pilihan) {

                case 1:

                    menuProduk(input, produkService);
                    break;

                case 2:

                    menuPenjualan(input, penjualanService);
                    break;

                case 3:

                    System.out.println("Terima kasih...");
                    break;

                default:

                    System.out.println("Menu tidak tersedia.");

            }

        } while (pilihan != 3);

    }

    static void menuProduk(Scanner input, ProdukService service) {

        int pilih;

        do {

            System.out.println("\n===== KELOLA PRODUK =====");
            System.out.println("1. Tambah Produk");
            System.out.println("2. Lihat Produk");
            System.out.println("3. Kembali");
            System.out.print("Pilih : ");

            pilih = input.nextInt();

            switch (pilih) {

                case 1:

                    input.nextLine();

                    Produk p = new Produk();

                    System.out.print("Nama Produk : ");
                    p.setNamaProduk(input.nextLine());

                    System.out.print("Harga : ");
                    p.setHarga(input.nextDouble());

                    System.out.print("Stok : ");
                    p.setStok(input.nextInt());

                    service.tambahProduk(p);

                    break;

                case 2:

                    service.tampilProduk();

                    break;

            }

        } while (pilih != 3);

    }

    static void menuPenjualan(Scanner input, PenjualanService service) {

        int pilih;

        do {

            System.out.println("\n===== TRANSAKSI =====");
            System.out.println("1. Tambah Penjualan");
            System.out.println("2. Lihat Riwayat");
            System.out.println("3. Kembali");
            System.out.print("Pilih : ");

            pilih = input.nextInt();

            switch (pilih) {

                case 1:

                    Penjualan pj = new Penjualan();

                    System.out.print("ID Produk : ");
                    pj.setIdProduk(input.nextInt());

                    System.out.print("Jumlah : ");
                    pj.setJumlah(input.nextInt());

                    System.out.print("Total Harga : ");
                    pj.setTotalHarga(input.nextDouble());

                    service.tambahPenjualan(pj);

                    break;

                case 2:

                    service.tampilRiwayat();

                    break;

            }

        } while (pilih != 3);

    }

}