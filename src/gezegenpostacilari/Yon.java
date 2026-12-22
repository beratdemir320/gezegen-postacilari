package gezegenpostacilari;

public enum Yon {

    DOGU(1, 0, "E"),
    GUNEY(0, 1, "S"),
    BATI(-1, 0, "W"),
    KUZEY(0, -1, "N");

    private final int dx;
    private final int dy;
    private final String harf;

    Yon(int dx, int dy, String harf) {
        this.dx = dx;
        this.dy = dy;
        this.harf = harf;
    }

    public int getDx() {
        return dx;
    }

    public int getDy() {
        return dy;
    }

    public String getHarf() {
        return harf;
    }

    public Yon sagdakiYon() {
        Yon[] yonler = values();
        return yonler[(ordinal() + 1) % yonler.length];
    }

    public Yon soldakiYon() {
        Yon[] yonler = values();
        return yonler[(ordinal() + yonler.length - 1) % yonler.length];
    }
}
