public class MemberBasic extends Membership {

    public MemberBasic(String kode, String namaMember, int bulan) {
        super(kode, namaMember, bulan);

    }

    @Override 
    public int hitungIuran() {
        return (super.hitungIuran() + 50000);
    }

    public String getJenis() {
        return "Basic";
    }
}

