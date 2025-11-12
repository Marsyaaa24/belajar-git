/*
    Program : PDAM.java
    Pembuat : 2111083002 //Ahmad Rayhan
    Tanggal : 22 Oktober 2021
    Deskripsi : Tentukan biaya beban, total biaya pemakaian air, besar pajak, dan total tagihan pelanggan tiap bulannya
*/

import java.util.Scanner;

public class PDAM{
    public static void main(String[] args){
        int gol, pemakaian, bb, bp, ta, pajak, total;
        Scanner in = new Scanner(System.in);

        System.out.println("Golongan = ");
        gol = in.nextInt();
        System.out.println("Pemakaian =");
        pemakaian = in.nextInt();

        if (gol == 1 && pemakaian <= 20){
            bb = 50000;
            bp = pemakaian * 2000;
        }
        else if (gol == 1 && pemakaian > 20 ){
            bb = 50000;
            bp = 40000 + (pemakaian - 20) * 3000;
        }
        else if (gol == 2 && pemakaian <= 20){
            bb = 100000;
            bp = pemakaian * 2000;
        }
        else if (gol == 2 && pemakaian > 20){
            bb = 100000;
            bp = 40000 + (pemakaian - 20) * 3000;
        }
        else {
            bb = 0;
            bp = 0;
        }
        ta = bb + bp;
        pajak = (ta * 10)/100;
        total = ta + pajak;

        System.out.println("Biaya beban = " + bb);
        System.out.println("Biaya pemakaian = " + bp);
        System.out.println("Tagihan awal = " + ta);
        System.out.println("Pajak = " + pajak);
        System.out.println("Total Tagihan = " + total);
    }
}