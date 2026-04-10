package com.example.demo.service;

import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;

import com.example.demo.entity.PersonaEntity;
import com.example.demo.interfaces.iPersonaService;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service

public class PersonaServiceImpl implements iPersonaService{

	@Override
	public List<PersonaEntity> listarTodos() {
		try {
			ObjectMapper unMapper = new ObjectMapper();
			List<PersonaEntity> personas = Arrays.asList(unMapper.readValue(new URL("https://localhost:8080/api/v1/entities/persona/"), PersonaEntity[].class));
			return personas ;
		}catch (IOException e) {
			e.printStackTrace();
			return null;
		}

	}

	@Override
	public PersonaEntity findbyid(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public PersonaEntity save(PersonaEntity persona) {
		RestTemplate restTemplate = new RestTemplate();
	    return restTemplate.postForObject(
	            "http://localhost:8080/api/v1/entities/persona/",
	            persona,
	            PersonaEntity.class
	    );
	}

	@Override
	public void deletebyid(Long id) {
		RestTemplate restTemplate = new RestTemplate();
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
		HttpEntity<PersonaEntity> entity= new HttpEntity<>(httpHeaders);
		ResponseEntity<PersonaEntity> pe = restTemplate.exchange("https://localhost:8080/api/v1/entities/persona/"+ id,HttpMethod.DELETE, entity, PersonaEntity.class);
		
	}


	}


