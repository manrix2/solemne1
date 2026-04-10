package com.example.demo.service;

import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.example.demo.entity.PersonaEntity;
import com.example.demo.entity.remedio;
import com.example.demo.interfaces.iremedioService;
import com.fasterxml.jackson.databind.ObjectMapper;

public class remedioServiceImpl implements iremedioService {
	
	@Override
	public List<remedio> listarTodos() {
		try {
			ObjectMapper unMapper = new ObjectMapper();
			List<remedio> remedios = Arrays.asList(unMapper.readValue(new URL("https://localhost:8080/api/v1/entities/remedio/"), remedio[].class));
			return remedios ;
		}catch (IOException e) {
			e.printStackTrace();
			return null;
		}

	}

	@Override
	public remedio findbyid(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public remedio save(remedio remedio) {
		RestTemplate restTemplate = new RestTemplate();
	    return restTemplate.postForObject(
	            "http://localhost:8080/api/v1/entities/persona/",
	            remedio,
	            remedio.class
	    );
	}

	@Override
	public void deletebyid(Long id) {
		RestTemplate restTemplate = new RestTemplate();
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
		HttpEntity<PersonaEntity> entity= new HttpEntity<>(httpHeaders);
		ResponseEntity<remedio> pe = restTemplate.exchange("https://localhost:8080/api/v1/entities/remedio/"+ id,HttpMethod.DELETE, entity, remedio.class);
		
	}

	


}
