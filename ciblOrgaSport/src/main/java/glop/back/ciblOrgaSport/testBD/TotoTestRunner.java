package glop.back.ciblOrgaSport.testBD;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TotoTestRunner implements CommandLineRunner {

    private final TotoService totoService;

    public TotoTestRunner(TotoService totoService) {
        this.totoService = totoService;
    }

    @Override
    public void run(String... args) throws Exception {
        // Ajouter "Alice" dans la table toto
        /:totoService.addNom("Bob");
        System.out.println("Insertion terminée !");
    }
}