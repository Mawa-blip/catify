package com.mycompany.catify;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO
 */
public abstract class Cat {
    
    private String condition;
    private String situation;
    
    public Cat(String kondisi, String situasi){
        this.condition = kondisi;
        this.situation = situasi;
    }
   public String getCondition(){
           return condition;
   }
    public void setCondition(String condition){
        if (condition == null || condition.trim().isEmpty()){
            System.out.println("Kondisi Kucing tidak boleh kosong");
        }else{
            this.condition = condition;
        }
        }
    public String getSituation(){
        return situation;
    }
    public void setSituation(String situation){
        this.situation = situation;
    }
public void tampilkanKondisi(){
   
        System.out.println("Kondisi Kucing: " + condition);
        System.out.println("Situasi Kucing: " + situation);
    }
 public abstract void lakukanTindakan();
}
        
    