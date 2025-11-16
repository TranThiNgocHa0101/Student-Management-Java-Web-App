package com.example.repository;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.entity.Truong;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class TruongRepository {
	@PersistenceContext
    private EntityManager entityManager;
	
	// Lưu một trường mới
    public void save(Truong truong) {
        entityManager.persist(truong);
    }

    // Cập nhật thông tin trường
    public void update(Truong truong) {
        entityManager.merge(truong);
    }

    public List<Truong> findAll() {
        return entityManager.createQuery("from Truong", Truong.class).getResultList();
    }

    public void delete(String soCMND) {
    	Truong tr = entityManager.find(Truong.class, soCMND);
        if (tr != null) {
            entityManager.remove(tr);
        }
    }
 

	public Truong findById(String soCMND) {
		return entityManager.find(Truong.class, soCMND);
	}
}
