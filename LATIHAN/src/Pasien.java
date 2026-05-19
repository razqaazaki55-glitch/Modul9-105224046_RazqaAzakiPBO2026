public class Pasien {
    private String nama;
    private int umur;
    //Constructor untuk inisialisasi nama dan umur pasien
    public Pasien(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }
    //Getter untuk nama dan umur pasien
    public String getNama() { return nama; }
    public int getUmur()    { return umur; }

    @Override
    public String toString() {
        return "Pasien" + nama + " umur " + umur + "}";
    }
}