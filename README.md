# SIM-RJ — Sistem Manajemen Rawat Jalan & Janji Temu Rumah Sakit

![Java](https://img.shields.io/badge/Java-17%2B-orange?logo=openjdk)
![OOP](https://img.shields.io/badge/Paradigm-Object--Oriented-blue)
![Status](https://img.shields.io/badge/Status-Academic%20Project-yellow)
![License](https://img.shields.io/badge/License-MIT-green)

Aplikasi simulasi pelayanan **rawat jalan** rumah sakit berbasis **Java** yang menerapkan konsep **Object-Oriented Programming (OOP)**. Proyek ini dibuat sebagai **Ujian Akhir Semester (UAS)** mata kuliah **Praktikum Pemrograman Berbasis Objek**.

---

## Daftar Isi

- [Tentang Proyek](#-tentang-proyek)
- [Fitur Utama](#-fitur-utama)
- [Konsep OOP yang Diterapkan](#-konsep-oop-yang-diterapkan)
- [Struktur Class](#-struktur-class)
- [Diagram UML](#-diagram-uml)
- [Prasyarat](#-prasyarat)
- [Cara Menjalankan](#-cara-menjalankan)
- [Panduan Demonstrasi](#-panduan-demonstrasi)
- [Pengujian](#-pengujian)
- [Keterbatasan](#-keterbatasan)
- [Struktur Direktori](#-struktur-direktori)
- [Lisensi](#-lisensi)
- [Penulis](#-penulis)

---

## Tentang Proyek

**SIM-RJ** (Sistem Manajemen Rawat Jalan & Janji Temu Rumah Sakit) adalah aplikasi berbasis **console (CLI)** yang mensimulasikan alur pelayanan rawat jalan di rumah sakit — mulai dari pendaftaran pasien, pemilihan dokter, pembuatan janji temu, check-in, hingga pencatatan hasil kunjungan dan pembuatan laporan.

Tujuan utama proyek ini adalah **menerapkan konsep OOP** (encapsulation, inheritance, abstract class, interface, polymorphism, relationship, collection, dan design pattern) dalam sebuah simulasi proses bisnis yang nyata dan mudah dipahami.

---

## Fitur Utama

| No | Fitur | Deskripsi |
|----|-------|-----------|
| 1 | **Registrasi Pasien** | Input identitas pasien, otomatis menghasilkan ID pasien (`PAT-xxx`) dan nomor rekam medis (`RM-xxx`) |
| 2 | **Daftar Pasien** | Menampilkan seluruh pasien yang telah terdaftar |
| 3 | **Info Dokter & Jadwal** | Menampilkan dokter, poli, tanggal/jam praktik, dan sisa kuota |
| 4 | **Buat Janji Temu** | Membuat appointment berdasarkan jadwal dokter yang tersedia (`APT-xxx`) |
| 5 | **Lihat / Batalkan Janji Temu** | Melihat daftar janji temu dan membatalkannya |
| 6 | **Check-in & Antrean** | Check-in pasien dan generate nomor antrean (`A-x`) |
| 7 | **Selesaikan Pemeriksaan** | Menyimpan catatan kunjungan (`VIS-xxx`) dan mengubah status menjadi `SELESAI` |
| 8 | **Laporan Rawat Jalan** | Ringkasan statistik: pasien, janji temu, check-in, selesai, dibatalkan, kunjungan |
| 9 | **Ganti Metode Notifikasi** | Beralih antara `ConsoleNotifier` dan `EmailNotifier` (Strategy Pattern) |

---

## Konsep OOP yang Diterapkan

### 1. **Encapsulation**
Atribut class dibuat `private`, diakses melalui getter/method publik.

```java
public abstract class Person {
    private String id;
    private String name;
    // getter, setter, method publik
}
