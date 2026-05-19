public class App {
    public static void main(String[] args) {

        System.out.println("SISTEM PUSAT");

        Dokter dokter1 = new Dokter("Adit", "Kardiologi");
        Dokter dokter2 = new Dokter("Mikel", "Neurologi");
        System.out.println("Dokter yang terdaftar di sistem pusat:");
        System.out.println(" " + dokter1);
        System.out.println(" " + dokter2);

        Pasien pasien1 = new Pasien("Yusuf", 45);
        Pasien pasien2 = new Pasien("Rizqy", 32);
        System.out.println("Pasien terdaftar di sistem pusat:");
        System.out.println(" " + pasien1);
        System.out.println(" " + pasien2);

        //Dokter memeriksa Pasien ─
        System.out.println();
        dokter1.periksaPasien(pasien1);
        dokter2.periksaPasien(pasien2);

        //Rumah sakit baru didirikan dan mulai menerima dokter dan ruangan 
        System.out.println();
        RumahSakit rsSehatSelalu = new RumahSakit("RS Sehat Selalu");

        rsSehatSelalu.tambahRuangan("R-01", 10);
        rsSehatSelalu.tambahRuangan("R-02", 8);

        rsSehatSelalu.cetakDaftarRuangan();

        rsSehatSelalu.tugaskanDokter(dokter1);
        rsSehatSelalu.tugaskanDokter(dokter2);

        rsSehatSelalu.tampilkanDaftarDokter();

        //Pengujian akhir
        rsSehatSelalu = null;
        System.out.println("\nSistem pusat masih berjalan, tetapi rumah sakit sudah tidak ada.");
    }
}