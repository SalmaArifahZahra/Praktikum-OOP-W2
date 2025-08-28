
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Dell
 */

class Pegawai {
    private int idPegawai;
    private String namaPegawai;
    private String jabatan;
    private int gaji;
    private String departemen;

    // Constructor
    public Pegawai(int idPegawai, String namaPegawai, String jabatan, int gaji, String departemen) {
        this.idPegawai = idPegawai;
        this.namaPegawai = namaPegawai;
        this.jabatan = jabatan;
        this.gaji = gaji;
        this.departemen = departemen;
    }

    // Getter
    public int getIdPegawai() {
        return idPegawai;
    }

    public String getNamaPegawai() {
        return namaPegawai;
    }

    public String getJabatan() {
        return jabatan;
    }

    public int getGaji() {
        return gaji;
    }

    public String getDepartemen() {
        return departemen;
    }

    // Setter
    public void setIdPegawai(int idPegawai) {
        this.idPegawai = idPegawai;
    }

    public void setNamaPegawai(String namaPegawai) {
        this.namaPegawai = namaPegawai;
    }

    public void setJabatan(String jabatan) {
        this.jabatan = jabatan;
    }

    public void setGaji(int gaji) {
        this.gaji = gaji;
    }

    public void setDepartemen(String departemen) {
        this.departemen = departemen;
    }
}

// Class utama
public class perkantoran_praktek {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Pegawai[] daftarPegawai = new Pegawai[50]; // maksimal 50 pegawai
        int jmlPegawai = 0;

        int pilihan;
        do {
            System.out.println("=== Perkantoran ===");
            System.out.println("1. Tambah Pegawai");
            System.out.println("2. Lihat Daftar Pegawai");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();
            scanner.nextLine();
            
            switch (pilihan){
                case 1:
                    if (jmlPegawai < daftarPegawai.length){
                        System.out.print("Masukkan ID Pegawai: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Masukkan Nama Pegawai: ");
                        String nama = scanner.nextLine();
                        System.out.print("Masukkan Jabatan: ");
                        String jabatan = scanner.nextLine();
                        System.out.print("Masukkan Gaji: ");
                        int gaji = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Masukkan Departemen: ");
                        String dept = scanner.nextLine();
                        
                        daftarPegawai[jmlPegawai] = new Pegawai(id, nama, jabatan, gaji, dept);
                        jmlPegawai++;
                        System.out.println("Pegawai berhasil ditambahkan");
                    }else{
                        System.out.println("Tidak dapat ditambahkan");
                    }
                    break;
                    
                case 2:
                    if (jmlPegawai == 0){
                        System.out.println("Belum Terdapat Pegawai");
                    }else{
                        System.out.println("\n===Daftar Pegawai");
                        for (int i = 0; i < jmlPegawai; i++){
                            System.out.println("ID     : " + daftarPegawai[i].getIdPegawai());
                            System.out.println("Nama   : " + daftarPegawai[i].getNamaPegawai());
                            System.out.println("Jabatan: " + daftarPegawai[i].getJabatan());
                            System.out.println("Gaji   : Rp " + daftarPegawai[i].getGaji());
                            System.out.println("Dept   : " + daftarPegawai[i].getDepartemen());
                            System.out.println("-------------------------");
                        }
                    }
                    
                    break;
                    
                case 3:
                    System.out.println("Keluar Program");
                    
                default:
                    System.out.println("Pilihan tidak valid");
                }
        } while (pilihan != 3);

        scanner.close();
    }
}

