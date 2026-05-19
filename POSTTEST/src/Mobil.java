public class Mobil {

    private String merkMobil;
    private String warna;

    // Composition
    private Mesin mesin;

    // Aggregation
    private Ban[] setBan = new Ban[4];

    public Mobil(String merkMobil, String warna,String nomorSeriMesin, int kapasitasCC) {

        this.merkMobil = merkMobil;
        this.warna = warna;
        // Mesin langsung dibuat di dalam constructor
        this.mesin = new Mesin(nomorSeriMesin, kapasitasCC);
    }

    // Memasang maksimal 4 ban
    public void setBan(Ban[] setBan) {

        if (setBan.length > 4) {
            System.out.println("Jumlah ban melebihi kapasitas!");
            return;
        }

        for (int i = 0; i < setBan.length; i++) {
            this.setBan[i] = setBan[i];
        }

        System.out.println("Ban berhasil dipasang.");
    }

    public void tampilkanSpesifikasi() {

        System.out.println("===== SPESIFIKASI MOBIL =====");
        System.out.println("Merk Mobil : " + merkMobil);
        System.out.println("Warna      : " + warna);

        System.out.println("\n-- Mesin --");
        mesin.tampilkanInfo();

        System.out.println("\n-- Ban --");
        for (int i = 0; i < setBan.length; i++) {

            if (setBan[i] != null) {
                System.out.print("Ban ke-" + (i + 1) + " : ");
                setBan[i].tampilkanInfo();
            }
        }
    }
}