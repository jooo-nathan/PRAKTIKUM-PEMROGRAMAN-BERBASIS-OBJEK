package BikeDemo;
public class BikeDemo {
    public static void main(String[] args) {
        Bike mountainBike1 = new Bike();
        Bike mountainBike2 = new Bike();
        Bike mountainBike3 = new Bike();

        RoadBike roadBike1 = new RoadBike();
        MountainBike mountBike1 = new MountainBike();

        //Perbaikan letak gearChanges dan speedAcceleration yang terbalik
        mountainBike1.setBrand("Trek");
        mountainBike1.gearChanges(2);
        mountainBike1.speedAcceleration(10);
        mountainBike1.printInfo();

        mountainBike2.setBrand("Giant");
        mountainBike2.gearChanges(3);
        mountainBike2.speedAcceleration(20);
        mountainBike2.printInfo();

        //Percobaan invalid gear
        mountainBike3.setBrand("Polygami");
        mountainBike3.gearChanges(9);
        mountainBike3.speedAcceleration(30);
        mountainBike3.printInfo();

        //Percobaan speed 0
        System.out.println("--------------------");
        mountainBike3.gearChanges(3);
        mountainBike3.speedDeceleration(40);    // 30-40 = -10
        mountainBike3.printInfo();                        // -10 < 0 -> speed = 0

        //Percobaan speed melebihi kemampuan gear | Gear saat ini : 3 -> Kemampuan : 25
        System.out.println("--------------------");
        mountainBike3.speedAcceleration(30);    // Maksimum gear 3 : 25
        mountainBike3.printInfo(); // Speed tercetak sesuai nilai maximum di gear tersebut (3)                          
    
        // -------------------------------------------------------------------------------------
        System.out.println("--------------------");
        roadBike1.setBrand("Specialized");
        roadBike1.setTireWidth(25);
        roadBike1.gearChanges(4);
        roadBike1.speedAcceleration(15);
        roadBike1.printInfo();

        // -------------------------------------------------------------------------------------
        System.out.println("--------------------");
        mountBike1.setBrand("M-Bike404");
        mountBike1.gearChanges(6);
        mountBike1.speedAcceleration(50);
        mountBike1.setTireWidth(40);
        mountBike1.setSuspensionAirPressure((float) 81.4);
        mountBike1.printInfo();


    }
}

