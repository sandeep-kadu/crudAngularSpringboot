package com.crudAngularSpringboot.crudAngularSpringboot;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tractors")
@CrossOrigin(origins = "http://localhost:4200") // allow Angular dev server cors
public class TractorController {

  private final TractorRepository repo;

  public TractorController(TractorRepository repo) {
    this.repo = repo;
  }

  @GetMapping
  public List<Tractor> findAll() {
    return repo.findAll();
  }

  @GetMapping("/{id}")
  public ResponseEntity<Tractor> findOne(@PathVariable Long id) {
    return repo.findById(id).map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  public Tractor create(@RequestBody Tractor t) {
    t.setId(null);
    return repo.save(t);
  }

  @PutMapping("/{id}")
  public ResponseEntity<Tractor> update(@PathVariable Long id, @RequestBody Tractor t) {
    return repo.findById(id).map(existing -> {
      existing.setName(t.getName());
      existing.setModel(t.getModel());
      existing.setPrice(t.getPrice());
      return ResponseEntity.ok(repo.save(existing));
    }).orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    if (!repo.existsById(id)) return ResponseEntity.notFound().build();
    repo.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}

