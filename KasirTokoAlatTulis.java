/*
    Program : KasirTokoAlatTulis.java
    Pembuat : 2111083002 //Ahmad Rayhan
    Tanggal : 25 Oktober 2021
    Deskripsi : Menghitung serta menampilkan program kasir pada toko X
*/

import java.util.Scanner;

public class KasirTokoAlatTulis {
    public static void main(String[] args) {
        int bukutulis, bukugambar, pulpen, pensil, kertas;
        int nbukutulis, nbukugambar, npulpen, npensil, nkertas;
        int diskon, pembelian, total, uang;
        int rp50k, rp10k, rp2k, rp500, rp50;
        Scanner in = new Scanner(System.in);

        System.out.print("Buku Tulis = ");
        nbukutulis = in.nextInt();
        System.out.print("Buku Gambar = ");
        nbukugambar = in.nextInt();
        System.out.print("Pulpen = ");
        npulpen = in.nextInt();
        System.out.print("Pensil 2B = ");
        npensil = in.nextInt();
        System.out.print("Kertas A4 = ");
        nkertas = in.nextInt();

        bukutulis = nbukutulis * 7000;
        bukugambar = nbukugambar * 4500;
        pulpen = npulpen * 5000;
        pensil = npensil * 3000;
        kertas = nkertas * 40000;

        System.out.println("===Perhitungan Pembelian===");
        System.out.println("Buku Tulis = Rp" + bukutulis + ",-");
        System.out.println("Buku Gambar = Rp" + bukugambar + ",-");
        System.out.println("Pulpen = Rp" + pulpen + ",-");
        System.out.println("Pensil 2B = Rp" + pensil + ",-");
        System.out.println("Kertas A4 = Rp" + kertas + ",-");

        pembelian = bukutulis + bukugambar + pulpen + pensil + kertas;
        System.out.println("\nTotal Pembelian = Rp" + pembelian + ",-");

        if (pembelian > 100000) {
            diskon = (pembelian * 10)/100;
        }
        else {
            diskon = 0;
        }

        total = pembelian - diskon;
        System.out.println("Besar Diskon = Rp" + diskon + ",-");
        System.out.println("Pembelian = Rp" + diskon + ",-");

        System.out.println("Pembayaran = ");
        uang = in.nextInt();
        if (uang < total) {
             System.out.println("Transaksi Batal, Silahkan Ulangi lagi");
        }
        else {
            uang = 0;
        }

        rp50k = (uang / 50000)% 50000;
        rp10k = (uang / 10000)% 10000;
        rp2k = (uang / 2000)% 2000;
        rp500 = uang / 500;
        rp50 = uang % 50;
        System.out.println(rp50k + " Pecahan Rp50000");
        System.out.println(rp10k + " Pecahan Rp10000");
        System.out.println(rp2k + " Pecahan Rp2000");
        System.out.println(rp500 + " Pecahan Rp500");
        System.out.println(rp50 + " Pecahan Rp50");
    }
}