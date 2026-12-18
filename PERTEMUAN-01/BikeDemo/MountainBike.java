package BikeDemo;

public class MountainBike extends RoadBike{
    private float suspensionAirPressure; // satuan PSI
    
    public void setSuspensionAirPressure(float pressure) {
        suspensionAirPressure = pressure;
    }
    
    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Suspension air pressure : " + suspensionAirPressure + " PSI");
    }
}
