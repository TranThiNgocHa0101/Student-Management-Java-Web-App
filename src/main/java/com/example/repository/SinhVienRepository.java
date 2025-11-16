package com.example.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.entity.SinhVien;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository // Đánh dấu lớp này là một Repository để Spring quản lý như một Bean trong context
public class SinhVienRepository {

    // EntityManager là đối tượng chính dùng để thao tác với cơ sở dữ liệu thông qua JPA
    @PersistenceContext
    private EntityManager entityManager;

    /**
     * Lưu một đối tượng SinhVien mới vào database.
     * Sử dụng persist để thêm mới, áp dụng cho entity chưa tồn tại trong persistence context.
     */
    public void save(SinhVien sinhvien) {
        entityManager.persist(sinhvien);
    }

    /**
     * Cập nhật một đối tượng SinhVien đã tồn tại.
     * merge dùng để cập nhật hoặc gắn lại entity với persistence context nếu đã bị detach.
     */
    public void update(SinhVien sinhvien) {
        entityManager.merge(sinhvien);
    }

    /**
     * Truy vấn tất cả sinh viên từ bảng SINHVIEN.
     * Trả về danh sách SinhVien.
     */
    public List<SinhVien> findAll() {
        return entityManager.createQuery("from SinhVien", SinhVien.class)
                            .getResultList();
    }

    /**
     * Xóa sinh viên theo số CMND/CCCD.
     * Đầu tiên tìm sinh viên theo khóa chính, nếu tồn tại thì xóa.
     */
    public void delete(String soCMND) {
        SinhVien sv = entityManager.find(SinhVien.class, soCMND); // tìm theo khóa chính
        if (sv != null) {
            entityManager.remove(sv); // xóa khỏi database
        }
    }

    /**
     * Tìm sinh viên theo số CMND/CCCD.
     * Trả về đối tượng SinhVien nếu tìm thấy, hoặc null nếu không có.
     */
    public SinhVien findById(String soCMND) {
        return entityManager.find(SinhVien.class, soCMND);
    }
}
