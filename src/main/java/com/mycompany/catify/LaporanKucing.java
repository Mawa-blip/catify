/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.catify;

/**
 *
 * @author LENOVO
 */
public class LaporanKucing {

    private String kondisi;
    private String lokasi;

    // Objek bagian dari composition
    private DetailLaporan detail;

    public LaporanKucing(String kondisi, String lokasi,
                         String deskripsi, String tindakan) {

        this.kondisi = kondisi;
        this.lokasi = lokasi;

        // Objek DetailLaporan dibuat di dalam constructor
        this.detail = new DetailLaporan(deskripsi, tindakan);
    }

    public void tampilkanLaporan() {
        System.out.println("Kondisi Kucing: " + kondisi);
        System.out.println("Lokasi Kucing: " + lokasi);

        detail.tampilkanDetail();
    }
}