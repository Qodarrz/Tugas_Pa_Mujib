/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.bab13soal2;

/**
 *
 * Author: niss
 */
class Segitiga {

    int tambah(int a, int b, int c) {
        return a * b / c;
    }
}

public class bab13soal2 {

    public static void main(String args[]) {
        Segitiga objek = new Segitiga();
        System.out.println(objek.tambah(10, 20, 2));
    }

}
