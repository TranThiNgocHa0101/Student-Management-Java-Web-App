package com.example.service;

import java.util.List;

import com.example.entity.CongViec;
import com.example.repository.CongViecRepository;
import org.springframework.stereotype.Service;

import com.example.entity.CongViecId;

import jakarta.transaction.Transactional;
@Service
@Transactional
public class CongViecService {

    private CongViecRepository repository;

    public CongViecService(CongViecRepository repository) {
        this.repository = repository;
    }

    public void save(CongViec cv) {
        repository.save(cv);
    }

    public void update(CongViec cv) {
        repository.update(cv);
    }

    public void delete(CongViecId id) {
        repository.delete(id);
    }

    public CongViec findById(CongViecId id) {
        return repository.findById(id);
    }

    public List<CongViec> findAll() {
        return repository.findAll();
    }
}
