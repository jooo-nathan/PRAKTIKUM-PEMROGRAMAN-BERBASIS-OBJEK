public class GymTest {
    public static void main(String[] args) {

        Gym gym = new Gym("Fit Center", 10);

        PersonalTrainer pt = new PersonalTrainer("Coach Bayu", "Strength");

        MemberBasic mb = new MemberBasic("GYM-01", "Rara", 3);
        MemberPremium mp = new MemberPremium("GYM-02", "Tegar", 5, true);
        
        
    }
}
