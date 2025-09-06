package com.nit.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.nit.dao.FineDao;
import com.nit.entity.Fine;

@Service
public class FineServiceImp implements FineService{
	
	@Autowired
	FineDao fineDao;
	
	@Override
	@Transactional(readOnly=true)
	public List<Fine> getAllFines() {
		return fineDao.getAllFines();
	}

	@Override
	@Transactional
	public void saveFine(Fine fine) {
		fineDao.saveFine(fine);
	}

	@Override
	@Transactional(readOnly=true)
	public Fine getFineById(Long Id) {
		return fineDao.getFineById(Id);
	}

	@Override
	@Transactional
	public void deleteFineById(Long Id) {
		fineDao.deleteFineById(Id);
	}

	@Override
	@Transactional
	public void updateFine(Long Id, Fine fine) {
		fineDao.updateFine(Id, fine);
	}

}
