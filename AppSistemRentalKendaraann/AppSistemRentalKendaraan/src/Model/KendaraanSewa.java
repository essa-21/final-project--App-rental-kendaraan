package Model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Yolaats
 */

public abstract class KendaraanSewa {
    protected String namaKendaraan;
    protected double hargaPerHari;

    public KendaraanSewa(String namaKendaraan, double hargaPerHari) {
        this.namaKendaraan = namaKendaraan;
        this.hargaPerHari = hargaPerHari;
    }

    // wajib dioverride turunan
    public abstract double hitungTotal(int hariSewa);
}
    

