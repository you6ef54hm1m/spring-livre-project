package com.etudiant.Livre.controllers;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.text.ParseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.etudiant.Livre.entities.Livre;
import com.etudiant.Livre.service.LivreService;

@Controller
public class LivreController {

	@Autowired 
	 LivreService livreService; 
	 
	   @RequestMapping("/ListeLivres") 
	 public String listeLivres(ModelMap modelMap) 
	 { 
	  List<Livre> books = livreService.getAllLivres(); 
	  modelMap.addAttribute("livres", books);   
	  return "ListeLivres";  
	 } 
	 
	   @RequestMapping("/showCreate") 
	 public String showCreate() 
	 { 
	  return "createLivre"; 
	 } 
	  
	 @RequestMapping("/saveLivre") 
	 public String saveLivre(@ModelAttribute("livre") Livre livre,  
	     @RequestParam("date") String date, 
	     ModelMap modelMap) throws ParseException  
	 { 
	  //conversion de la date  
	       SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd"); 
	        Date dateCreation = dateformat.parse(String.valueOf(date)); 
	        livre.setDateCreation(dateCreation); 
	       
	  Livre saveLivre = livreService.saveLivre(livre); 
	 String msg ="livre enregistré avec Id "+saveLivre.getIdLivre(); 
	  modelMap.addAttribute("msg", msg); 
	  return "createLivre"; 
	 }
	 
	 @RequestMapping("/supprimerLivre") 
	 public String supprimerLivre(@RequestParam("id") Long id, 
	                                  ModelMap modelMap) 
	 {    
	  livreService.deleteLivreById(id); 
	  List<Livre> books = livreService.getAllLivres(); 
	  modelMap.addAttribute("livres", books);  
	  return "listeLivres";  
	 } 
	    
	   @RequestMapping("/modifierLivre") 
	 public String editerLivre(@RequestParam("id") Long id, 
	                               ModelMap modelMap) 
	 { 
	  Livre l=  livreService.getLivre(id); 
	  modelMap.addAttribute("livre", l);  
	  return "editerLivre";  
	 } 
	 
	 @RequestMapping("/updateLivre") 
	 public String updateLivre(@ModelAttribute("livre") Livre 
	livre,  @RequestParam("date") String date, 
	          ModelMap modelMap) throws ParseException  
	 {   
	  //conversion de la date  
	      SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd"); 
	      Date dateCreation = dateformat.parse(String.valueOf(date)); 
	        livre.setDateCreation(dateCreation); 
	         
	    livreService.updateLivre(livre); 
	    List<Livre> books = livreService.getAllLivres(); 
	    modelMap.addAttribute("livres", books);  
	   return "listeLivres"; 
	 }
	 
	 
	
}
