package com.example.productapi.service.impl;

import com.example.productapi.entity.SanPham;
import com.example.productapi.repository.SanPhamRepository;
import com.example.productapi.service.SanPhamService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SanPhamServiceImpl implements SanPhamService {

    private final SanPhamRepository repository;

    @Override
    public SanPham tao(SanPham sanPham) {
        sanPham.setConHang(sanPham.getSoLuong() > 0);
        sanPham.setDaXoa(false);
        return repository.save(sanPham);
    }

    @Override
    public SanPham capNhat(Long id, SanPham sanPham) {

        SanPham spCu = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Khong tim thay san pham"));

        if (Boolean.TRUE.equals(spCu.getDaXoa())) {
            throw new RuntimeException("San pham da bi xoa");
        }

        spCu.setTen(sanPham.getTen());
        spCu.setMoTa(sanPham.getMoTa());
        spCu.setGia(sanPham.getGia());
        spCu.setSoLuong(sanPham.getSoLuong());

        // Kiem tra ton kho
        if (sanPham.getSoLuong() == 0) {
            spCu.setConHang(false);
        } else {
            spCu.setConHang(true);
        }

        return repository.save(spCu);
    }

    @Override
    public void xoa(Long id) {

        SanPham sp = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Khong tim thay san pham"));

        sp.setDaXoa(true);
        repository.save(sp);
    }

    @Override
    public SanPham layTheoId(Long id) {

        SanPham sp = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Khong tim thay san pham"));

        if (Boolean.TRUE.equals(sp.getDaXoa())) {
            throw new RuntimeException("San pham da bi xoa");
        }

        return sp;
    }

    @Override
    public Page<SanPham> layTatCa(Pageable pageable) {

        return repository.findAll(pageable)
                .map(sp -> {
                    if (Boolean.TRUE.equals(sp.getDaXoa())) return null;
                    return sp;
                });
    }

    @Override
    public List<SanPham> timTheoTen(String ten) {
        return repository.findByTenContainingIgnoreCaseAndDaXoaFalse(ten);
    }

    @Override
    public List<SanPham> locTheoGia(Double giaMin, Double giaMax) {
        return repository.findByGiaBetweenAndDaXoaFalse(giaMin, giaMax);
    }

    @Override
    public List<SanPham> sapXepGiaTang() {
        return repository.findByDaXoaFalseOrderByGiaAsc();
    }

    @Override
    public List<SanPham> sapXepGiaGiam() {
        return repository.findByDaXoaFalseOrderByGiaDesc();
    }

    @Override
    public Double tinhTongGiaTriKho() {
        return repository.findByDaXoaFalse()
                .stream()
                .mapToDouble(sp -> sp.getGia() * sp.getSoLuong())
                .sum();
    }
}
