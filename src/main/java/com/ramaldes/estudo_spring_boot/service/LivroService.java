package com.ramaldes.estudo_spring_boot.service;

import com.ramaldes.estudo_spring_boot.model.Livro;
import com.ramaldes.estudo_spring_boot.repository.LivroRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public List<Livro> buscarLivros() {
        return livroRepository.findAll();
    }

    public Livro cadastrarLivro(Livro livro) {
        return livroRepository.save(livro);
    }

    public Livro buscarPorId(Long id) {
        Optional<Livro> resultado = livroRepository.findById(id);
        Livro livro = resultado.orElse(null);
        return livro;
    }

    public void deletarPorId(Long id) {
        livroRepository.deleteById(id);
    }

    public Livro atualizarLivro(Long id, Livro livro) {

        Livro livroExistente = buscarPorId(id);

        if (livroExistente == null) {
            return null;
        }
        livroExistente.setTitulo(livro.getTitulo());
        livroExistente.setAutor(livro.getAutor());

        return livroRepository.save(livroExistente);
    }

}
