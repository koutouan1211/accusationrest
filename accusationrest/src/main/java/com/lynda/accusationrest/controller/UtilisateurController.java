package com.lynda.accusationrest.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lynda.accusationrest.entities.Utilisateur;
import com.lynda.accusationrest.entities.repository.UtilisateurRepository;

@RestController
@RequestMapping("/utilisateur")
public class UtilisateurController {

              
	private final UtilisateurRepository utilisateurRepository;
	public UtilisateurController(UtilisateurRepository utilisateurRepository) {
		this.utilisateurRepository = utilisateurRepository;
	}
	
	//recupere la liste de tout les utilisateur
	@GetMapping
	 public List<Utilisateur> getlistUtilisateurs(){
		List<Utilisateur> listUtilisateurs = utilisateurRepository.findAll();//recupere tout les element de la base de donnée
		return listUtilisateurs;
	}
	
	@PostMapping  //crée une donnée
    public Utilisateur save(@RequestBody Utilisateur utilisateur){//@RequestBody reçoit du Json
        return utilisateurRepository.save(utilisateur);//sauvegarde et renvoie la nouvelle donnée cré
	}
	
	//cette parti nous permet de trouver un utilisateur precis s'il existe on l'affiche sinon message d'erreur
	@GetMapping("/{id}")
	public ResponseEntity<?> getUtilisateur(@PathVariable Integer id) {
		Optional<Utilisateur> optUser = utilisateurRepository.findById(id);// nous permet de savoir si l'utilisateur existe ou pas avec se ID
		if(optUser.isEmpty()) return new ResponseEntity<>("Cet utilisateur avec ce id: "+id+" n'existe pas", HttpStatus.NOT_FOUND);
		
		return ResponseEntity.ok(optUser.get()); //return new ResponseEntity<>(optUser.get, HttpStatus.OK)
	}
	
	//sert a cré un nouvelle utilisateur
	@PostMapping("/create")
	public Utilisateur createUser(@RequestBody Utilisateur utilisateur) {
		Utilisateur user = utilisateurRepository.save(utilisateur);
		return user;
	}
	
	//cette parti sert a supprimer un utilisateur par son ID
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteUser(@PathVariable Integer id) {
		//Rechercher si un utilisateur exist avec cet ID
		Optional<Utilisateur> optUser = utilisateurRepository.findById(id);
		if(optUser.isEmpty()) return new ResponseEntity<>("Cet utilisateur avec ce id: "+id+"n'existe pas", HttpStatus.NOT_FOUND); // Si non trouvé, retourné message
		
		//Si trouvé, recuperer l'information, supprimer et afficher le resultat
		Utilisateur user = optUser.get();
		utilisateurRepository.delete(user);
		return ResponseEntity.ok("Utilisateur avec id: "+id+" et nom :"+user.getNom()+" a ete supprimé avec succès");
	}
	
	//cette parti va modifier un utilisateur
	@PutMapping("/{id}")
	public ResponseEntity<?> updateEntity(@PathVariable Integer id , @RequestBody Utilisateur newUser){
		Optional<Utilisateur> optUser = utilisateurRepository.findById(id);
		
		// Vérifier si l'utilisateur existe
	    if (optUser.isEmpty()) {
	        return ResponseEntity
	                .status(HttpStatus.NOT_FOUND)
	                .body("Utilisateur avec id: " + id + " n'existe pas");
	    }
	    
	 // Récupérer l'utilisateur existant
	    Utilisateur user = optUser.get();
	    

	    
	    //Mettre à jour les champs
	    if (newUser.getNom() != null) user.setNom(newUser.getNom());
	    if (newUser.getPrenom() != null) user.setPrenom(newUser.getPrenom());
	    if (newUser.getContact() != null) user.setContact(newUser.getContact());
	    if (newUser.getResidence() != null) user.setResidence(newUser.getResidence());
	    if (newUser.getMotifplainte() != null) user.setMotifplainte(newUser.getMotifplainte());
	    
	 //  Sauvegarder les modifications
	    utilisateurRepository.save(user);

	    //  Retourner la réponse
	    return ResponseEntity.ok(user);
	}
	
}
