/*
    Program : Ganjil3.java
    Pembuat : 2111083002 //Ahmad Rayhan
    Tanggal : 18 Oktober 2021
    Deskripsi : menentukan bilangan tersebut merupakan bilangan kelipatan 3 yang ganjil atau bukan
*/

import java.util.Scanner;

public class Ganjil3{
    public static void main(String[] args){
        int bil;
        Scanner in = new Scanner(System.in);
        System.out.println("Masukkan sebuah bilangan bulat :");
        bil = in.nextInt();
        if ((bil % 3 == 0) && (bil % 2 != 0))
            System.out.println(bil +" merupakan bilangan kelipatan 3 yang ganjil");
        else if ((bil % 3 == 0) && (bil % 2 == 0))
            System.out.println(bil + " merupakan bilangan kelipatan 3 yang genap");
        else {
            System.out.println(bil + " bukan kelipatan 3");
        }
        //endif
    }
}