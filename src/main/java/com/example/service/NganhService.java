package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Nganh;
import com.example.repository.NganhRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class NganhService {

    @Autowired
    private NganhRepository repo;

    public void save(Nganh nh) {
        repo.save(nh);
    }

    public List<Nganh> getAll() {
        return repo.findAll();
    }

    
    public List<Nganh> findAll() {
        return repo.findAll();
    }
    
    
    public void update(Nganh nh) {
        repo.update(nh);
    }

    public void delete(String soCMND) {
        repo.delete(soCMND);
    }
    

	public Nganh findById(String soCMND) {
		 return repo.findById(soCMND);
	}

}
