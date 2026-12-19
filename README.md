# Lojistik Dağıtım Simülasyonu

Kamyon, motosiklet ve drone'dan oluşan bir filoyla paket teslimatını simüle eden bir Java konsol uygulaması. Paketler bir kuyruğa (FIFO) alınır, her paket onu taşıyabilecek en küçük araca verilir, uygun araç yoksa paket iptal edilir. Simülasyon sonunda her aracın teslimat sayısı raporlanır.

Bursa Teknik Üniversitesi, Bilgisayar Mühendisliği 2. sınıf, Java ile nesneye yönelik programlama projesi (2025-2026 Bahar).

## Kullanılan OOP kavramları

| Kavram | Nerede |
|---|---|
| Soyut sınıf ve kalıtım | `Arac` soyut sınıfından türeyen `Kamyon`, `Motor`, `Drone` |
| Polimorfizm | Her araç `teslimatYap()` metodunu kendi kurallarıyla uygular, sistem hepsini `Arac` olarak çağırır |
| Arayüz | `ILogger` ve onu uygulayan `KonsolLogYazici` (çıktı yeri değiştirilebilir) |
| Enum | `PaketDurumu`: Hazırlanıyor, Yolda, Teslim Edildi, İptal Edildi |
| Özel exception'lar | `KapasiteAsimiException`, `AgirPaketException`, `DarSokakException` |
| Koleksiyonlar | Paket kuyruğu için `Queue` (`LinkedList`), araçlar için `List` |
| Kapsülleme | Tüm alanlar `private`/`protected`, erişim getter'larla |

```mermaid
classDiagram
    class Arac {
        <<abstract>>
        #plaka
        #kapasite
        #yakit
        +teslimatYap(Paket)*
        #hareketEt(mesafe)
    }
    Arac <|-- Kamyon
    Arac <|-- Motor
    Arac <|-- Drone
    class ILogger {
        <<interface>>
        +logYaz(mesaj)
    }
    ILogger <|.. KonsolLogYazici
    LojistikSistemi o-- Arac
    LojistikSistemi o-- Paket
    Paket --> Musteri
    Paket --> PaketDurumu
    Musteri --> Konum
```

## Araç kuralları

| Araç | Kapasite | Kural |
|---|---|---|
| Drone | 5 kg | 5 kg ve üstünü taşıyamaz |
| Motor | 50 kg | 10 kg'dan ağır pakette hızı %20 düşer |
| Kamyon | 2000 kg | Dar sokağa giremez |

Mesafe, iki konum arasındaki Öklid uzaklığıdır. Yakıtı yolda biten araç ikmal yapıp yoluna devam eder.

## Çalıştırma

Java 11 veya üstü gerekir.

```bash
javac -d out src/lojistik/*.java
java -cp out lojistik.LojistikUygulamasi
```

Eclipse veya IntelliJ'de `src` klasörünü kaynak klasörü olarak açıp `LojistikUygulamasi` sınıfını çalıştırmak da yeterli.

Çıktının sonu:

```
[SISTEM] [KAMYON] Koltuk Takimi teslim edildi. Kat edilen mesafe: 223.61
[SISTEM]
===== TESLIMAT RAPORU =====
[SISTEM] DRN1907 -> 2 teslimat gerceklestirdi.
[SISTEM] 19FB07 -> 2 teslimat gerceklestirdi.
[SISTEM] 42EE16 -> 1 teslimat gerceklestirdi.
[SISTEM] ===== RAPOR SONU =====
```

## Ders tesliminden sonra yapılan değişiklikler

- Teslim edilen sürümdeki tüm sınıflar tek bir dosyadaydı. Her sınıf kendi dosyasına ayrıldı.
- Teslim edilen sürümde her paket önce kamyona deneniyordu. Bu yüzden 3 kg'lık bir paket bile kamyonla gidiyor, drone hiç kullanılmıyordu. Artık araçlar kapasiteye göre sıralanıyor ve her paket onu taşıyabilecek en küçük araca veriliyor.
- Örnek senaryoya kamyonun da kullanıldığı bir paket eklendi, müşteri adları kurgusal adlarla değiştirildi.

## Geliştirici

Enes Erkani
