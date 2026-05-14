package com.bibloteca.biblioteca_api.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bibloteca.biblioteca_api.entidades.Categoria;
import com.bibloteca.biblioteca_api.entidades.Livro;
import com.bibloteca.biblioteca_api.repositories.LivroRepository;

@Service
public class LivroService {

    @Autowired
    private LivroRepository repository;
    
    @Autowired
    private CategoriaService categoriaService;

    public Livro createLivro(Livro livro){
        livro.setAutor(livro.getAutor().toLowerCase());
        livro.setIsbn(livro.getIsbn().toLowerCase());
        livro.setTitulo(livro.getTitulo().toLowerCase());

        if (!(((livro.getIsbn().startsWith("978") || livro.getIsbn().startsWith("979") )) && (livro.getIsbn().length() == 13 ))){
            throw new RuntimeException("Isbn invalido");
        }

        if (!repository.findByTitulo(livro.getTitulo()).isEmpty() ) {
            throw new RuntimeException("Ja exite um livro com esse titulo");
        }
        
        if(!repository.findByIsbn(livro.getIsbn()).isEmpty()){
            throw new RuntimeException("Ja exite um livro com esse isbn");
        }

        Long idCategoria = livro.getCategoria().getId();
        Optional<Categoria> cofreCategoria = categoriaService.findById(idCategoria);
        
        if (cofreCategoria.isPresent()) {
            livro.setCategoria(cofreCategoria.get());
        } else {
            throw new RuntimeException("Erro: A categoria informada não existe no sistema.");
        }
        return repository.save(livro);
    }

    public List<Livro> findByCategoriaContaining(String categoria) {
        List<Categoria> categoriasEncontradas = categoriaService.findByNameContaining(categoria);
        List<Livro> livrosEncontrados = new ArrayList<>();
        
        for (int i = 0; i < categoriasEncontradas.size(); i++) {
            Categoria selecionada = categoriasEncontradas.get(i);
            List<Livro> livrosDaCategoria = repository.findByCategoria(selecionada);
            livrosEncontrados.addAll(livrosDaCategoria);
        }

        return livrosEncontrados;
    }

    public List<Livro> findByCategoriaId(Long id) {
        Categoria categoriaReferencia = new Categoria();
        categoriaReferencia.setId(id);
        return repository.findByCategoria(categoriaReferencia);
    }

    public Optional<Livro> findByIsbn(String isbn){
        return repository.findByIsbn(isbn);
    }

    public List<Livro> findByIsbnContaining(String isbn){
        return repository.findByIsbnContaining(isbn);
    }

    public Optional<Livro> findByTitulo(String titulo) {
        return repository.findByTitulo(titulo);
    }

    public List<Livro> findByTituloContaining(String titulo) {
        return repository.findByTituloContaining(titulo);
    }

    public List<Livro> findByAutorContaining(String autor) {
        return repository.findByAutorContaining(autor);
    }
    
    public List<Livro> findByAutor(String autor){
        return repository.findByAutor(autor);
    }

    public List<Livro> findByAnoLancamento(Integer anolancamento) {
        return repository.findByAnoLancamento(anolancamento);
    }

    public List<Livro> findByCategoria(Categoria categoria) {
        return repository.findByCategoria(categoria);
    }

    public Optional<Livro> findById(Long id){
        return repository.findById(id);
    }
    
    public List<Livro> findAll() {
        return repository.findAll();
    }

    public Optional<Livro> deleteById(Long id){
        Optional<Livro> optional = repository.findById(id);
        if (optional.isPresent()) {
            repository.deleteById(id);
            return optional;
        }
        
        return Optional.empty();
    }
}