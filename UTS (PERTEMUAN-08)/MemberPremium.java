public class MemberPremium extends Membership {
    private boolean aksesSauna;

    public MemberPremium(String kode, String namaMember, int bulan, Boolean aksesSauna) {
        super(kode, namaMember, bulan);
        this.aksesSauna = aksesSauna;
    }

    @Override 
    public int hitungIuran() {

        int total = 350000*super.bulan;
        if (super.bulan >= 6) {
            total -= (total * 0.2);
        }
        return total;
    }

    public String getJenis() {
        return "Premium";
    }
}
