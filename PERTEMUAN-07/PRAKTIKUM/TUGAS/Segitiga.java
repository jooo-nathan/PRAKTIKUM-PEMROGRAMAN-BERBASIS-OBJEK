public class Segitiga {
    private int sudut;

    public int totalSudut(int sudutA) { //mencari sisa sudut selain A
        sudut = 180 - sudutA;
        return sudut;
    }

    public int totalSudut(int sudutA, int sudutB) { //mencari sisa sudut selain A dan B (mencari C)
        sudut = 180 - (sudutA + sudutB);
        return sudut;
    }

    public int keliling(int sisiA, int sisiB, int sisiC) {
        int keliling = sisiA + sisiB + sisiC;
        return keliling;
    }
    
    public double keliling(int sisiA, int sisiB) {
        double sisiAD = sisiA;
        double sisiBD = sisiB;
        double c = Math.sqrt((sisiAD * sisiAD) + (sisiBD * sisiBD));
        
        double keliling = sisiAD + sisiBD + c;
        return keliling;
    }

    public static void main(String[] args) {
        Segitiga s = new Segitiga();

        System.out.println(s.totalSudut(12)); // sisa total sudut selain A
        System.out.println(s.totalSudut(90, 40));
        System.out.println(s.keliling(20, 80, 40));
        System.out.println(s.keliling(3, 4));
    }
}


