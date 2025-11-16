package com.example.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.entity.TotNghiep;
import com.example.entity.TotNghiepId;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class TotNghiepRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void save(TotNghiep totNghiep) {
        entityManager.persist(totNghiep);
    }

    public void update(TotNghiep totNghiep) {
        entityManager.merge(totNghiep);
    }

    public List<TotNghiep> findAll() {
        return entityManager.createQuery("FROM TotNghiep", TotNghiep.class).getResultList();
    }

    public TotNghiep findById(TotNghiepId id) {
        return entityManager.find(TotNghiep.class, id);
    }

	public void delete(TotNghiepId id) {
	    TotNghiep tn = entityManager.find(TotNghiep.class, id);
        if (tn != null) {
            entityManager.remove(tn);
        }
	}
	
	//
	public TotNghiep findBySoCMND(String soCMND) {
	    List<TotNghiep> list = entityManager.createQuery("SELECT t FROM TotNghiep t WHERE t.id.soCMND = :soCMND", TotNghiep.class)
	        .setParameter("soCMND", soCMND)
	        .getResultList();
	    return list.isEmpty() ? null : list.get(0);
	}
}
