package com.example.demo.interfaces;

import java.util.List;

import com.example.demo.entity.remedio;

public interface iremedioService {
	List<remedio> listarTodos();
	remedio findbyid(Long id);
	remedio save(remedio persona);

	void deletebyid(Long id);

}
