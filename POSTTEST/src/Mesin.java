public class Mesin {
    // Atribut Mesin
    private String nomorSeri;
    private int kapasitasCC;

    public Mesin(String nomorSeri, int kapasitasCC) {
        this.nomorSeri = nomorSeri;
        this.kapasitasCC = kapasitasCC;
        System.out.println("Mesin SN:" + nomorSeri + " | " + kapasitasCC + "CC terpasang langsung ke kerangka mobil.");
    }
    // Getter
    public String getNomorSeri() {
        return nomorSeri;
    }

    public int getKapasitasCC() {
        return kapasitasCC;
    }
    //Setter
    public void setNomorSeri(String nomorSeri) {
        this.nomorSeri = nomorSeri;
    }
 
    public void setKapasitasCC(int kapasitasCC) {
        this.kapasitasCC = kapasitasCC;
    }
 
    //Menampilkan informasi mesin
    public void tampilkanInfo() {
        System.out.println("Mesin: " + nomorSeri + " | Kapasitas: " + kapasitasCC + "CC]");
    }
}