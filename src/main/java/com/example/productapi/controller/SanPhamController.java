package com.example.productapi.controller;

import com.example.productapi.entity.SanPham;
import com.example.productapi.service.SanPhamService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/san-pham")
@RequiredArgsConstructor
public class SanPhamController {

    private final SanPhamService service;

    @PostMapping
    public SanPham tao(@Valid @RequestBody SanPham sanPham) {
        return service.tao(sanPham);
    }

    @GetMapping
    public Page<SanPham> layTatCa(
            @RequestParam(defaultValue = "0") int trang,
            @RequestParam(defaultValue = "5") int kichThuoc) {

        return service.layTatCa(PageRequest.of(trang, kichThuoc));
    }

    @GetMapping("/{id}")
    public SanPham layTheoId(@PathVariable Long id) {
        return service.layTheoId(id);
    }

    @PutMapping("/{id}")
    public SanPham capNhat(@PathVariable Long id,
                           @Valid @RequestBody SanPham sanPham) {
        return service.capNhat(id, sanPham);
    }

    @DeleteMapping("/{id}")
    public void xoa(@PathVariable Long id) {
        service.xoa(id);
    }

    @GetMapping("/tim")
    public List<SanPham> timTheoTen(@RequestParam String ten) {
        return service.timTheoTen(ten);
    }

    @GetMapping("/loc")
    public List<SanPham> locTheoGia(@RequestParam Double giaMin,
                                    @RequestParam Double giaMax) {
        return service.locTheoGia(giaMin, giaMax);
    }

    @GetMapping("/sap-xep/gia-tang")
    public List<SanPham> sapXepGiaTang() {
        return service.sapXepGiaTang();
    }

    @GetMapping("/sap-xep/gia-giam")
    public List<SanPham> sapXepGiaGiam() {
        return service.sapXepGiaGiam();
    }

    @GetMapping("/tong-gia-tri-kho")
    public Double tongGiaTriKho() {
        return service.tinhTongGiaTriKho();
    }
}