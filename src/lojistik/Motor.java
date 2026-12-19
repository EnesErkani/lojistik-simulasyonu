package lojistik;

public class Motor extends Arac {
    public Motor(String plaka, Konum konum, ILogger logger) {
        super(plaka, 50, 100, 75, konum, logger);
    }

    @Override
    public void teslimatYap(Paket paket) throws Exception {
        kapasiteKontrol(paket);
        double anlikHiz = hiz;

        if (paket.getAgirlik() > 10) {
            anlikHiz *= 0.8;
            logger.logYaz(plaka + " agir paket tasiyor, motor hizi %20 azaltildi.");
        }

        paket.setDurum(PaketDurumu.YOLDA);
        double mesafe = mevcutKonum.mesafeHesapla(paket.getHedefMusteri().getKonum());

        hareketEt(mesafe);
        mevcutKonum = paket.getHedefMusteri().getKonum();
        paket.setDurum(PaketDurumu.TESLIM_EDILDI);
        teslimatSayisi++;

        double sure = mesafe / anlikHiz;
        logger.logYaz("[MOTOR] " + paket.getIcerik() + " teslim edildi. Sure: " + String.format("%.2f", sure) + " saat.");
    }
}
