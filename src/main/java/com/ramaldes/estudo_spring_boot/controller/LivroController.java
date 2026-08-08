package com.ramaldes.estudo_spring_boot.controller;

import com.ramaldes.estudo_spring_boot.model.Livro;
import com.ramaldes.estudo_spring_boot.repository.LivroRepository;
import com.ramaldes.estudo_spring_boot.service.LivroService;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1")
public class LivroController {

    private final LivroService livroService;
    private final LivroRepository livroRepository;

    public LivroController(LivroService livroService, LivroRepository livroRepository) {
         this.livroService = livroService;
        this.livroRepository = livroRepository;
    }

    @GetMapping("/home")
    public String onMessage() {
        return "Bem-vindo à API da Biblioteca!";
    }

    @GetMapping("/livros")
    public List<Livro> buscarLivro() {
       return livroService.buscarLivros();
    }

    @PostMapping("/livros")
    public Livro cadastrarLivro(@RequestBody Livro livro) {
        return livroService.cadastrarLivro(livro);
    }

    @GetMapping("/livros/{id}")
    public ResponseEntity<Livro> buscarPorId(@PathVariable Long id) {
        Livro livro = livroService.buscarPorId(id);

        if(livro ==null) {

        return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(livro);
        }

    }

    @DeleteMapping("/livros/{id}")
    public ResponseEntity<Void> deletarPorId(@PathVariable Long id) {
        Livro livro = livroService.buscarPorId(id);

        if(livro == null) {
            return ResponseEntity.notFound().build();
        } else {
            livroService.deletarPorId(id);
            return ResponseEntity.noContent().build();
        }
    }

    @PutMapping("/livros/{id}")
    public ResponseEntity<Livro> atualizarLivro(@PathVariable Long id, @RequestBody Livro livro) {

        Livro atualizado = livroService.atualizarLivro(id, livro);

        if (atualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(atualizado);
    }
}
