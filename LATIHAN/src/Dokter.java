public class Dokter {
    private String nama;
    private String spesialisasi;
    //Constructor untuk inisialisasi nama dan spesialisasi class Dokter
    public Dokter(String nama, String spesialisasi) {
        this.nama = nama;
        this.spesialisasi = spesialisasi;
    }

    //Getter
    public String getNama(){
        return nama;
    }
    //Getter
    public String getSpesialisasi(){
        return spesialisasi;
    }
    //Method untuk pemeriksaan pasien
    public void periksaPasien(Pasien pasien) {
        //Menampilkan aktivitas pemeriksaan 
        System.out.println("REKAM JEJAK PEMERIKSAAN");
        System.out.println("Dokter : " + nama);
        System.out.println("Spesialisasi : " + spesialisasi);

        //Menampilkan data pasien yang akan diperiksa
        System.out.println("Pasien : " + pasien.getNama());
        System.out.println("Umur Pasien : " + pasien.getUmur());
    }
}