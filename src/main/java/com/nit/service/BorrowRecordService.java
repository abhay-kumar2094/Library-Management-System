package com.nit.service;

import java.util.List;

import com.nit.entity.BorrowRecord;

public interface BorrowRecordService {
	
	List<BorrowRecord> getAllBorrowRecords();
	
	void saveBorrowRecord(BorrowRecord borrowRecord);
	
	BorrowRecord getBorrowRecord(Long Id);
	
	void deleteBorrowRecordById(Long borrowRecordId);
	
	void updateBorrowRecord (Long Id,BorrowRecord borrowRecord);
}
