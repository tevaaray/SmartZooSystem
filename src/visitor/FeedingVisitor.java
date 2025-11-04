package visitor;
import animal.*;

// Concrete Visitor – feeding
public class FeedingVisitor implements AnimalVisitor {
    private final StringBuilder log = new StringBuilder();

    @Override
    public void visitLion(Lion lion) {
        log.append("Feed ").append(lion.getName()).append(" with meat.\n");
    }

    @Override
    public void visitElephant(Elephant elephant) {
        log.append("Feed ").append(elephant.getName()).append(" with fruits.\n");
    }

    @Override
    public void visitPenguin(Penguin penguin) {
        log.append("Feed ").append(penguin.getName()).append(" with fish.\n");
    }

    public String getLog() { return log.toString(); }
}
