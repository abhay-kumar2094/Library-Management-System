package com.nit.dao;

import java.util.*;
import com.nit.entity.BorrowRecord;

public interface BorrowRecordDao {
	
	List<BorrowRecord> getAllBorrowRecords();
	
	void saveBorrowRecord(BorrowRecord borrowRecord);
	
	BorrowRecord getBorrowRecordById(Long Id);
	
	void deleteBorrowRecordById(Long borrowRecordId);
	
	void updateBorroRecord(Long Id,BorrowRecord borrowRecord);
}
