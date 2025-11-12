/*
    Program : BonusAkhirTahun.java
    Pembuat : 2111083002 //Ahmad Rayhan
    Tanggal : 25 Oktober 2021
    Deskripsi : Menampilkan bonus akhir tahun karyawan
*/

import java.util.Scanner;

public class BonusAkhirTahun {
    public static void main(String[] args) {
        int masakerja, umur, gol, bonus;
        Scanner in = new Scanner(System.in);

        System.out.print("Golongan\t = "); gol = in.nextInt();
        System.out.print("Masa Kerja\t = "); masakerja = in.nextInt();
        System.out.print("Umur\t\t = "); umur = in.nextInt();

        switch(gol){
            case 1:
                if (masakerja >= 5 && umur >= 45)
                bonus = 10000000;
                else if (masakerja >= 5 && umur < 45)
                bonus = 7000000;
                else
                bonus = 5000000;
            break;

            case 2:
                if (masakerja > 5 && umur > 45)
                bonus = 6000000;
                else
                bonus = 2500000;
            break;
            
            default:
            bonus = 0;
            System.out.println("Tidak ada Bonus yang tersedia!");
            break;
        }
        System.out.println("Bonus = " + bonus);
    }
}