package jawaban1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Perusahaan perusahaan = new Perusahaan();
        int pilihan;

        do {
            System.out.println("\n=== SISTEM MANAJEMEN KARYAWAN ===");
            System.out.println("1. Tambah Karyawan");
            System.out.println("2. Hapus Karyawan");
            System.out.println("3. Ubah Posisi Karyawan");
            System.out.println("4. Ubah Gaji Karyawan");
            System.out.println("5. Tampilkan Semua Karyawan");
            System.out.println("6. Cari Karyawan (Nilai Tambah)");
            System.out.println("7. Filter by Posisi (Nilai Tambah)");
            System.out.println("8. Laporan Total Gaji (Nilai Tambah)");
            System.out.println("9. Keluar");
            System.out.print("Masukkan pilihan: ");
            
            pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Masukkan Nama: ");
                    String nama = scanner.nextLine();
                    System.out.print("Masukkan Posisi: ");
                    String posisi = scanner.nextLine();
                    System.out.print("Masukkan Gaji: ");
                    double gaji = scanner.nextDouble();
                    perusahaan.tambahKaryawan(new Karyawan(id, nama, posisi, gaji));
                    break;
                case 2:
                    System.out.print("Masukkan ID karyawan yang akan dihapus: ");
                    String idHapus = scanner.nextLine();
                    perusahaan.hapusKaryawan(idHapus);
                    break;
                case 3:
                    System.out.print("Masukkan ID karyawan: ");
                    String idUbahPosisi = scanner.nextLine();
                    System.out.print("Masukkan Posisi Baru: ");
                    String posisiBaru = scanner.nextLine();
                    perusahaan.ubahPosisi(idUbahPosisi, posisiBaru);
                    break;
                case 4:
                    System.out.print("Masukkan ID karyawan: ");
                    String idUbahGaji = scanner.nextLine();
                    System.out.print("Masukkan Gaji Baru: ");
                    double gajiBaru = scanner.nextDouble();
                    perusahaan.ubahGaji(idUbahGaji, gajiBaru);
                    break;
                case 5:
                    perusahaan.tampilkanSemuaKaryawan();
                    break;
                case 6:
                    System.out.print("Masukkan Nama/ID karyawan: ");
                    String keyword = scanner.nextLine();
                    perusahaan.cariKaryawan(keyword);
                    break;
                case 7:
                    System.out.print("Masukkan Posisi untuk difilter: ");
                    String filterPosisi = scanner.nextLine();
                    perusahaan.filterBerdasarkanPosisi(filterPosisi);
                    break;
                case 8:
                    perusahaan.laporanTotalGaji();
                    break;
                case 9:
                    System.out.println("Keluar dari sistem...");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 9);

        scanner.close();
    }
}