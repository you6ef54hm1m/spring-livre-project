package com.etudiant.Livre.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.etudiant.Livre.entities.Livre;

public interface LivreRepository extends JpaRepository<Livre, Long> {

}
