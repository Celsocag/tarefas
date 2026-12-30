package com.example.tarefas;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaRepository repository;

    //construtor
    public TarefaController(TarefaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Tarefa> listar(){
        return repository.findAll();
    }

    @PostMapping
    public Tarefa create(@RequestBody Tarefa tarefa){
        return repository.save(tarefa);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        repository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Tarefa update(@PathVariable Long id, @RequestBody Tarefa tarefa){

        if (!repository.existsById(id)) {
           throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        tarefa.setId(id);
        return repository.save(tarefa);
    }
}
