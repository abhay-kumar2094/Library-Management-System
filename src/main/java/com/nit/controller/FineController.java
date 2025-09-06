package com.nit.controller;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.entity.Fine;
import com.nit.service.FineService;

@RestController
@RequestMapping("/api/fines")
public class FineController {
	
	@Autowired
	FineService fineService;
	
	@GetMapping
	public List<Fine> getAllFines() {
		return fineService.getAllFines();
	}
	
	@GetMapping("/{id}")
	public void getFineById(@PathVariable Long id) {
		fineService.getFineById(id);
	}
	
	@PostMapping
	public void saveFine(@RequestBody Fine fine) {
		fineService.saveFine(fine);
	}
	
	@PutMapping("/{id}")
	public void updateFineById(@PathVariable Long id,@RequestBody Fine fine) {
		fineService.updateFine(id, fine);
	}
}
