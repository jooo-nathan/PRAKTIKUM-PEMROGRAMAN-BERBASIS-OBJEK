public class Loker {
    private int nomor;
    private Membership pemakai;

    public Loker() {

    }

    public Loker(int nomor) {
        this.nomor = nomor;
    }

    public void sewa(Membership ms) {
        this.pemakai = ms;
    }

    public Boolean isKosong() {
        
    }

    public Membership getPemakai() {
        return pemakai;
    }
}
