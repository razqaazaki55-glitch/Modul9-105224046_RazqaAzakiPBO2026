public class Ruangan {
    private String nomorRuangan;
    private int kapasitas;

    public Ruangan(String nomorRuangan, int kapasitas) {
        this.nomorRuangan = nomorRuangan;
        this.kapasitas = kapasitas;
    }

    public String getNomorRuangan() {
        return nomorRuangan;
    }

    public int getKapasitas() {
        return kapasitas;
    }

    public void tampilkanInfo() {
        System.out.println("Nomor Ruangan : " + nomorRuangan);
        System.out.println("Kapasitas     : " + kapasitas + " pasien");
        System.out.println();
    }
}