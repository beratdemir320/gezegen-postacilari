package gezegenpostacilari;

public final class Sabitler {

    private Sabitler() {
    }

    // maliyetlerin hepsi burada, değiştirmek gerekirse sadece burası değişiyor
    public static final int DUZ_MALIYET = 1;

    public static final int TOZ_MALIYET = 2;
    public static final int TOZ_UCAN_MALIYET = 1;

    public static final int KAYA_MALIYET = 3;
    public static final int KAYA_ATLAMA_MALIYET = 2;
    public static final int KAYA_UCAN_MALIYET = 1;

    public static final int GOL_UCAN_MALIYET = 1;

    public static final int BUZ_MALIYET = 2;
    public static final int BUZ_KAYMA_MALIYET = 1;
    public static final int BUZ_UCAN_MALIYET = 1;

    public static final int TESLIM_MALIYET = 1;

    public static final int LAV_MALIYET = 5;
    public static final int LAV_UCAN_MALIYET = 2;

    public static final int ILERI_EN_AZ = 1;
    public static final int ILERI_EN_FAZLA = 99;
    public static final int ROBOT_EN_KUCUK_NO = 1;
    public static final int ROBOT_EN_BUYUK_NO = 9;
}
