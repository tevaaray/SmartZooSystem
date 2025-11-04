package visitor;
import animal.*;

// Visitor interface
public interface AnimalVisitor {
    void visitLion(Lion lion);
    void visitElephant(Elephant elephant);
    void visitPenguin(Penguin penguin);
}
