/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.bab14soal1;

/**
 *
 * Author: niss
 */
abstract class Abstrak {

    public abstract void suara();

    public void suara2() {
        System.out.println("Ini metode konkrit dari parent class");
    }
}

class Kucing extends Abstrak {

    @Override
    public void suara() {
        System.out.println("Meow");
    }
}

class Anjing extends Abstrak {

    @Override
    public void suara() {
        System.out.println("Woof");
    }
}

public class bab14soal1 {

    public static void main(String[] args) {

        Abstrak kucing = new Kucing();
        kucing.suara();
        kucing.suara2();

        Abstrak anjing = new Anjing();
        anjing.suara();
        anjing.suara2();
    }
}
