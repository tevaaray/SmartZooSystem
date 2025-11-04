package animal;
import visitor.AnimalVisitor;

// Concrete Element
public class Penguin implements Animal {
    private final String name;
    private final String origin;

    public Penguin(String name, String origin) {
        this.name = name;
        this.origin = origin;
    }

    @Override
    public void accept(AnimalVisitor visitor) {
        visitor.visitPenguin(this);
    }

    public String getName() { return name; }
    public String getOrigin() { return origin; }
}
