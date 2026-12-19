package lojistik;

public class Musteri {
    private int id;
    private String ad;
    private Konum konum;
    private boolean darSokakMi;

    public Musteri(int id, String ad, Konum konum, boolean darSokakMi) {
        this.id = id;
        this.ad = ad;
        this.konum = konum;
        this.darSokakMi = darSokakMi;
    }

    public int getId() { return id; }
    public String getAd() { return ad; }
    public Konum getKonum() { return konum; }
    public boolean isDarSokakMi() { return darSokakMi; }
}
