/*
    Program : DiskonMiniMarket.java
    Pembuat : 2111083002 //Ahmad Rayhan
    Tanggal : 18 Oktober 2021
    Deskripsi : Menghitung dan menampilkan besar diskon (jika ada) serta nilai belanja setelah diskon
*/

import java.util.Scanner;

public class DiskonMiniMarket{
    public static void main(String[] args){
        int besarbelanja, diskon, totalbelanja;
        Scanner in = new Scanner(System.in);

        System.out.println("Masukkan besar belanja :");
        besarbelanja = in.nextInt();
        if (besarbelanja >= 100000)
            diskon = (10 * besarbelanja)/100;
        else 
            diskon = 0;
        //endif
        totalbelanja = besarbelanja - diskon;
        System.out.println("Diskon = "+ diskon);
        System.out.println("Total belanja setelah diskon = "+ totalbelanja);
    }
}