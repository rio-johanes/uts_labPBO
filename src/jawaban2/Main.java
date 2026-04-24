package jawaban2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String lanjut;
        int totalKendaraan = 0;
        double totalSemuaBiaya = 0;

        System.out.println("Welcome to ParkingChan");

        do {
            System.out.print("\nEnter vehicle type (Motor/Mobil/Truk): ");
            String jenis = scanner.nextLine();
            
            Kendaraan k = new Kendaraan(jenis);

            System.out.print("Enter Duration (Manual/Time): ");
            String metode = scanner.nextLine();

            if (metode.equalsIgnoreCase("Manual")) {
                System.out.print("Enter Duration (in hour): ");
                int durasi = scanner.nextInt();
                k.hitungBiaya(durasi);
            } else if (metode.equalsIgnoreCase("Time")) {
                System.out.print("Enter entry time: ");
                int jamMasuk = scanner.nextInt();
                System.out.print("Enter exit time : ");
                int jamKeluar = scanner.nextInt();
                k.hitungBiaya(jamMasuk, jamKeluar);
            } else {
                System.out.println("Metode tidak dikenali.");
            }
            
            scanner.nextLine();
            k.tampilkanRingkasan();
            totalKendaraan++;
            totalSemuaBiaya += k.getTotalBiaya();

            System.out.print("Add another vehicle? (y/n): ");
            lanjut = scanner.nextLine();

        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("\n==== FINAL REPORT ====");
        System.out.println("Total Vehicle Final    : " + totalKendaraan);
        System.out.println("Total Parking Fees Final : " + totalSemuaBiaya);
        System.out.println("Thank You.....");

        scanner.close();
    }
}