package TugasPraktikum;

public class Demo {
    public static void main(String[] args) {

        Flashlight flashlight1 = new Flashlight();
        flashlight1.setDetails("LI-Flash", 920, 250,  (float)1.5, "Lithium-ion", "Micro type");
        flashlight1.switchOnOff("on");
        flashlight1.switchLightColor("purple"); // percobaan color not found
        flashlight1.switchMode("laser");
        flashlight1.switchBrightness("low");

        flashlight1.printInfo();

        
        Guitar gitar1 = new Guitar();
        gitar1.setDetails("Fender", 700, 305, "brown", "acoustic", "nylon", "dreadnought", 6, 20);
        gitar1.changeStringType("acoustic steel string");
        gitar1.tuneString(3, (float) 196.01);
        gitar1.playChord("F#m");
        gitar1.tuneString(1, (float) 350.45);
        gitar1.printInfo();


        MeasurementTool tool1 = new MeasurementTool();
        tool1.setDetails("Butterfly", 35, 5);
        tool1.convertUnit("farenheit");
        tool1.calibrate();
        tool1.printInfo();


        Ruler ruler1 = new Ruler();
        ruler1.setDetails("Butterfly", 100, 10);
        ruler1.setMaximumMeasurement(90);
        ruler1.addUnitOfLength("m");
        ruler1.measureCoordinates(1, -7, 2, 9);
        ruler1.printInfo();

        ruler1.calibrate();
        ruler1.printInfo();


        Watch watch1 = new Watch();
        watch1.setDetails("Rolex", 10, 5);
        watch1.setAlarm(5, 4, 10);
        watch1.turnOnOfWatch("on");

        watch1.setAlarm(2, 8, 15);
        watch1.countTime(5, 30, 20, 2, 39, 48);
        watch1.printInfo();
    }
}
