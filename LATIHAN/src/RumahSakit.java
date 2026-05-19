public class RumahSakit {
    private String namaRumahSakit;

    private Ruangan[] daftarRuangan;
    private int jumlahRuangan;
    private static final int MAKS_RUANGAN = 2; //Batas maksimal dikasih 2 ruangan 

    private Dokter[] daftarDokter;
    private int jumlahDokter;
    private static final int MAKS_DOKTER = 5; //Batas maksimal isi sendiri

    public RumahSakit(String namaRumahSakit) {
        this.namaRumahSakit = namaRumahSakit;
        this.daftarRuangan  = new Ruangan[MAKS_RUANGAN];
        this.jumlahRuangan  = 0;
        this.daftarDokter   = new Dokter[MAKS_DOKTER];
        this.jumlahDokter   = 0;
        System.out.println("Rumah Sakit " + namaRumahSakit + " telah didirikan.");
    }

    public void tambahRuangan(String nomor, int kapasitas) {
        if (jumlahRuangan < MAKS_RUANGAN) {
            daftarRuangan[jumlahRuangan] = new Ruangan(nomor, kapasitas);
            jumlahRuangan++;
            System.out.println("Ruangan " + nomor + " berhasil ditambahkan.");
        } else {
            System.out.println("Kapasitas ruangan sedang penuh, maksimal " + MAKS_RUANGAN + " ruangan.");
        }
    }

    public void cetakDaftarRuangan() {
        System.out.println("\nDaftar Ruangan " + namaRumahSakit);
        if (jumlahRuangan == 0) {
            System.out.println("Belum ada ruangan.");
        } else {
            for (int i = 0; i < jumlahRuangan; i++) {
                System.out.println("  " + (i + 1) + ". " + daftarRuangan[i]);
            }
        }
    }

    public void tugaskanDokter(Dokter dokter) {
        if (jumlahDokter < MAKS_DOKTER) {
            daftarDokter[jumlahDokter] = dokter;
            jumlahDokter++;
            System.out.println("Dr. " + dokter.getNama() + " ditugaskan ke " + namaRumahSakit + ".");
        } else {
            System.out.println("Untuk Hari ini, kapasitasi dokter sedang penuh.");
        }
    }

    public void tampilkanDaftarDokter() {
        System.out.println("\nDokter Bertugas di " + namaRumahSakit);
        if (jumlahDokter == 0) {
            System.out.println("Belum ada dokter yang ditugaskan");
        } else {
            for (int i = 0; i < jumlahDokter; i++) {
                System.out.println("  " + (i + 1) + ". " + daftarDokter[i]);
            }
        }
    }

    public String getNamaRumahSakit() { return namaRumahSakit; }
}