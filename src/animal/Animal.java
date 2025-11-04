package animal;
import visitor.AnimalVisitor;

// Common interface for all animals
public interface Animal {
    void accept(AnimalVisitor visitor);
}
