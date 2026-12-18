interface Shippable {
    String ship();
}

public class PhysicalOrder implements Shippable {
    @Override
    public String ship() {
        return "Physical order shipped";
    }
}
