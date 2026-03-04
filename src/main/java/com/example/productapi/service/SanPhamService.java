package com.example.productapi.service;

import com.example.productapi.entity.SanPham;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface SanPhamService {

    SanPham tao(SanPham sanPham);

    SanPham capNhat(Long id, SanPham sanPham);

    void xoa(Long id);

    SanPham layTheoId(Long id);

    Page<SanPham> layTatCa(Pageable pageable);

    List<SanPham> timTheoTen(String ten);

    List<SanPham> locTheoGia(Double giaMin, Double giaMax);

    List<SanPham> sapXepGiaTang();

    List<SanPham> sapXepGiaGiam();

    Double tinhTongGiaTriKho();
}