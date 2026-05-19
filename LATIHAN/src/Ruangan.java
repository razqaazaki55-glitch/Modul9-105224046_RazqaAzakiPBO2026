public class Ruangan {
    private String nomorRegistrasi;
    private int kapasitasMaksimal;
    //Constructor untuk inisialisasi nomor registrasi dan kapasitas maksimal ruangan
    public Ruangan(String nomorRegistrasi, int kapasitasMaksimal) {
        this.nomorRegistrasi = nomorRegistrasi;
        this.kapasitasMaksimal = kapasitasMaksimal;
    }
    //Getter untuk nomor registrasi dan kapasitas maksimal ruangan
    public String getNomorRegistrasi() { return nomorRegistrasi; }
    public int getKapasitasMaksimal()  { return kapasitasMaksimal; }

    @Override
    public String toString() {
        return "Ruangan " + nomorRegistrasi + " dengan kapasitas " + kapasitasMaksimal;
    }
}