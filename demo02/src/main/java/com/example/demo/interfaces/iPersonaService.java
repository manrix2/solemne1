package com.example.demo.interfaces;

import java.util.List;

import com.example.demo.entity.PersonaEntity;

public interface iPersonaService {
	
	public List<PersonaEntity> listarTodos();

	public Object findAll();

}
