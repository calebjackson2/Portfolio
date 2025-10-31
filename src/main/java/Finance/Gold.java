package Finance;

public class Gold extends FixedAsset {
    private double weight;

    public Gold(double weight) {
        super("Gold", 0); // Set initial value to 0 for Gold
        this.weight = weight;
    }

    @Override
    public double getValue() {
        double baseValue = 0; // Set the base value for Gold
        return baseValue + (weight * 100);
    }

    @Override
    public String toString() {
        return "Gold{" +
                "weight=" + weight +
                '}';
    }
}
