package com.example.demo.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.PersonaEntity;
import com.example.demo.interfaces.iPersonaService;

@Controller
@RequestMapping("crud/persona")//https://localhost:7777/crud/persona/
public class PersonaController {
	
	@Autowired
	private iPersonaService service;
	
	@GetMapping("/")
	public String listarpersona(Model model){
		List<PersonaEntity> personas = service.listarTodos();
		model.addAttribute("personas",personas);
		return "index";
		
	}
	@GetMapping("/{id}")
	public String deleteById(@PathVariable Long id,Model model){
		try {
			service.deletebyid(id);
			}catch (Exception e) {	}
			List<PersonaEntity> personas = service.listarTodos();
			model.addAttribute("personas",personas);
			return "index";
	}

	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> DeleteById(@PathVariable Long id){
		try {
			service.deletebyid(id);
			return ResponseEntity.ok().body("Persona eliminada con exito. ID: "+ id+ " \n");
		}catch (Exception e) {
			return ResponseEntity.status(500).body("Error al eliminar persona. ID: "+ id+ " \n");
	}

	}
	
}
