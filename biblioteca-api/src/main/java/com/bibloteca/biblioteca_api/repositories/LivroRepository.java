package com.bibloteca.biblioteca_api.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bibloteca.biblioteca_api.entidades.Categoria;
import com.bibloteca.biblioteca_api.entidades.Livro;
@Repository
public interface LivroRepository  extends JpaRepository<Livro,Long>{



    public Optional<Livro> findByIsbn(String isbn);

    public List<Livro> findByIsbnContaining(String isbn);

    public Optional<Livro> findByTitulo(String titulo);

    public List<Livro> findByAutor(String autor);

    
    public List<Livro> findByTituloContaining(String titulo);

    public List<Livro> findByAutorContaining(String autor);

    public List<Livro> findByAnoLancamento(Integer Anolancamento);

    public List<Livro> findByCategoria(Categoria categoria);


    




  
}
