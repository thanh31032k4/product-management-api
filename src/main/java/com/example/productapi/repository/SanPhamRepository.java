package com.example.productapi.repository;

import com.example.productapi.entity.SanPham;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SanPhamRepository extends JpaRepository<SanPham, Long> {

    List<SanPham> findByTenContainingIgnoreCaseAndDaXoaFalse(String ten);

    List<SanPham> findByGiaBetweenAndDaXoaFalse(Double giaMin, Double giaMax);

    List<SanPham> findByDaXoaFalse();

    List<SanPham> findByDaXoaFalseOrderByGiaAsc();

    List<SanPham> findByDaXoaFalseOrderByGiaDesc();
}