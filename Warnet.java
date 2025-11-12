/*
    Program : Warnet.java
    Pembuat : 2111083002 //Ahmad Rayhan
    Tanggal : 22 Oktober 2021
    Deskripsi : Di inputkan lama pelanggan menggunakan jasa warnet dan menghitung biaya
*/

import java.util.Scanner;

public class Warnet{
    public static void main(String[] args){
        int waktu, biaya;
        Scanner in = new Scanner(System.in);

        System.out.println("Lama pemakaian pelanggan :"); waktu = in.nextInt();

        if (waktu > 3)
            biaya = (waktu - 3) * 2000 + 9000; 
        else 
            biaya = waktu * 3000;
        
        System.out.println("Biaya pemakaian = " + biaya);
    }
}