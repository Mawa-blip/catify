/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.catify;

/**
 *
 * @author LENOVO
 */
    public class Help extends Cat {
    private String lokasiDitemukan;
    public Help(String kondisi, String perilaku, String lokasiDitemukan) {
        super(kondisi, perilaku);
        this.lokasiDitemukan = lokasiDitemukan;
    }

    public void tampilkanLokasi() {
        System.out.println("Lokasi ditemukan: " + lokasiDitemukan);
    }
    @Override
    public void lakukanTindakan() {
    System.out.println("Membantu kucing yang membutuhkan");
}
    public String getLokasiDitemukan() {
    return lokasiDitemukan;
}
    }