package com.example.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.entity.Nganh;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class NganhRepository {
	@PersistenceContext
    private EntityManager entityManager;
	
	// Lưu một ngành mới
    public void save(Nganh nganh) {
        entityManager.persist(nganh);
    }

    // Cập nhật thông tin ngành
    public void update(Nganh nganh) {
        entityManager.merge(nganh);
    }

    public List<Nganh> findAll() {
        return entityManager.createQuery("from Nganh", Nganh.class).getResultList();
    }

    public void delete(String soCMND) {
        Nganh nh = entityManager.find(Nganh.class, soCMND);
        if (nh != null) {
            entityManager.remove(nh);
        }
    }
 

	public Nganh findById(String soCMND) {
		return entityManager.find(Nganh.class, soCMND);
	}

}
