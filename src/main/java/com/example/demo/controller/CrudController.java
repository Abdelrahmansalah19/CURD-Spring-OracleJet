package com.example.demo.controller;
import com.example.demo.entity.CrudEntity;
import com.example.demo.service.CrudService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/forms")
@CrossOrigin(origins = "*")
public class CrudController {

    private final CrudService crudService;

    public CrudController(CrudService crudService) {
        this.crudService = crudService;
    }

    // GET all
    @GetMapping("/findAll")
    public List<CrudEntity> findAll() {
        return crudService.findAll();
    }

    // GET by Id
    @GetMapping("/findById/{id}")
    public Optional<CrudEntity> findById(@PathVariable Long id) {
        return crudService.findById(id);
    }

    // POST create
    @PostMapping("/save")
    public CrudEntity save(@RequestBody CrudEntity crudEntity) {
        return crudService.save(crudEntity);
    }

    // PUT update
    @PutMapping("/update/{id}")
    public CrudEntity update(@PathVariable Long id, @RequestBody CrudEntity crudEntity) {
        return crudService.update(id, crudEntity);
    }

    // DELETE by Id
    @DeleteMapping("/deleteById/{id}")
    public void deleteById(@PathVariable Long id) {
        crudService.deleteById(id);
    }
}
