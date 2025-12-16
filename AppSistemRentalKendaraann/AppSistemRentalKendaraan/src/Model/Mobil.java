package Model;


import Model.KendaraanSewa;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Yolaats
 */
public class Mobil extends KendaraanSewa {

    public Mobil(String namaKendaraan, double hargaPerHari) {
        super(namaKendaraan, hargaPerHari);
    }

    @Override
    public double hitungTotal(int hariSewa) {
        double asuransi = 50000; // asuransi per sewa
        return (hargaPerHari * hariSewa) + asuransi;
    }
}
