package com.exercicios.exercicio.controllers;

import com.exercicios.exercicio.model.AutorModel;
import com.exercicios.exercicio.services.AutorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping(path = "/autor")
public class AutorController {

    @Autowired
    AutorService autorService;

    @PostMapping
    public AutorModel criarAutor(@RequestBody AutorModel autor) {
        return autorService.criarAutor(autor);
    }

    @DeleteMapping("/{id}")
    public void deletarAutor(@PathVariable Long id) {
        autorService.deleteById(id);
    }

    @GetMapping
    public List<AutorModel> listarAutores() {
        return autorService.findAll();
    }

    @GetMapping("/{id}")
    public AutorModel buscarAutorPorId(@PathVariable Long id) {
        return autorService.findById(id);
    }
}
