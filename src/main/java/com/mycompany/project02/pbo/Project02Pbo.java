/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.project02.pbo;

import java.util.Scanner;

/**
 *
 * @author Dell
 */

class Makanan{
    private String nama;
    private int harga;

    public Makanan(String nama, int harga){
        this.nama = nama;
        this.harga = harga;

    }

    public String getNama(){
        return nama;
    }

    public int getHarga(){
        return harga;
    }

    public void setNama(String newNama){
        this.nama = newNama;
    }

    public void setHarga(int newHarga){
        this.harga = newHarga;
    }
}

class Minuman{
    private String nama;
    private int harga;

    public Minuman(String nama, int harga){
        this.nama = nama;
        this.harga = harga;

    }

    public String getNama(){
        return nama;
    }

    public int getHarga(){
        return harga;
    }

    public void setNama(String newNama){
        this.nama = newNama;
    }

    public void setHarga(int newHarga){
        this.harga = newHarga;
    }
}


public class Project02Pbo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String[] stand = {"Stand Amanah 02", "Stand Kiyowo 05", "Stand Araso 08"};
        
        Makanan[][] daftarMakanan = {
            { new Makanan("Nasi Goreng", 15000), new Makanan("Mie Ayam", 12000), new Makanan("Sate Ayam", 20000) },
            { new Makanan("Bakso", 13000), new Makanan("Soto Ayam", 14000), new Makanan("Pecel Lele", 17000) },
            { new Makanan("Ayam Geprek", 15000), new Makanan("Mie Goreng", 10000), new Makanan("Rawon", 18000) }
        };
        
        Minuman[][] daftarMinuman = {
            { new Minuman("Es Teh", 5000), new Minuman("Kopi Hitam", 8000), new Minuman("Jus Jeruk", 10000) },
            { new Minuman("Es Jeruk", 6000), new Minuman("Teh Panas", 4000), new Minuman("Susu Coklat", 9000) },
            { new Minuman("Es Campur", 12000), new Minuman("Soda Gembira", 11000), new Minuman("Air Mineral", 4000) }
        };
        
        System.out.println("====== Pilih Stand =====");
        for (int i = 0; i < stand.length; i++) {
            System.out.println((i + 1) + ". " + stand[i]);
        }
        System.out.print("Masukkan pilihan (1-3): ");
        int pilihan = scanner.nextInt();

        if (pilihan >= 1 && pilihan <= stand.length) {
            int index = pilihan - 1;
            System.out.println("\n=== " + stand[index] + " ===");

            System.out.println("\nDaftar Makanan:");
            for (Makanan m : daftarMakanan[index]) {
                System.out.println("- " + m.getNama() + " : Rp " + m.getHarga());
            }
            System.out.println("========================");

            System.out.println("Daftar Minuman:");
            for (Minuman d : daftarMinuman[index]) {
                System.out.println("- " + d.getNama() + " : Rp " + d.getHarga());
            }
        } else {
            System.out.println("Pilihan tidak valid!");
        }
        scanner.close();
    }
}
