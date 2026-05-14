package com.bibloteca.biblioteca_api.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bibloteca.biblioteca_api.entidades.Livro;
import com.bibloteca.biblioteca_api.services.LivroService;

@RestController
@RequestMapping("/livros")
public class LivroController {
    
    @Autowired
    private LivroService service;

    @PostMapping
    public ResponseEntity<Livro> createLivro(@RequestBody Livro livro){
        Livro livrosalvo = service.createLivro(livro);
        return ResponseEntity.status(HttpStatus.CREATED).body(livrosalvo);
    }

    @GetMapping
    public ResponseEntity<List<Livro>> findAll(){
        List<Livro> livrosEncontrados = service.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(livrosEncontrados);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Livro> findById(@PathVariable Long id){
        Optional<Livro> cofre = service.findById(id);
        if (cofre.isPresent()) {
            return ResponseEntity.status(HttpStatus.OK).body(cofre.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    
    @GetMapping("/isbn")
    public ResponseEntity<Livro> findByIsbn(@RequestParam String isbn){
        Optional<Livro> optional = service.findByIsbn(isbn);
        if (optional.isPresent()) {
            return ResponseEntity.status(HttpStatus.OK).body(optional.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/isbn/containing")
    public ResponseEntity<List<Livro>> findByIsbnContaining(@RequestParam String isbn){
        List<Livro> livrosEncontrados = service.findByIsbnContaining(isbn);
        return ResponseEntity.status(HttpStatus.OK).body(livrosEncontrados);
    }

    @GetMapping("/titulo")
    public ResponseEntity<Livro> findByTitulo(@RequestParam String titulo){
        Optional<Livro> livroEncontrado = service.findByTitulo(titulo);
        if (livroEncontrado.isPresent()) {
            return ResponseEntity.status(HttpStatus.OK).body(livroEncontrado.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/titulo/containing")
    public ResponseEntity<List<Livro>> findByTituloContaining(@RequestParam String titulo){
        List<Livro> livrosEncontrados = service.findByTituloContaining(titulo);
        return ResponseEntity.status(HttpStatus.OK).body(livrosEncontrados);
    }

    @GetMapping("/autor")
    public ResponseEntity<List<Livro>> findByAutor(@RequestParam String autor){
        List<Livro> livrosEncontrados = service.findByAutor(autor);
        return ResponseEntity.status(HttpStatus.OK).body(livrosEncontrados);
    }

    @GetMapping("/autor/containing")
    public ResponseEntity<List<Livro>> findByAutorContaining(@RequestParam String autor){
        List<Livro> livrosEncontrados = service.findByAutorContaining(autor);
        return ResponseEntity.status(HttpStatus.OK).body(livrosEncontrados);
    }

    @GetMapping("/ano")
    public ResponseEntity<List<Livro>> findByAnoLancamento(@RequestParam Integer ano){
        List<Livro> livrosEncontrados = service.findByAnoLancamento(ano);
        return ResponseEntity.status(HttpStatus.OK).body(livrosEncontrados);
    }

    @GetMapping("/categoria/containing")
    public ResponseEntity<List<Livro>> findByCategoriaContaining(@RequestParam String categoria){
        List<Livro> livrosEncontrados = service.findByCategoriaContaining(categoria);
        return ResponseEntity.status(HttpStatus.OK).body(livrosEncontrados);
    }

    @GetMapping("/categoria/{id}")
    public ResponseEntity<List<Livro>> findByCategoriaId(@PathVariable Long id){
        List<Livro> livrosEncontrados = service.findByCategoriaId(id);
        return ResponseEntity.status(HttpStatus.OK).body(livrosEncontrados);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Livro> deleteById(@PathVariable Long id){
        Optional<Livro> optional = service.deleteById(id);
        if (optional.isPresent()) {
            return ResponseEntity.status(HttpStatus.OK).body(optional.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}