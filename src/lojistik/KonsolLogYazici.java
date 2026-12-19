package lojistik;

public class KonsolLogYazici implements ILogger {
    @Override
    public void logYaz(String mesaj) {
        System.out.println("[SISTEM] " + mesaj);
    }
}
