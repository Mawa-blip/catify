/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.catify;

/**
 *
 * @author LENOVO
 */

import java.util.ArrayList;
import java.util.List;

public class Petugas {

    private String nama;
    private List<LaporanKucing> daftarLaporan;

    public Petugas(String nama) {
        this.nama = nama;
        this.daftarLaporan = new ArrayList<>();
    }

    // Association
    public void tanganiKucing(Cat kucing) {
        System.out.println("Petugas " + nama + " sedang menangani kucing:");

        kucing.tampilkanKondisi();
        kucing.lakukanTindakan();
    }

    // Aggregation
    public void tambahLaporan(LaporanKucing laporan) {
        daftarLaporan.add(laporan);
    }

    public void tampilkanDaftarLaporan() {
        System.out.println("Daftar laporan milik petugas " + nama);

        for (LaporanKucing laporan : daftarLaporan) {
            laporan.tampilkanLaporan();
            System.out.println("--------------------");
        }
    }
}
