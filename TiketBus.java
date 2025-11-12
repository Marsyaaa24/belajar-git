/*
    Program : TiketBus.java
    Pembuat : 2111083002 //Ahmad Rayhan
    Tanggal : 25 Oktober 2021
    Deskripsi : Menghitung total biaya tiket yang harus dibayar penumpang
*/

import java.util.Scanner;

public class TiketBus{
    public static void main(String[] args){
        int kelas, tiket, harga, hargaAwal, diskon, total;
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan Kelas = "); kelas = in.nextInt();
        System.out.print("Masukkan Tiket = "); tiket = in.nextInt();

        switch(kelas) {
            case 1:
            {
                harga = 350000;
                break;}
            case 2:
            {
                harga = 500000;
                break;}
            case 3:
            {
                harga = 650000;
                break;}
            default:
            {
                harga = 0;
                System.out.println("Kelas yang anda inputkan salah");
                break;}
        }
        hargaAwal = harga * tiket;
        if (tiket > 4) {
            diskon = (hargaAwal * 10)/100;
        }
        else {
            diskon = 0;
        }
        total = hargaAwal + diskon;
        System.out.println("Harga Awal = " + hargaAwal);
        System.out.println("Diskon = " + diskon);
        System.out.println("Total = " + total);
    }
}
