package lojistik;

public class Konum {
    private int x;
    private int y;

    public Konum(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public double mesafeHesapla(Konum hedef) {
        return Math.sqrt(Math.pow(hedef.getX() - this.x, 2) + Math.pow(hedef.getY() - this.y, 2));
    }

    public int getX() { return x; }
    public int getY() { return y; }
}
