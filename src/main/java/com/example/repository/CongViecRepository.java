package com.example.repository;

import com.example.entity.CongViec;
import com.example.entity.CongViecId;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CongViecRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void save(CongViec cv) {
        entityManager.persist(cv);
    }

    public void update(CongViec cv) {
        entityManager.merge(cv);
    }

    public void delete(CongViecId id) {
        CongViec cv = entityManager.find(CongViec.class, id);
        if (cv != null) {
            entityManager.remove(cv);
        }
    }

    public List<CongViec> findAll() {
        return entityManager.createQuery("FROM CongViec", CongViec.class).getResultList();
    }

    public CongViec findById(CongViecId id) {
        return entityManager.find(CongViec.class, id);
    }
}
