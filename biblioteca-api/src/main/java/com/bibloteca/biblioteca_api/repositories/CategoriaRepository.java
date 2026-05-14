package com.bibloteca.biblioteca_api.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bibloteca.biblioteca_api.entidades.Categoria;


@Repository
public interface CategoriaRepository extends JpaRepository<Categoria , Long>{

    


    public List<Categoria> findByNomeContaining(String nome);

    public Optional<Categoria> findByNome(String nome);

    


    




    
}
