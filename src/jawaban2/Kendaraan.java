package jawaban2;

public class Kendaraan {
    private String jenis;
    private int durasi;
    private double totalBiaya;

    public Kendaraan(String jenis) {
        this.jenis = jenis;
    }

    public void hitungBiaya(int durasi) {
        this.durasi = durasi;
        kalkulasiTotal();
    }

    public void hitungBiaya(int jamMasuk, int jamKeluar) {
        if (jamKeluar >= jamMasuk) {
            this.durasi = jamKeluar - jamMasuk;
        } else {
            this.durasi = (24 - jamMasuk) + jamKeluar;
        }
        kalkulasiTotal();
    }

    private void kalkulasiTotal() {
        double tarifPerJam = 0;
        
        switch (jenis.toLowerCase()) {
            case "motor":
                tarifPerJam = 2000;
                break;
            case "mobil":
                tarifPerJam = 5000;
                break;
            case "truk":
                tarifPerJam = 10000;
                break;
            default:
                System.out.println("Jenis kendaraan tidak valid!");
                return;
        }

        totalBiaya = durasi * tarifPerJam;

        if (durasi > 5) {
            totalBiaya = totalBiaya - (totalBiaya * 0.10);
        }
    }

    public double getTotalBiaya() {
        return totalBiaya;
    }

    public void tampilkanRingkasan() {
        System.out.println("---- PARKING SUMMARY ----");
        System.out.println("Vehicle Type : " + (jenis.substring(0, 1).toUpperCase() + jenis.substring(1).toLowerCase()));
        System.out.println("Parking Time : " + durasi + " hour(s)");
        System.out.println("Total Fee    : Rp" + totalBiaya);
    }
}