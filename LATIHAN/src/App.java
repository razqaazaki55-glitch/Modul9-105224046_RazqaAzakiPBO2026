public class App {
    public static void main(String[] args) {
        //Membuat nama dokter
        Dokter dokter1 =new Dokter("Dr. Razqa", "Jantung");
        Dokter dokter2 = new Dokter("Dr. Setiawan", "Anak");

        //Membuat nama pasien
        Pasien pasien1 = new Pasien("Wisnu", 20);
        dokter1.periksaPasien(pasien1);
        Pasien pasien2 = new Pasien("Rizqy", 15);
        dokter2.periksaPasien(pasien2);

        //Dokter memeriksa pasien
        dokter1.periksaPasien(pasien1);

        //Membuat nama rumah sakit
        RumahSakit rs = new RumahSakit("RS Sehat Selalu");

        //Menambahkan ruangan
        rs.tambahRuangan("R-01", 10);
        rs.tambahRuangan("R-02", 20);

        //Menambahkan dokter
        rs.tambahDokter(dokter1);
        rs.tambahDokter(dokter2);

        //Menampilkan data ruangan dan dokter
        rs.tampilkanRuangan();
        rs.tampilkanDokter();

        //Melakukan pengujian akhir 
        rs = null; //Melakukan pengujian pada objek RS Sehat Selalu

        System.out.println("\nObjek Rumah Sakit telah dihapus");
        // Dokter masih ada
        System.out.println("Dokter masih ada : " + dokter1.getNama());
        //Untuk Ruangan hilang karena composition 
        //Tidak bisa diakses lagi
    }
}