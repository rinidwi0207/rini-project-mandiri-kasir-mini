/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Asus VivoBook
 */
public class Kasir extends User {

    public Kasir() {

    }

    public Kasir(String nama) {
        super(nama);
    }

    @Override
    public void tampilInfo() {
        System.out.println("Kasir : " + getNama());
    }

}