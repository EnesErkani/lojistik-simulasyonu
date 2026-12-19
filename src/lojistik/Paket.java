package lojistik;

public class Paket {
    private double agirlik;
    private String icerik;
    private PaketDurumu durum;
    private Musteri hedefMusteri;

    public Paket(double agirlik, String icerik, Musteri hedefMusteri) {
        this.agirlik = agirlik;
        this.icerik = icerik;
        this.hedefMusteri = hedefMusteri;
        this.durum = PaketDurumu.HAZIRLANIYOR;
    }

    public double getAgirlik() { return agirlik; }
    public String getIcerik() { return icerik; }
    public PaketDurumu getDurum() { return durum; }
    public void setDurum(PaketDurumu durum) { this.durum = durum; }
    public Musteri getHedefMusteri() { return hedefMusteri; }
}
