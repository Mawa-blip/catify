/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.catify;

/**
 *
 * @author LENOVO
 */
public class Rescue extends Cat {

    public Rescue(String kondisi, String perilaku) {
        super(kondisi, perilaku);
    }

    @Override
    public void lakukanTindakan() {
        System.out.println("Menyelamatkan kucing dan membawanya ke tempat aman.");
    }
}