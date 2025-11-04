// Visitor Pattern: Smart Zoo System

public class ZooVisitor {
    public static void main(String[] args) {
        Lion lion = new Lion("Simba", 5);
        Elephant elephant = new Elephant("Elly", 4.8);
        Penguin penguin = new Penguin("Pororo", "Antarctica");

        FeedingVisitor feeding = new FeedingVisitor();
        HealthCheckVisitor health = new HealthCheckVisitor();

        System.out.println("=== Feeding Visitor ===");
        lion.accept(feeding);
        elephant.accept(feeding);
        penguin.accept(feeding);

        System.out.println("\n=== Health Check Visitor ===");
        lion.accept(health);
        elephant.accept(health);
        penguin.accept(health);
    }
}

// Visitor interface
interface AnimalVisitor {
    void visit(Lion lion);
    void visit(Elephant elephant);
    void visit(Penguin penguin);
}

// Concrete Visitor 1
class FeedingVisitor implements AnimalVisitor {
    @Override
    public void visit(Lion lion) {
        System.out.println(lion.getName() + ": give 5 kg meat");
    }

    @Override
    public void visit(Elephant elephant) {
        System.out.println(elephant.getName() + ": give 50 kg fruits");
    }

    @Override
    public void visit(Penguin penguin) {
        System.out.println(penguin.getName() + ": give small fish");
    }
}

// Concrete Visitor 2
class HealthCheckVisitor implements AnimalVisitor {
    @Override
    public void visit(Lion lion) {
        System.out.println(lion.getName() + ": check teeth & claws");
    }

    @Override
    public void visit(Elephant elephant) {
        System.out.println(elephant.getName() + ": weight = " + elephant.getWeight() + " tons");
    }

    @Override
    public void visit(Penguin penguin) {
        System.out.println(penguin.getName() + ": inspect feathers");
    }
}

// Element interface
interface Animal {
    void accept(AnimalVisitor visitor);
}

// Concrete Elements
class Lion implements Animal {
    private final String name;
    private final int age;

    public Lion(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }

    @Override
    public void accept(AnimalVisitor visitor) {
        visitor.visit(this);
    }
}

class Elephant implements Animal {
    private final String name;
    private final double weight;

    public Elephant(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    public String getName() { return name; }
    public double getWeight() { return weight; }

    @Override
    public void accept(AnimalVisitor visitor) {
        visitor.visit(this);
    }
}

class Penguin implements Animal {
    private final String name;
    private final String origin;

    public Penguin(String name, String origin) {
        this.name = name;
        this.origin = origin;
    }

    public String getName() { return name; }

    @Override
    public void accept(AnimalVisitor visitor) {
        visitor.visit(this);
    }
}
