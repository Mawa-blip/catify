/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.catify;

/**
 *
 * @author LENOVO
 */
public class DetailLaporan {
    private String deskripsi;
    private String tindakan;

    public DetailLaporan(String deskripsi, String tindakan) {
        this.deskripsi = deskripsi;
        this.tindakan = tindakan;
    }

    public void tampilkanDetail() {
        System.out.println("Deskripsi: " + deskripsi);
        System.out.println("Tindakan: " + tindakan);
    }
}  
