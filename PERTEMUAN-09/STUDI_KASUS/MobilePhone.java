public class MobilePhone extends Phone {
    @Override 
    public void call(String callNumber) {
        System.out.println("MobilePhone menelpon ke : " + callNumber);
    }

    @Override 
    public void endCall() {
        System.out.println("MobilePhone mengakhiri panggilan");
    }
}
