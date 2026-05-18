package com.example.mydataapp;

public class Mahasiswa {
    private String nim;
    private String nama;
    private String prodi;
    private String kelas;
    private String alamat;
    private String email;

    public Mahasiswa(String nim, String nama, String prodi, String kelas, String alamat, String email) {
        this.nim = nim;
        this.nama = nama;
        this.prodi = prodi;
        this.kelas = kelas;
        this.alamat = alamat;
        this.email = email;
    }

    @Override
    public String toString() {
        return "NIM: " + nim + "\nNama: " + nama + "\nProdi: " + prodi + " (" + kelas + ")\nEmail: " + email;
    }



}
