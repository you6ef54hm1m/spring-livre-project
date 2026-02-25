package com.etudiant.Livre;

import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;

import com.etudiant.Livre.entities.Livre;
import com.etudiant.Livre.repos.LivreRepository;
import com.etudiant.Livre.service.LivreService;

@SpringBootTest
class LivreApplicationTests {
	@Autowired 
	private LivreRepository livreRepository ; 
	
	private LivreService livresService;
	@Test 
	public void testCreateLivre() { 
	Livre liv = new Livre("L'Alchimiste",200.500,new Date()); 
	livreRepository.save(liv); 
	} 
	
	
	@Test 
	public void testFindLivre() 
	{ 
	Livre l = livreRepository.findById(1L).get();     
	System.out.println(l); 
	} 
	
	@Test 
	public void testUpdateLivre() 
	{ 
	Livre l = livreRepository.findById(1L).get(); 
	l.setPrixLivre(90.0); 
	livreRepository.save(l); 
	System.out.println(l);
	} 
	
	
	@Test
	public void testDeleteLivre() 
	  { 
	   livreRepository.deleteById(1L);; 
	    
	  }
	@Test 
	 public void testListerTousLivres() 
	  { 
	   List<Livre>  livres = livreRepository.findAll();   
	   for (Livre l : livres) 
	   { 
	    System.out.println(l); 
	   }   
	  }
	@Test 
	public void testFindByNomProduitContains() 
	{ 

	Page<Livre>  books = livresService.getAllLivresParPage(0,2); 
	System.out.println(books.getSize()); 
	System.out.println(books.getTotalElements()); 
	System.out.println(books.getTotalPages()); 
	
	books.getContent().forEach(l -> {System.out.println(l.toString()); 
	});  }}
	


