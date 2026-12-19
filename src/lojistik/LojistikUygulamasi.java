package lojistik;

public class LojistikUygulamasi{


    public static void main(String[] args) {

    	try {
            ILogger logger = new KonsolLogYazici();
            LojistikSistemi sistem = new LojistikSistemi(logger);
            Konum merkez = new Konum(0, 0);

            // Müşteriler oluşturuluyor ve sisteme ekleniyor
            Musteri ali = new Musteri(1, "Ali Kaya", new Konum(30, 40), true);
            Musteri zeynep = new Musteri(2, "Zeynep Demir", new Konum(100, 200), false);
            Musteri murat = new Musteri(3, "Murat Aslan", new Konum(50, 15), false);

            sistem.musteriEkle(ali);
            sistem.musteriEkle(zeynep);
            sistem.musteriEkle(murat);

            // Araçlar sisteme ekleniyor
            sistem.aracEkle(new Kamyon("42EE16", merkez, logger));
            sistem.aracEkle(new Drone("DRN1907", merkez, logger));
            sistem.aracEkle(new Motor("19FB07", merkez, logger));

            // Paketler oluşturuluyor
            sistem.kuyrugaPaketEkle(new Paket(14.5, "Televizyon", ali));
            sistem.kuyrugaPaketEkle(new Paket(3, "Kitap Seti", zeynep));
            sistem.kuyrugaPaketEkle(new Paket(60, "Buzdolabi", ali));
            sistem.kuyrugaPaketEkle(new Paket(2, "Kulaklik", murat));
            sistem.kuyrugaPaketEkle(new Paket(12, "Yazici", zeynep));
            sistem.kuyrugaPaketEkle(new Paket(120, "Koltuk Takimi", zeynep));

            // Dağıtım başlatılıyor
            sistem.dagitimiBaslat();

        } catch (Exception e) {
            System.out.println("Beklenmeyen kritik hata: " + e.getMessage());
        }
    }
}
