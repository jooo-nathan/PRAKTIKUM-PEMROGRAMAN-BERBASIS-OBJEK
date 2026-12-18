package TugasPraktikum;

public class Flashlight {
    private float length, width, runtime; // length and width in mm, runtime in hours
    private String color, mode, brightness, brand, batteryType, chargeInputType;

    private final String colors[] = {"red", "blue", "green", "white", "yellow"};
    private final String modes[] = {"normal", "strobe", "laser", "ultraviolet"}; 
    private final String brightnesses[] = {"high", "medium", "low"};  // misalkan hanya diperbolehkan memilih beberapa pilihan ini saja

    private Boolean isOn = false;

    public void setDetails(String brandName, float length, float width, float runtime, String batteryType, String chargeInputType) {
        this.brand = brandName;
        this.length = length;
        this.width = width;
        this.runtime = runtime;
        this.batteryType = batteryType;
        this.chargeInputType = chargeInputType;
    }

    public void switchOnOff(String newState) {
        if (newState.equalsIgnoreCase("on")) {
            if (isOn) {
                System.out.println("Already on");
            }
            else {
                isOn = true;
                System.out.println("Turned on!");
            }
        }
        else if (newState.equalsIgnoreCase("off")) {
            if (!isOn) {
                System.out.println("Already off");
            }
            else {
                isOn = false;
                System.out.println("Turned off!");
            }
        }
        else {
            System.out.println("Unknown input! Use 'on' or 'off' to switch!");
        }
    }

    public void switchMode(String mode) {
        if (mode.equalsIgnoreCase(this.mode)) {
            System.out.println("Mode is already set to " + mode);
            return;
        }
        
        for (String availableMode : modes) {
            if (mode.equalsIgnoreCase(availableMode)) {
                this.mode = availableMode;
                System.out.println("Mode changed to " + availableMode + "!");
                
                return;
            }
        }

        System.out.println("Sorry! Mode is not found.");
    }
    
    public void switchLightColor(String color) {
        if (color.equalsIgnoreCase(this.color)) {
            System.out.println("Color is already set to " + color);
            return;
        }
        
        for (String availableColor : colors) {
            if (color.equalsIgnoreCase(availableColor)) {
                this.color = availableColor;
                System.out.println("Color changed to " + availableColor + "!");
                
                return;
            }
        }

        System.out.println("Sorry! Color is not found.");
    }

    public void switchBrightness(String brightness) {
        if (brightness.equalsIgnoreCase(this.brightness)) {
            System.out.println("Brightness is already at " + brightness + " level");
            return;
        }
        
        for (String availableBrightness : brightnesses) {
            if (brightness.equalsIgnoreCase(availableBrightness)) {
                this.brightness = availableBrightness;
                System.out.println("Brightness changed to " + availableBrightness + "!");
                
                return;
            }
        }

        System.out.println("Sorry! Brightness is not found.");
    }

    public void printInfo() {
        System.out.println("\n=== FLASHLIGHT INFORMATION ===");
        System.out.println("Brand               : " + brand);
        System.out.println("Status              : " + (isOn ? "On" : "Off"));
        System.out.printf("Length              : %.2f mm\n", length);
        System.out.printf("Width               : %.2f mm\n", width);
        System.out.printf("Runtime             : %.2f hours at full-charged\n", runtime);
        System.out.println("Mode                : " + mode);
        System.out.println("Brightness level    : " + brightness);
        System.out.println("Battery type        : " + batteryType);
        System.out.println("Charge input type   : " + chargeInputType);
        System.out.println();
    }
}

