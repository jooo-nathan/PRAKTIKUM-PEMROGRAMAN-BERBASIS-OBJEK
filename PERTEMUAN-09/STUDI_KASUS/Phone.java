public abstract class Phone {
    protected String phoneNumber;

    public void setPhoneNumber(String phoneNumber) {

    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public abstract void call(String callNumber);
    public abstract void endCall();
}
