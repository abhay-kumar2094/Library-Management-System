package com.nit.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.nit.dao.BorrowRecordDao;
import com.nit.entity.BorrowRecord;

@Service
public class BorrowRecordServiceImp implements BorrowRecordService{
	
	@Autowired
	BorrowRecordDao borrowRecorddao;
	
	@Override
	@Transactional(readOnly =true)
	public List<BorrowRecord> getAllBorrowRecords() {	
		return borrowRecorddao.getAllBorrowRecords();
	}

	@Override
	@Transactional
	public void saveBorrowRecord(BorrowRecord borrowRecord) {
		borrowRecorddao.saveBorrowRecord(borrowRecord);	
	}

	@Override
	@Transactional(readOnly=true)
	public BorrowRecord getBorrowRecord(Long Id) {
		BorrowRecord borrowRecord=borrowRecorddao.getBorrowRecordById(Id);
		return borrowRecord;
	}

	@Override
	@Transactional
	public void deleteBorrowRecordById(Long borrowRecordId) {
		borrowRecorddao.deleteBorrowRecordById(borrowRecordId);
	}

	@Override
	@Transactional
	public void updateBorrowRecord(Long Id, BorrowRecord borrowRecord) {
		borrowRecorddao.updateBorroRecord(Id, borrowRecord);
	}

}
