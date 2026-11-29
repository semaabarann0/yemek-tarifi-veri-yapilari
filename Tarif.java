public class Tarif {
    private int id;
    private String ad;
    private String kategori;
    private int sureDakika;
    private String malzemeler;

    public Tarif(int id, String ad, String kategori, int sureDakika, String malzemeler) {
        this.id = id;
        this.ad = ad;
        this.kategori = kategori;
        this.sureDakika = sureDakika;
        this.malzemeler = malzemeler;
    }

    public int getId() {
        return id;
    }

    public String getAd() {
        return ad;
    }

    public String getKategori() {
        return kategori;
    }

    public int getSureDakika() {
        return sureDakika;
    }

    public String getMalzemeler() {
        return malzemeler;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public void setSureDakika(int sureDakika) {
        this.sureDakika = sureDakika;
    }

    public void setMalzemeler(String malzemeler) {
        this.malzemeler = malzemeler;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + ad + " (" + kategori + ", " + sureDakika + " dk) - Malzemeler: " + malzemeler;
    }
}