package com.nit.controller;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.entity.BorrowRecord;
import com.nit.service.BorrowRecordService;

@RestController
@RequestMapping("/api/borrow_records")
public class BorrowRecordController {
	@Autowired
	BorrowRecordService borrowRecordService;
	
	
	@GetMapping
	public List<BorrowRecord> getAllBorrowRecords() {
		return borrowRecordService.getAllBorrowRecords();
	}
	
	@GetMapping("/{id}")
	public BorrowRecord getBorrowRecordById(@PathVariable Long id) {
		return borrowRecordService.getBorrowRecord(id);	
	}
	
	@PostMapping
	public void saveBorrowRecord(@RequestBody BorrowRecord borrowRecord) {
		borrowRecordService.saveBorrowRecord(borrowRecord);
	}
	
	@PutMapping("/{id}")
	public void borrowRecordUpdate(@PathVariable Long id, @RequestBody BorrowRecord borrowRecord) {
		borrowRecordService.updateBorrowRecord(id, borrowRecord);
	}
	
	@DeleteMapping("/{id}")
	public void deleteById(Long id) {
		borrowRecordService.deleteBorrowRecordById(id);
	}
	
}
