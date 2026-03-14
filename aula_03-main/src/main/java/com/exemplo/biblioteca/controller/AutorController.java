package com.exemplo.biblioteca.controller;

import com.exemplo.biblioteca.model.Autor;
import com.exemplo.biblioteca.service.AutorService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/autores")
public class AutorController {

    private final AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    @GetMapping
    public List<Autor> listarTodos() {
        return autorService.listarTodos();
    }

    @GetMapping("/{id}")
    public Autor buscarPorId(@PathVariable Long id) {
        return autorService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Autor cadastrar(@RequestBody Autor autor) {
        return autorService.cadastrarAutor(autor);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        autorService.removerAutor(id);
    }

    //Aula 03: novos endpoints

    // Endpoint para buscar autores por nome
    @GetMapping("/nome")
    public List<Autor> buscarPorNome(@RequestParam String nome) {
        return autorService.buscarPorNome(nome);
    }

    // Endpoint para buscar autores por nacionalidade
    @GetMapping("/nacionalidade")
    public List<Autor> buscarPorNacionalidade(@RequestParam String nacionalidade) {
        return autorService.buscarPorNacionalidade(nacionalidade);
    }
}