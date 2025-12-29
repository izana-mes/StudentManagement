/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Grade {
    private String maSV;
    private float tiengAnh;
    private float tinHoc;
    private float giaoDucTC;
    private float diemTB;

    public Grade(String maSV, float tiengAnh, float tinHoc, float giaoDucTC) {
        this.maSV = maSV;
        this.tiengAnh = tiengAnh;
        this.tinHoc = tinHoc;
        this.giaoDucTC = giaoDucTC;
        this.diemTB = (tiengAnh + tinHoc + giaoDucTC) / 3;
    }

    public String getMaSV() { return maSV; }
    public float getTiengAnh() { return tiengAnh; }
    public float getTinHoc() { return tinHoc; }
    public float getGiaoDucTC() { return giaoDucTC; }
    public float getDiemTB() { return diemTB; }
}
