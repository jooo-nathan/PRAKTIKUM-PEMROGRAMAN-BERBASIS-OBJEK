package TugasPraktikum;

public class Watch extends MeasurementTool{

    Boolean isOn = false;

    void setAlarm(int hours, int minutes, int seconds) {
        if (isOn) {
            System.out.println("\nThe alarm will ring after " + hours + " hour(s), " + minutes + " minute(s), and " + seconds + " second(s).");
        }
        else {
            System.out.println("\nThe watch has not been turned on yet. Turn it on first to use alarm.");
        }
    }
    
    void turnOnOfWatch(String newState) {
        if ((isOn && newState.equalsIgnoreCase("on")) || (!isOn && newState.equalsIgnoreCase("off"))) {
            System.out.println("\nThe watch is already " + (isOn ? "on" : "off") + ". Nothing changed!");
        }
        else {
            if (newState.equalsIgnoreCase("on")) {
                isOn = true;
            }
            else if (newState.equalsIgnoreCase("off")) {
                isOn = false;
            }
            else {
                System.out.println("\nUnknown state! Re-enter your state!");
            }
        }
    }

    void countTime(int aH, int aM, int aS, int bH, int bM, int bS) {

        if (isOn) {

            int hRes, mRes, sRes;
    
            hRes = Math.abs(aH - bH);
            mRes = Math.abs(aM - bM);
            sRes = Math.abs(aS - bS);
    
            System.out.println("\nThe result is : " + hRes + " hour(s), " + mRes + " minute(s), and " + sRes + " second(s)");
        }
        else {
            System.out.println("\nThe watch has not been turned on yet. Turn it on first to use alarm.");
        }
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("State           : " + (isOn ? "On" : "Off"));
    }
}
