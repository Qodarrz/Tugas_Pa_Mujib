package com.mycompany.bab15soal2;

import classtugas.kalkulator;

/**
 *
 * Author: niss
 */
public class kalkulatorbagi {

    public static void main(String[] args) {
        kalkulator objek = new kalkulator();

        float a = 40.0f;
        float b = 10.0f;

        System.out.println("Pembagian (" + a + " / " + b + "): " + objek.pembagian(a, b));
    }
}
