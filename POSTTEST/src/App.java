public class App {

    public static void main(String[] args) {
        //Membuat 4 ban
        Ban ban1 = new Ban("Bridgestone", 17);
        Ban ban2 = new Ban("Bridgestone", 17);
        Ban ban3 = new Ban("Bridgestone", 17);
        Ban ban4 = new Ban("Bridgestone", 17);

        Ban[] daftarBan = {ban1, ban2, ban3, ban4};
        // Membuat mobil
        // Mesin otomatis dibuat di constructor
        Mobil mobil = new Mobil("BMW", "Merah","MSN-001",3000
        );

        //Memasang ban
        mobil.setBan(daftarBan);

        //Menampilkan spesifikasi
        mobil.tampilkanSpesifikasi();

        //Membuat montir
        Montir montir = new Montir("M001", "Arif");

        // Proses inspeksi
        montir.qualityControl(mobil);
        // Mobil gagal uji dan dihancurkan
        System.out.println("\nMobil dihancurkan...");
        mobil = null;

        // Membuktikan ban masih ada
        System.out.println("\nBan masih tersimpan di gudang:");

        ban1.tampilkanInfo();
        ban2.tampilkanInfo();
        ban3.tampilkanInfo();
        ban4.tampilkanInfo();

        System.out.println("\nMesin sudah tidak dapat diakses lagi.");
    }
}