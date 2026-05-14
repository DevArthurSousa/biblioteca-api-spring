package com.bibloteca.biblioteca_api.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bibloteca.biblioteca_api.entidades.Categoria;
import com.bibloteca.biblioteca_api.repositories.CategoriaRepository;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository repository; 


    public Optional<Categoria> findByNome(String nome){
        return repository.findByNome(nome);
    }

    public List<Categoria> findAll(){
        return repository.findAll();
    }

    public Optional<Categoria> findById(Long id){
        return repository.findById(id);
    }

    public List<Categoria> findByNameContaining(String nome){
        return repository.findByNomeContaining(nome);
    }

    public Categoria createCategoria(Categoria categoria){
        categoria.setNome(categoria.getNome().toLowerCase());

        if (repository.findByNome(categoria.getNome()).isEmpty()){
            return repository.save(categoria);
        }else{
            throw new RuntimeException("Ja existe uma categoria com este nome");
        }
    }

    public Optional<Categoria> deleteById(Long id){
        Optional<Categoria> optional = repository.findById(id);
        
        if (optional.isPresent()) {
            repository.deleteById(id);
            return optional;
        }
        return Optional.empty();
    }

}
