package TugasPraktikum;

public class Ruler extends MeasurementTool{    
    
    public void measureCoordinates(int ax, int ay, int bx, int by) { // misal satuan cm
        
        float res;

        if (ax == bx) {
            if (ay == by) {
                System.out.println("It's a dot. Can not measure 2 dots at the same coordinates!");
                res = 0;
            }
            else {
                res = Math.abs(ay - by);
            }
        }
        else if (ay == by) {
            res = Math.abs(ax - bx);
        }
        else {
            res = (float) Math.sqrt(((ax - bx) * (ax - bx)) + ((ay - by) * (ay - by)));
        }

        if (res > super.maximumMeasurement) {
            System.out.println("You can not use this ruler to measure a length greater than this ruler's maximum measurement!");
            super.currentReadValue = -1; // -1 artinya error
        }
        else {
            super.currentReadValue = res;
        }
    }

    public void addUnitOfLength(String newUnitOfLength) {
        this.unitOfLength = newUnitOfLength;
    }

    public void setMaximumMeasurement(int maximumMeasurement) {
        super.maximumMeasurement = maximumMeasurement;
    }

    public void displayResult() {
        System.out.println("Your last measurement is : " + super.currentReadValue);
    }

    @Override 
    public void printInfo() {
        super.printInfo();
        displayResult();
    }
}

