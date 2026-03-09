/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bab15soal2;

/**
 * 
 * Author: niss
 */
import classtugas.kalkulator;

public class kalkulatorkali {

    public static void main(String[] args) {
        kalkulator objek = new kalkulator();

        float a = 6.0f;
        float b = 7.0f;

        System.out.println("Perkalian (" + a + " * " + b + "): " + objek.perkalian(a, b));
    }
}
