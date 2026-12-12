/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.catify;

/**
 *
 * @author LENOVO
 */
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CatifyGUI extends Application {

    private TextField kondisiField;
    private TextField situasiField;
    private TextField lokasiField;
    private TextArea outputArea;

    private Help kucingAktif;

    @Override
    public void start(Stage primaryStage) {

        // Membuat objek kucing awal
        kucingAktif = new Help(
                "Terluka",
                "Butuh bantuan",
                "Depan Kampus"
        );

        // HEADER
        Label title = new Label("🐈 CATIFY");
        title.setStyle(
                "-fx-font-size: 28px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: #604735;"
        );

        Label subtitle = new Label(
                "Cat Information and Rescue Center"
        );

        subtitle.setStyle(
                "-fx-font-size: 14px;"
                + "-fx-text-fill: #806B5A;"
        );

        VBox header = new VBox(5, title, subtitle);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(20));

        // FORM INPUT
        Label kondisiLabel = new Label("Kondisi Kucing:");
        Label situasiLabel = new Label("Situasi Kucing:");
        Label lokasiLabel = new Label("Lokasi Ditemukan:");

        kondisiField = new TextField("Terluka");
        situasiField = new TextField("Butuh bantuan");
        lokasiField = new TextField("Depan Kampus");

        kondisiField.setPromptText("Masukkan kondisi kucing");
        situasiField.setPromptText("Masukkan situasi kucing");
        lokasiField.setPromptText("Masukkan lokasi kucing");

        GridPane form = new GridPane();
        form.setHgap(15);
        form.setVgap(15);
        form.setPadding(new Insets(20));

        form.add(kondisiLabel, 0, 0);
        form.add(kondisiField, 1, 0);

        form.add(situasiLabel, 0, 1);
        form.add(situasiField, 1, 1);

        form.add(lokasiLabel, 0, 2);
        form.add(lokasiField, 1, 2);

        // BUTTON
        Button btnTampilkan = new Button("Tampilkan Data");
        Button btnBantu = new Button("Bantu Kucing");
        Button btnLokasi = new Button("Tampilkan Lokasi");
        Button btnReset = new Button("Reset");

        btnTampilkan.setStyle(
                "-fx-background-color: #B77D55;"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
        );

        btnBantu.setStyle(
                "-fx-background-color: #879875;"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
        );

        btnLokasi.setStyle(
                "-fx-background-color: #879875;"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
        );

        btnReset.setStyle(
                "-fx-background-color: #A58B78;"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
        );

        HBox buttonBox = new HBox(
                10,
                btnTampilkan,
                btnBantu,
                btnLokasi,
                btnReset
        );

        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(15));

        // OUTPUT AREA
        Label outputLabel = new Label("Output Aktivitas");

        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPrefRowCount(8);
        outputArea.setPromptText(
                "Hasil aktivitas Catify akan muncul di sini..."
        );

        VBox outputBox = new VBox(
                10,
                outputLabel,
                outputArea
        );

        outputBox.setPadding(new Insets(20));

        // EVENT HANDLING

        btnTampilkan.setOnAction(event -> {

            if (!inputValid()) {
                return;
            }

            kucingAktif = buatKucing();

            outputArea.setText(
                    "DATA KUCING CATIFY\n"
                    + "-------------------------\n"
                    + "Kondisi: "
                    + kucingAktif.getCondition() + "\n"
                    + "Situasi: "
                    + kucingAktif.getSituation() + "\n"
                    + "Lokasi: "
                    + kucingAktif.getLokasiDitemukan()
            );
        });

        btnBantu.setOnAction(event -> {

            if (!inputValid()) {
                return;
            }

            kucingAktif = buatKucing();

            kucingAktif.lakukanTindakan();

            outputArea.setText(
                    "AKTIVITAS BANTU KUCING\n"
                    + "-------------------------\n"
                    + "Kucing membutuhkan bantuan.\n"
                    + "Tindakan: Membantu kucing "
                    + "yang membutuhkan."
            );
        });

        btnLokasi.setOnAction(event -> {

            if (!inputValid()) {
                return;
            }

            kucingAktif = buatKucing();

            outputArea.setText(
                    "LOKASI KUCING\n"
                    + "-------------------------\n"
                    + "Lokasi ditemukan: "
                    + kucingAktif.getLokasiDitemukan()
            );

            kucingAktif.tampilkanLokasi();
        });

        btnReset.setOnAction(event -> {

            kondisiField.clear();
            situasiField.clear();
            lokasiField.clear();
            outputArea.clear();
        });

        // LAYOUT UTAMA
        VBox content = new VBox(
                10,
                form,
                buttonBox,
                outputBox
        );

        BorderPane root = new BorderPane();

        root.setTop(header);
        root.setCenter(content);

        root.setStyle(
        "-fx-background-color: #8EACC5;"
        );

        // SCENE DAN STAGE
        Scene scene = new Scene(root, 760, 620);

        primaryStage.setTitle("Catify - Cat Information Center");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    // Membuat objek Help dari input pengguna
    private Help buatKucing() {

        return new Help(
                kondisiField.getText(),
                situasiField.getText(),
                lokasiField.getText()
        );
    }

    // Validasi input
    private boolean inputValid() {

        if (kondisiField.getText().trim().isEmpty()
                || situasiField.getText().trim().isEmpty()
                || lokasiField.getText().trim().isEmpty()) {

            outputArea.setText(
                    "Semua data kucing harus diisi!"
            );

            return false;
        }

        return true;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
