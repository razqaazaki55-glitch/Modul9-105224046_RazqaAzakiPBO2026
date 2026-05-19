public class Pasien {
    private String nama;
    private int umur;
    //Constructor untuk inisialisasi nama dan umur class Pasien
    public Pasien(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    // Getter nama
    public String getNama() {
        return nama;
    }
    // Getter umur
    public int getUmur() {
        return umur;
    }
}