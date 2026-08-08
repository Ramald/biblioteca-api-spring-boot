package com.ramaldes.estudo_spring_boot.repository;

import com.ramaldes.estudo_spring_boot.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {

}
