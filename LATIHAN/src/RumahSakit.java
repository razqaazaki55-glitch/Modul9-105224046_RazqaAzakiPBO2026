public class RumahSakit {

    private String namaRumahSakit;
    // Maksimal 2 ruangan
    private Ruangan[] daftarRuangan = new Ruangan[2];
    private int jumlahRuangan = 0;

    private Dokter[] daftarDokter = new Dokter[2];
    private int jumlahDokter = 0;

    // Constructor untuk inisialisasi nama
    public RumahSakit(String namaRumahSakit) {
        this.namaRumahSakit = namaRumahSakit;
    }
    //Getter 
    public String getNamaRumahSakit() {
        return namaRumahSakit;
    }
    //Menambahkan ruangan 
    public void tambahRuangan(String nomorRuangan, int kapasitas) {
        if (jumlahRuangan < daftarRuangan.length) {
            daftarRuangan[jumlahRuangan] = new Ruangan(nomorRuangan, kapasitas);
            jumlahRuangan++;
            System.out.println("Ruangan berhasil ditambahkan.");
        }
        else {
            System.out.println("Maksimal hanya 2 ruangan.");
        }
    }
    //Menambahkan dokter
    public void tambahDokter(Dokter dokter) {
        if (jumlahDokter < daftarDokter.length) {
            daftarDokter[jumlahDokter] = dokter;
            jumlahDokter++;
            System.out.println("Dokter " + dokter.getNama() + " berhasil ditambahkan.");
        }
        else {
            System.out.println("Daftar dokter sedang penuh.");
        }
    }
    //Menampilkan daftar ruangan
    public void tampilkanRuangan() {

        System.out.println("\nDAFTAR RUANGAN");

        for (int i = 0; i < jumlahRuangan; i++) {

            daftarRuangan[i].tampilkanInfo();
        }
    }

    public void tampilkanDokter() {

        System.out.println("\nDAFTAR DOKTER");

        for (int i = 0; i < jumlahDokter; i++) {

            System.out.println((i + 1) + ". " + daftarDokter[i].getNama() + " - " + daftarDokter[i].getSpesialisasi()
            );
        }
    }
}