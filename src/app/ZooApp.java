package app;
import animal.*;
import visitor.*;
import java.util.*;

// Client
public class ZooApp {
    public static void main(String[] args) {

        List<Animal> animals = List.of(
                new Lion("Simba", 5),
                new Elephant("Elly", 4.5),
                new Penguin("Pororo", "Antarctica")
        );

        FeedingVisitor feeding = new FeedingVisitor();
        HealthCheckVisitor health = new HealthCheckVisitor();

        // First operation: feeding
        for (Animal a : animals) a.accept(feeding);

        // Second operation: health check
        for (Animal a : animals) a.accept(health);

        System.out.println("=== Feeding Log ===");
        System.out.println(feeding.getLog());

        System.out.println("=== Health Report ===");
        System.out.println(health.getReport());
    }
}
