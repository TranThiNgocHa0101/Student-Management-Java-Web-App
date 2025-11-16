package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.entity.Truong;
import com.example.repository.TruongRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class TruongService {

    private TruongRepository repository;

    public TruongService(TruongRepository repository) {
        this.repository = repository;
    }

    public void save(Truong truong) {
        repository.save(truong);
    }

    public void update(Truong truong) {
        repository.update(truong);
    }

    public void delete(String maTruong) {
        repository.delete(maTruong);
    }

    public Truong findById(String maTruong) {
        return repository.findById(maTruong);
    }

    public List<Truong> findAll() {
        return repository.findAll();
    }

	
}
