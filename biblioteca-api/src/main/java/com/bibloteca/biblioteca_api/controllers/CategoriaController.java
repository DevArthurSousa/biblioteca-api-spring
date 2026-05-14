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

import com.bibloteca.biblioteca_api.entidades.Categoria;
import com.bibloteca.biblioteca_api.services.CategoriaService;

@RestController
@RequestMapping("/categorias") 
public class CategoriaController { 

    @Autowired
    private CategoriaService service; 

    @PostMapping
    public ResponseEntity<Categoria> createCategoria(@RequestBody Categoria categoria){
        Categoria categoriaSalva = service.createCategoria(categoria);
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaSalva);
    }

    @GetMapping
    public ResponseEntity<List<Categoria>> findAll(){
        List<Categoria> lista = service.findAll();
        return ResponseEntity.ok().body(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Categoria> findById(@PathVariable Long id){
        Optional<Categoria> optional = service.findById(id);

        if (optional.isPresent()) {
            return ResponseEntity.status(HttpStatus.OK).body(optional.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/nome/containing")
    public ResponseEntity<List<Categoria>> findByNameContaining(@RequestParam String nome){
        List<Categoria> categoriasEncontradas = service.findByNameContaining(nome);
        return ResponseEntity.status(HttpStatus.OK).body(categoriasEncontradas);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Categoria> deleteById(@PathVariable Long id){
        Optional<Categoria> optional = service.deleteById(id);  
        if (optional.isPresent()) {
            return ResponseEntity.status(HttpStatus.OK).body(optional.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}