package TugasPraktikum;

public class MeasurementTool {

    private float length, width;

    public float currentReadValue;
    public int maximumMeasurement;
    public String unitOfLength = "";
    private String brand;

    public void setDetails(String brandName, float length, float width) {
        this.brand = brandName;
        this.length = length;
        this.width = width;
    }

    public void convertUnit(String newUnitOfLength) {
        if (this.unitOfLength.equalsIgnoreCase(newUnitOfLength)) {
            System.out.println("The unit is still the same. Nothing changed.");
        }
        else {
            this.unitOfLength = newUnitOfLength;
        }
    }

    public void calibrate() {
        this.currentReadValue = 0;
    }

    public void printInfo() {
        System.out.println("\n=== RULER INFORMATION ===\n");

        System.out.println("Brand               : " + brand);
        System.out.println("Length              : " + length);
        System.out.println("Width               : " + width);
        System.out.println("Unit of length      : " + unitOfLength);
    }
}

