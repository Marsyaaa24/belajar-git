/*
    Program : PersegiPanjang.java
    Pembuat : 2111083002 //Ahmad Rayhan
    Tanggal : 22 Oktober 2021
    Deskripsi : persegi panjang yang memberikan pilihan perhitungan luas atau keliling kepada user
*/

import java.util.Scanner;

public class PersegiPanjang{
    public static void main(String[] args){
        int panjang, lebar, proses, luas, keliling;
        Scanner in = new Scanner(System.in);

        System.out.println("Panjang =");
        panjang = in.nextInt();
        System.out.println("Lebar =");
        lebar = in.nextInt();
        System.out.println("Proses =");
        proses = in.nextInt();

        if (proses == 1){
            luas = panjang * lebar;
            System.out.println("Luas = " + luas);
        }
        else if (proses == 2){
            keliling = (2 * panjang) + (2 * lebar);
            System.out.println("Keliling = " + keliling);
        }
        else {
            System.out.println("Pilihan salah. Masukkan 1 atau 2 untuk proses");
        }
    }
}