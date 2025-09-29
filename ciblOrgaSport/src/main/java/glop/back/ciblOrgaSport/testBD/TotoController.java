package glop.back.ciblOrgaSport.testBD;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/totos")
public class TotoController {

    private final TotoRepository repository;

    public TotoController(TotoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<String> getAll() {
        return repository.findAllNoms();
    }

    @PostMapping
    public void create(@RequestBody String nom) {
        repository.save(nom);
    }
}
