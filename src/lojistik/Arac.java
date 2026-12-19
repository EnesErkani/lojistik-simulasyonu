package lojistik;

public abstract class Arac {
    protected String plaka;
    protected double kapasite;
    protected double yakit;
    protected double hiz;
    protected Konum mevcutKonum;
    protected ILogger logger;
    protected int teslimatSayisi;

    public Arac(String plaka, double kapasite, double yakit, double hiz, Konum mevcutKonum, ILogger logger) {
        this.plaka = plaka;
        this.kapasite = kapasite;
        this.yakit = yakit;
        this.hiz = hiz;
        this.mevcutKonum = mevcutKonum;
        this.logger = logger;
    }

    public String getPlaka() { return plaka; }
    public double getKapasite() { return kapasite; }
    public int getTeslimatSayisi() { return teslimatSayisi; }

    public void yakitIkmal() {
        yakit = 100;
        logger.logYaz(plaka + " yakit ikmali yapti. Mevcut yakit: " + yakit);
    }

    protected void kapasiteKontrol(Paket paket) throws KapasiteAsimiException {
        if (paket.getAgirlik() > kapasite) {
            throw new KapasiteAsimiException("Paket agirligi (" + paket.getAgirlik() + "kg) kapasiteyi asti.");
        }
    }

    protected void hareketEt(double mesafe) {
        double kalanMesafe = mesafe;
        while (kalanMesafe > yakit) {
            kalanMesafe -= yakit;
            yakit = 0;
            logger.logYaz(plaka + " yakiti bitti. Yolda ikmal yapiliyor...");
            yakitIkmal();
        }
        yakit -= kalanMesafe;
    }

    public abstract void teslimatYap(Paket paket) throws Exception;
}
