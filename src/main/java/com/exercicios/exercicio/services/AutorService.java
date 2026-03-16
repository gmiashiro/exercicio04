package com.exercicios.exercicio.services;

import com.exercicios.exercicio.model.AutorModel;
import com.exercicios.exercicio.repositories.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {

    @Autowired
    AutorRepository autorRepository;

    public AutorModel criarAutor(AutorModel autorModel) {
        return autorRepository.save(autorModel);
    }

    public void deleteById(Long id) {
        autorRepository.deleteById(id);
    }

    public List<AutorModel> findAll(){
        return autorRepository.findAll();
    }

    public AutorModel findById(Long id) {
        return autorRepository.findById(id).orElse(null);
    }
}
