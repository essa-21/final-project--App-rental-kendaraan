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
public class MiniBus extends KendaraanSewa {

    public MiniBus() {
        super("Minibus", 350000);
    }

    @Override
    public double hitungTotal(int hari) {
        double asuransi = 70000;
        return (hargaPerHari * hari) + asuransi;
    }
}
