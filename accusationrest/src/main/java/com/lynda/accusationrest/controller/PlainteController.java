package com.lynda.accusationrest.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lynda.accusationrest.entities.Plainte;
import com.lynda.accusationrest.entities.repository.PlainteRepository;

@RestController
@RequestMapping("/plaintes")
public class PlainteController {
	
	private final PlainteRepository plainteRepository;
	
	public PlainteController(PlainteRepository plainteRepository) {
		this.plainteRepository = plainteRepository;
	}

	//recupere la liste de toutes les plaintes
	@GetMapping
	public List<Plainte> getListPlaintes(){
		List<Plainte> listPlaintes = plainteRepository.findAll();
		return listPlaintes;
	}
	
	@PostMapping  //crée une donnée
    public Plainte save(@RequestBody Plainte plainte){//@RequestBody reçoit du Json
        return plainteRepository.save(plainte);//sauvegarde et renvoie la nouvelle donnée cré
	}

	
	@GetMapping("/{id}")
	public ResponseEntity<?> getPlainte (@PathVariable Integer id){
		Optional<Plainte> optUser = plainteRepository.findById(id);//nous permet de rechercher par id
		if(optUser.isEmpty()) return new ResponseEntity<>("Cette plainte avec ce id: "+id+" n'existe pas", HttpStatus.NOT_FOUND);
		return ResponseEntity.ok(optUser.get());
	}
	
	//Ajouté par Rufin
	@PutMapping("/{id}")
	public ResponseEntity<?> updatePlainte(@PathVariable Integer id, @RequestBody Plainte plainteDetails){
		Optional<Plainte> optPlainte = plainteRepository.findById(id);
		if(optPlainte.isEmpty()) {
			return new ResponseEntity<>("Cette plainte avec ce id: "+id+" n'existe pas", HttpStatus.NOT_FOUND);
		}
		Plainte plainteToUpdate = optPlainte.get();
		if(plainteDetails.getDateplainte() != null) {
			plainteToUpdate.setDateplainte(plainteDetails.getDateplainte());
		}
		if(plainteDetails.getIdu() != null) {
			plainteToUpdate.setIdu(plainteDetails.getIdu());
		}
		Plainte updatedPlainte = plainteRepository.save(plainteToUpdate);
		
		return ResponseEntity.ok(updatedPlainte);
	}
}
