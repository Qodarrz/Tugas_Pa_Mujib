/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bab14soal1;

/**
 *
 * Author: niss
 */
public class bab14soal2 {

    public static void main(String[] args) {

        Abstrak burung = new Burung();
        burung.suara();
    }

    public static class Burung extends Abstrak {

        @Override
        public void suara() {
            System.out.println("Suara Burung mencicit");
        }
    }
}
