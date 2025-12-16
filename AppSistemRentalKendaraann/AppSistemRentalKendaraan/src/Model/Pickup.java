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
public class Pickup extends KendaraanSewa {

    public Pickup(String namaKendaraan, double hargaPerHari) {
        super(namaKendaraan, hargaPerHari);
    }

    @Override
    public double hitungTotal(int hariSewa) {
        return (hargaPerHari * hariSewa) + 30000; // biaya tambahan
    }
}