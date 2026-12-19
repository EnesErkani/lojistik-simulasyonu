package lojistik;

public class Kamyon extends Arac {
    public Kamyon(String plaka, Konum konum, ILogger logger) {
        super(plaka, 2000, 100, 50, konum, logger);
    }

    @Override
    public void teslimatYap(Paket paket) throws Exception {
        kapasiteKontrol(paket);

        if (paket.getHedefMusteri().isDarSokakMi()) {
            throw new DarSokakException("Kamyon dar sokaga giremez.");
        }

        paket.setDurum(PaketDurumu.YOLDA);
        double mesafe = mevcutKonum.mesafeHesapla(paket.getHedefMusteri().getKonum());

        hareketEt(mesafe);
        mevcutKonum = paket.getHedefMusteri().getKonum();
        paket.setDurum(PaketDurumu.TESLIM_EDILDI);
        teslimatSayisi++;

        logger.logYaz("[KAMYON] " + paket.getIcerik() + " teslim edildi. Kat edilen mesafe: " + String.format("%.2f", mesafe));
    }
}
