public class Ban{
    private String merk;
    private int ukuranRing;
    
    public Ban(String merk, int ukuranRing) {
        this.merk = merk;
        this.ukuranRing = ukuranRing;
        System.out.println("Ban " + merk + " Ring" + ukuranRing + " berhasil dibuat di pabrik komponen.");
    }
    //Getter 
    public String getMerk() {
        return merk;
    }

     public int getUkuranRing() {
        return ukuranRing;
    }
    //Setter 
    public void setMerk(String merk) {
        this.merk = merk;
    }
 
    public void setUkuranRing(int ukuranRing) {
        this.ukuranRing = ukuranRing;
    }

     public void tampilkanInfo() {
        System.out.println("Ban: " + merk + " | Ring-" + ukuranRing);
    }
}