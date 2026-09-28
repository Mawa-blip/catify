package com.mycompany.catify;

public class Catify {

    public static void main(String[] args) {

        Cat kucing1 = new Cat("Terluka", "Bisa didekati");

        System.out.println(" Data Awal ");
        kucing1.tampilkanKondisi();
        
        System.out.println("\n Getter ");
        System.out.println("Kondisi: " + kucing1.getCondition());
        System.out.println("Situasi: " + kucing1.getSituation());
      
        System.out.println("\n SETTER DATA VALID ");
        kucing1.setCondition("Sakit");
        System.out.println("Kondisi setelah diubah: " + kucing1.getCondition());
          
        System.out.println("\n SETTER DATA TIDAK VALID ");
        kucing1.setCondition("");
        System.out.println("Kondisi sekarang: " + kucing1.getCondition());

        System.out.println("\n INHERITANCE ");

        Help kucing2 = new Help(
                "Sehat",
                "Bisa didekati",
                "Depan Kampus"
        );

        kucing2.tampilkanKondisi();
        kucing2.tampilkanLokasi();
    }
}