public class Dokter {
    private String nama;
    private String spesialisasi;
    //Constructor untuk inisialisasi nama dan spesialisasi dokter
    public Dokter(String nama, String spesialisasi) {
        this.nama = nama;
        this.spesialisasi = spesialisasi;
    }
    //Getter untuk nama dan spesialisasi 
    public String getNama() { return nama; }
    public String getSpesialisasi() { return spesialisasi; }

    public void periksaPasien(Pasien pasien) {
        System.out.println("REKAM JEJAK PEMERIKSAAN");
        System.out.println("Dokter    : " + nama + " (" + spesialisasi + ")");
        System.out.println("Pasien    : " + pasien.getNama() + ", Umur: " + pasien.getUmur() + " tahun");
    }
    
    @Override
    public String toString() {
        return "Dokter " + nama + " spesialisasi " + spesialisasi;
    }
}