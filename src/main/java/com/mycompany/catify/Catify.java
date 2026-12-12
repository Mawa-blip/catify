
package com.mycompany.catify;
import java.util.ArrayList;
import java.util.HashMap;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
public class Catify {

    public static void main(String[] args) {

        Cat kucing1 = new Help(
            "Terluka",
            "Bisa didekati",
            "Depan Kampus"
        );

        System.out.println(" DATA AWAL ");
        kucing1.tampilkanKondisi();

        System.out.println("\n GETTER ");
        System.out.println("Kondisi: " + kucing1.getCondition());
        System.out.println("Situasi: " + kucing1.getSituation());


        System.out.println("\n SETTER DATA VALID ");

        try {
            kucing1.setCondition("Sakit");
            System.out.println("Kondisi setelah diubah: "
                    + kucing1.getCondition());

        } catch (KondisiKucingTidakValidException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            System.out.println("Proses validasi selesai.");
        }


        System.out.println("\n SETTER DATA TIDAK VALID ");

        try {
            kucing1.setCondition("");

        } catch (KondisiKucingTidakValidException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            System.out.println("Proses validasi selesai.");
        }


        System.out.println("\n INHERITANCE ");

        Help kucing2 = new Help(
            "Sehat",
            "Bisa didekati",
            "Depan Kampus"
        );

        kucing2.tampilkanKondisi();
        kucing2.tampilkanLokasi();


        System.out.println("\n POLYMORPHISM ");

        Cat kucing3 = new Help(
            "Terluka",
            "Butuh bantuan",
            "Taman"
        );

        Cat kucing4 = new Rescue(
            "Parah",
            "Harus segera diselamatkan"
        );

        kucing3.lakukanTindakan();
        kucing4.lakukanTindakan();


        System.out.println("\n ASSOCIATION ");

        Petugas petugas1 = new Petugas("Andi");
        petugas1.tanganiKucing(kucing3);


        System.out.println("\n AGGREGATION & COMPOSITION ");

        Petugas petugas2 = new Petugas("Budi");

        // Membuat objek laporan secara terpisah
        LaporanKucing laporan1 = new LaporanKucing(
            "Terluka",
            "Depan Kampus",
            "Kucing terlihat lemas",
            "Perlu dibawa ke klinik"
        );

        LaporanKucing laporan2 = new LaporanKucing(
            "Sehat",
            "Belakang Kampus",
            "Kucing terlihat aktif",
            "Dapat dipantau"
        );

        // Menambahkan laporan ke petugas
        petugas2.tambahLaporan(laporan1);
        petugas2.tambahLaporan(laporan2);

        // Menampilkan daftar laporan
        petugas2.tampilkanDaftarLaporan();

    
    System.out.println("\n ARRAYLIST KUCING ");

// Membuat ArrayList untuk menyimpan objek Cat
ArrayList<Cat> daftarKucing = new ArrayList<>();

// Menambahkan objek kucing
daftarKucing.add(kucing1);
daftarKucing.add(kucing2);
daftarKucing.add(kucing3);

// Menampilkan daftar kucing
for (Cat kucing : daftarKucing) {
    kucing.tampilkanKondisi();
    System.out.println("--------------------");
}

// Menampilkan jumlah kucing
System.out.println("Jumlah kucing: " + daftarKucing.size());

System.out.println("\n HASHMAP KONDISI KUCING ");

// Membuat HashMap
HashMap<String, String> kondisiKucing = new HashMap<>();

// Menambahkan data berdasarkan ID kucing
kondisiKucing.put("CAT001", "Sakit");
kondisiKucing.put("CAT002", "Sehat");
kondisiKucing.put("CAT003", "Parah");

// Menampilkan kondisi berdasarkan ID
System.out.println("Kondisi CAT001: "
        + kondisiKucing.get("CAT001"));

System.out.println("Kondisi CAT002: "
        + kondisiKucing.get("CAT002"));

System.out.println("\n UPDATE KONDISI KUCING ");

// Memperbarui kondisi CAT001
kondisiKucing.put("CAT001", "Dalam Perawatan");

System.out.println("Kondisi CAT001 setelah update: "
        + kondisiKucing.get("CAT001"));

System.out.println("\n MENGHAPUS DATA KUCING ");

// Menghapus kucing dari ArrayList
daftarKucing.remove(kucing2);

// Menghapus data kondisi dari HashMap
kondisiKucing.remove("CAT002");

System.out.println("Jumlah kucing setelah dihapus: "
        + daftarKucing.size());

System.out.println("Jumlah data HashMap: "
        + kondisiKucing.size());

System.out.println("\n FILE I/O - MENYIMPAN DATA KUCING ");

try (BufferedWriter writer = new BufferedWriter(
        new FileWriter("data_kucing.txt"))) {

    writer.write("DATA KUCING CATIFY");
    writer.newLine();

    writer.write("Kondisi: " + kucing1.getCondition());
    writer.newLine();

    writer.write("Situasi: " + kucing1.getSituation());
    writer.newLine();

    System.out.println("Data kucing berhasil disimpan.");

} catch (IOException e) {
    System.out.println("Gagal menyimpan data: " + e.getMessage());
}

System.out.println("\n FILE I/O - MEMBACA DATA KUCING ");

try (BufferedReader reader = new BufferedReader(
        new FileReader("data_kucing.txt"))) {

    String baris;

    while ((baris = reader.readLine()) != null) {
        System.out.println(baris);
    }

} catch (IOException e) {
    System.out.println("Gagal membaca data: " + e.getMessage());
}

System.out.println("\n SERIALIZATION KUCING ");

try (ObjectOutputStream output = new ObjectOutputStream(
        new FileOutputStream("kucing.ser"))) {

    output.writeObject(kucing1);

    System.out.println("Objek kucing berhasil disimpan.");

} catch (IOException e) {
    System.out.println("Gagal melakukan serialization: "
            + e.getMessage());
}

System.out.println("\n DESERIALIZATION KUCING ");

try (ObjectInputStream input = new ObjectInputStream(
        new FileInputStream("kucing.ser"))) {

    Cat dataKucing = (Cat) input.readObject();

    System.out.println("Objek kucing berhasil dibaca kembali.");

    dataKucing.tampilkanKondisi();

} catch (IOException | ClassNotFoundException e) {
    System.out.println("Gagal melakukan deserialization: "
            + e.getMessage());
}
}
}
