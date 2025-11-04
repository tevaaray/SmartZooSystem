package visitor;
import animal.*;

// Concrete Visitor – health check
public class HealthCheckVisitor implements AnimalVisitor {
    private final StringBuilder report = new StringBuilder();

    @Override
    public void visitLion(Lion lion) {
        report.append(lion.getName()).append(": check teeth and claws.\n");
    }

    @Override
    public void visitElephant(Elephant elephant) {
        report.append(elephant.getName()).append(": check weight and ears.\n");
    }

    @Override
    public void visitPenguin(Penguin penguin) {
        report.append(penguin.getName()).append(": inspect feathers.\n");
    }

    public String getReport() { return report.toString(); }
}
