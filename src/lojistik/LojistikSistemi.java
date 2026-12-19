package lojistik;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class LojistikSistemi {
    private List<Arac> araclar;
    private Queue<Paket> paketKuyrugu;
    private List<Musteri> musteriler;
    private ILogger logger;

    public LojistikSistemi(ILogger logger) {
        this.logger = logger;
        this.araclar = new ArrayList<>();
        this.paketKuyrugu = new LinkedList<>();
        this.musteriler = new ArrayList<>();
    }

    public void musteriEkle(Musteri musteri) {
        musteriler.add(musteri);
    }

    public void aracEkle(Arac arac) {
        araclar.add(arac);
        // Araçlar kapasiteye göre küçükten büyüğe sıralanır: her paket, onu taşıyabilecek
        // en küçük araçla gönderilir. Böylece hafif paketler için kamyon boşuna yola çıkmaz.
        araclar.sort(Comparator.comparingDouble(Arac::getKapasite));
    }

    public void kuyrugaPaketEkle(Paket paket) {
        paketKuyrugu.offer(paket);
    }

    public void dagitimiBaslat() {
        logger.logYaz("SIMULASYON BASLADI");

        while (!paketKuyrugu.isEmpty()) {
            Paket paket = paketKuyrugu.poll();
            boolean teslimEdildi = false;

            logger.logYaz("\nYeni Paket Hedefi: " + paket.getHedefMusteri().getAd() + " | Icerik: " + paket.getIcerik() + " (" + paket.getAgirlik() + "kg)");

            for (Arac arac : araclar) {
                try {
                    arac.teslimatYap(paket);
                    teslimEdildi = true;
                    break; // Başarılı teslimat yapıldıysa diğer araçları deneme
                } catch (Exception e) {
                    logger.logYaz("   -> " + arac.getPlaka() + " denemesi basarisiz: " + e.getMessage());
                }
            }

            if (!teslimEdildi) {
                paket.setDurum(PaketDurumu.IPTAL_EDILDI);
                logger.logYaz("HATA: " + paket.getIcerik() + " icin hicbir arac uygun degil. Paket iptal edildi.");
            }
        }

        raporYazdir();
    }

    private void raporYazdir() {
        logger.logYaz("\n===== TESLIMAT RAPORU =====");
        for (Arac arac : araclar) {
            logger.logYaz(arac.getPlaka() + " -> " + arac.getTeslimatSayisi() + " teslimat gerceklestirdi.");
        }
        logger.logYaz("===== RAPOR SONU =====");
    }
}
