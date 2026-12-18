package com.alberto.hrworker.resourcer;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alberto.hrworker.entities.Worker;
import com.alberto.hrworker.repositories.WorkerRepository;


@RestController
@RequestMapping(value = "/workers")
public class WorkerResources {

	//endPoint para retornar woker no banco de dados
	@Autowired
	private WorkerRepository repository;

		//ResponseEntity retorna uma respota http
	@GetMapping
	public ResponseEntity<List<Worker>> findAll() {
		List<Worker> list = repository.findAll();
		return ResponseEntity.ok(list);
		
	}	
	@GetMapping(value = ("/{id}"))
	public ResponseEntity<Worker> findById(@PathVariable Long id) {
		Worker obj = repository.findById(id).get();
		return ResponseEntity.ok(obj);
		
	}	
}
