package lojistik;

public class Drone extends Arac {
    public Drone(String plaka, Konum konum, ILogger logger) {
        super(plaka, 5, 100, 90, konum, logger);
    }

    @Override
    public void teslimatYap(Paket paket) throws Exception {
        kapasiteKontrol(paket);

        if (paket.getAgirlik() >= 5) {
            throw new AgirPaketException("Drone 5 kg ve ustunu tasiyamaz.");
        }

        paket.setDurum(PaketDurumu.YOLDA);
        double mesafe = mevcutKonum.mesafeHesapla(paket.getHedefMusteri().getKonum());

        hareketEt(mesafe);
        mevcutKonum = paket.getHedefMusteri().getKonum();
        paket.setDurum(PaketDurumu.TESLIM_EDILDI);
        teslimatSayisi++;

        logger.logYaz("[DRONE] " + paket.getIcerik() + " teslim edildi. Kat edilen mesafe: " + String.format("%.2f", mesafe));
    }
}
