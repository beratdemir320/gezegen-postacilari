package gezegenpostacilari;

public class DosyaHatasiException extends Exception {

    private static final long serialVersionUID = 1L;

    private final int satirNo;
    private final String neden;

    public DosyaHatasiException(int satirNo, String neden) {
        super(satirNo + ". satir: " + neden);
        this.satirNo = satirNo;
        this.neden = neden;
    }

    public int getSatirNo() {
        return satirNo;
    }

    public String getNeden() {
        return neden;
    }
}
