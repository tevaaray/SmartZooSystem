package animal;
import visitor.AnimalVisitor;

// Concrete Element
public class Lion implements Animal {
    private final String name;
    private final int age;

    public Lion(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public void accept(AnimalVisitor visitor) {
        visitor.visitLion(this);
    }

    public String getName() { return name; }
    public int getAge() { return age; }
}
