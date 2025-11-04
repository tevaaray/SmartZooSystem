package animal;
import visitor.AnimalVisitor;

// Concrete Element
public class Elephant implements Animal {
    private final String name;
    private final double weightTons;

    public Elephant(String name, double weightTons) {
        this.name = name;
        this.weightTons = weightTons;
    }

    @Override
    public void accept(AnimalVisitor visitor) {
        visitor.visitElephant(this);
    }

    public String getName() { return name; }
    public double getWeightTons() { return weightTons; }
}
