package jawaban1;

import java.util.ArrayList;

public class Perusahaan {
    private ArrayList<Karyawan> daftarKaryawan;

    public Perusahaan() {
        daftarKaryawan = new ArrayList<>();
    }
    
    public void tambahKaryawan(Karyawan karyawan) {
        if (karyawan.getGaji() < 0) {
            System.out.println("Gagal: Gaji tidak boleh negatif.");
            return;
        }
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(karyawan.getId())) {
                System.out.println("Gagal: ID Karyawan sudah terdaftar.");
                return;
            }
        }
        daftarKaryawan.add(karyawan);
        System.out.println("Karyawan berhasil ditambahkan.");
    }

    public void hapusKaryawan(String id) {
        Karyawan target = cariKaryawanInternal(id);
        if (target != null) {
            daftarKaryawan.remove(target);
            System.out.println("Karyawan berhasil dihapus.");
        } else {
            System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
        }
    }

    public void ubahPosisi(String id, String posisiBaru) {
        Karyawan target = cariKaryawanInternal(id);
        if (target != null) {
            target.setPosisi(posisiBaru);
            System.out.println("Posisi berhasil diubah.");
        } else {
            System.out.println("Karyawan tidak ditemukan.");
        }
    }

    public void ubahGaji(String id, double gajiBaru) {
        if (gajiBaru < 0) {
            System.out.println("Gagal: Gaji tidak boleh negatif.");
            return;
        }
        Karyawan target = cariKaryawanInternal(id);
        if (target != null) {
            target.setGaji(gajiBaru);
            System.out.println("Gaji berhasil diubah.");
        } else {
            System.out.println("Karyawan tidak ditemukan.");
        }
    }

    public void tampilkanSemuaKaryawan() {
        if (daftarKaryawan.isEmpty()) {
            System.out.println("Belum ada data karyawan.");
            return;
        }
        for (Karyawan k : daftarKaryawan) {
            System.out.println(k.toString());
        }
    }

    // Pencarian Karyawan (Berdasarkan ID atau Nama)
    public void cariKaryawan(String keyword) {
        boolean ditemukan = false;
        System.out.println("\n--- Hasil Pencarian untuk: '" + keyword + "' ---");
        for (Karyawan k : daftarKaryawan) {
            if (k.getNama().toLowerCase().contains(keyword.toLowerCase()) || k.getId().equals(keyword)) {
                System.out.println(k.toString());
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            System.out.println("Tidak ada karyawan yang cocok.");
        }
    }

    // Filter Berdasarkan Posisi
    public void filterBerdasarkanPosisi(String posisi) {
        boolean ditemukan = false;
        System.out.println("\n--- Daftar Karyawan Posisi: '" + posisi + "' ---");
        for (Karyawan k : daftarKaryawan) {
            if (k.getPosisi().equalsIgnoreCase(posisi)) {
                System.out.println(k.toString());
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            System.out.println("Tidak ada karyawan di posisi tersebut.");
        }
    }

    // 3. Laporan Total Gaji
    public void laporanTotalGaji() {
        double total = 0;
        for (Karyawan k : daftarKaryawan) {
            total += k.getGaji();
        }
        System.out.println("\n=== LAPORAN KEUANGAN ===");
        System.out.println("Total Karyawan       : " + daftarKaryawan.size());
        System.out.println("Total Gaji Bulan Ini : Rp" + total);
    }

    // Method helper internal
    private Karyawan cariKaryawanInternal(String id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) return k;
        }
        return null;
    }
}