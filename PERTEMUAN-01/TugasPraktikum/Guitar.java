package TugasPraktikum;

public class Guitar {
    private float length, width;
    private String color, type, stringType, bodyType, brand;

    private int numOfStrings, numOfFrets;
    private Boolean isTuned;

    private float pegFrequency[];

    public void setDetails(String brandName, float length, float width, String color,
        String type, String stringType, String bodyType, int numOfStrings, int numOfFrets) {
        this.brand = brandName;
        this.length = length;
        this.width = width;
        this.color = color;
        this.type = type;
        this.stringType = stringType;
        this.bodyType = bodyType;
        this.numOfStrings = numOfStrings;
        this.numOfFrets = numOfFrets;

        isTuned = false;
        this.pegFrequency = new float[numOfStrings];
    }
    
    public void changeStringType(String newStringType) {
        if (newStringType.equalsIgnoreCase(stringType)) {
            System.out.println("The string type is already " + stringType + "!");
            return;
        }
        
        this.stringType = newStringType;
    }
    
    public void tuneString(int selectedPeg, float targetFrequency) {
        Boolean tuneAll = true;

        for (int i = 0; i < pegFrequency.length; i++) {
            if (i == (selectedPeg - 1)) {
                pegFrequency[i] = targetFrequency;
            }

            if (pegFrequency[i] == 0) {
                tuneAll = false;
            }
        }

        System.out.println("The " + selectedPeg + (selectedPeg == 1 ? "st" : (selectedPeg == 2) ? "nd" :
        (selectedPeg == 3) ? "rd" : "th") + " peg is tuned to " + targetFrequency + " hertz (Hz)");
        
        if (tuneAll) {
            System.out.println("You've tuned all the strings!"); // dikatakan tuned ketika semua string
                                                                    // diubah frequencynya (meski tak sesuai)
            isTuned = true;
        }
    }

    public void playChord(String chordName) {
        System.out.println("Chord " + chordName + " is played!");
    }

    public void printInfo() {
        System.out.println("\n=== GUITAR INFORMATION ===");

        System.out.println("Brand               : " + brand);
        System.out.println("Tuned               : " + (isTuned ? "Yes" : "No"));
        System.out.println("Length              : " + length + " mm");
        System.out.println("Brand               : " + width + " mm");
        System.out.println("Color               : " + color);
        System.out.println("Type                : " + type);
        System.out.println("String type         : " + stringType);
        System.out.println("Body type           : " + bodyType);
        System.out.println("Number of strings   : " + numOfStrings);
        System.out.println("Number of frets     : " + numOfFrets);

        System.out.println("Extra information\n");

        System.out.println("Peg's frequency");
        for (int i = 0; i < numOfStrings; i++) {
            System.out.println((i + 1) + (i == 1 ? "st" : (i == 2) ? "nd" : (i == 3) ?
            "rd" : "th") + " peg : " + pegFrequency[i] + " hertz (Hz)");
        }

        System.out.println();
    }
}