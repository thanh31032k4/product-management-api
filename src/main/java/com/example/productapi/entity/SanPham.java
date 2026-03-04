package com.example.productapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "san_pham")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SanPham {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Ten khong duoc de trong")
    private String ten;

    private String moTa;

    @NotNull
    @Positive(message = "Gia phai lon hon 0")
    private Double gia;

    @NotNull
    @Min(value = 0, message = "So luong >= 0")
    private Integer soLuong;

    @Column(name = "ngay_tao")
    private LocalDateTime ngayTao;

    @Column(name = "con_hang")
    private Boolean conHang;

    @Column(name = "da_xoa")
    private Boolean daXoa;

    @PrePersist
    public void tuDongGanGiaTri() {
        this.ngayTao = LocalDateTime.now();
        this.conHang = this.soLuong != null && this.soLuong > 0;
        this.daXoa = false;
    }
}