package com.mycompany.catify;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO
 */
public class Cat {
    
    String condition;
    String situation;
    
    public Cat(String kondisi, String situasi){
        this.condition = kondisi;
        this.situation = situasi;
    }
   
    public void tampilkanKondisi(){
        System.out.println("Kondisi Kucing: " + condition);
        System.out.println("Situasi Kucing: " + situation);
    }
        
    }