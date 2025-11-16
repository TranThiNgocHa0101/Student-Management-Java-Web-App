package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.entity.TotNghiep;
import com.example.entity.TotNghiepId;
import com.example.repository.TotNghiepRepository;

import jakarta.transaction.Transactional;
@Service
@Transactional
public class TotNghiepService {

    private TotNghiepRepository repository;

    public TotNghiepService(TotNghiepRepository repository) {
        this.repository = repository;
    }

    public void save(TotNghiep tn) {
        repository.save(tn);
    }

    public void update(TotNghiep tn) {
        repository.update(tn);
    }

    public void delete(TotNghiepId id) {
        repository.delete(id);
    }

    public TotNghiep findById(TotNghiepId id) {
        return repository.findById(id);
    }

    public List<TotNghiep> findAll() {
        return repository.findAll();
    }
    

	public TotNghiep findBySoCMND(String soCMND) {
		   return repository.findBySoCMND(soCMND);
	}

}
