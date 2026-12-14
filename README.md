# SIM-RJ — Sistem Manajemen Rawat Jalan & Janji Temu Rumah Sakit

![Java](https://img.shields.io/badge/Java-17%2B-orange?logo=openjdk)
![OOP](https://img.shields.io/badge/Paradigm-Object--Oriented-blue)
![Status](https://img.shields.io/badge/Status-Academic%20Project-yellow)
![License](https://img.shields.io/badge/License-MIT-green)

[![Tonton Video Demo](https://img.shields.io/badge/YouTube-Tonton%20Video%20Demo-red?logo=youtube)](https://youtu.be/3Y2WvD1bBtQ)

Aplikasi simulasi pelayanan **rawat jalan** rumah sakit berbasis **Java** yang menerapkan konsep **Object-Oriented Programming (OOP)**. Proyek ini dibuat sebagai **Ujian Akhir Semester (UAS)** mata kuliah **Praktikum Pemrograman Berbasis Objek**.

---

## Tentang Proyek

**SIM-RJ** (Sistem Manajemen Rawat Jalan & Janji Temu Rumah Sakit) adalah aplikasi berbasis **console (CLI)** yang mensimulasikan alur pelayanan rawat jalan di rumah sakit, mulai dari pendaftaran pasien, pemilihan dokter, pembuatan janji temu, check-in, hingga pencatatan hasil kunjungan dan pembuatan laporan.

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

### 1. Encapsulation

Atribut class dibuat `private`, diakses melalui getter/method publik.

```java
public abstract class Person {
    private String id;
    private String name;
    // getter, setter, method publik
}
```

### 2. Inheritance

`Patient`, `Doctor`, dan `RegistrationOfficer` mewarisi `Person`.

```java
public class Patient extends Person { ... }
public class Doctor extends Person implements Schedulable { ... }
public class RegistrationOfficer extends Person { ... }
```

### 3. Abstract Class

`Person` adalah abstract class dengan method `getRole()` yang wajib diimplementasikan turunannya.

```java
public abstract class Person {
    public abstract String getRole();
}
```

### 4. Interface

- `Schedulable` → diterapkan oleh `Doctor` untuk cek ketersediaan jadwal.
- `Notifiable` → diterapkan oleh `ConsoleNotifier` & `EmailNotifier`.

```java
public interface Notifiable {
    void notify(String message);
}
```

### 5. Polymorphism

Variabel bertipe `Notifiable` dapat menampung objek `ConsoleNotifier` maupun `EmailNotifier`.

```java
Notifiable notifier = new EmailNotifier();
notifier.notify("Janji temu berhasil dibuat");
```

### 6. Relationship

- **Association** → `Appointment` ↔ `Patient`, `Doctor`, `DoctorSchedule`
- **Aggregation** → `Clinic` ◇— `Doctor`
- **Composition** → `Appointment` ◆— `QueueTicket`

### 7. Collection

Menggunakan `ArrayList` untuk menyimpan data pasien, dokter, poli, janji temu, dan kunjungan.

### 8. Design Pattern: Strategy

Sistem notifikasi dapat diganti saat runtime tanpa mengubah logika bisnis utama.

---

## Struktur Class

Aplikasi ini terdiri dari **13 class** dan **2 interface**:

| No | Nama | Tipe | Tanggung Jawab |
|----|------|------|----------------|
| 1 | `Person` | Abstract Class | Induk dari Patient, Doctor, RegistrationOfficer |
| 2 | `Patient` | Class | Data pasien & rekam medis |
| 3 | `Doctor` | Class | Data dokter & jadwal praktik |
| 4 | `RegistrationOfficer` | Class | Data petugas pendaftaran |
| 5 | `Clinic` | Class | Data poli & daftar dokter |
| 6 | `DoctorSchedule` | Class | Tanggal, jam, kuota praktik |
| 7 | `Appointment` | Class | Data janji temu |
| 8 | `QueueTicket` | Class | Nomor antrean |
| 9 | `OutpatientVisit` | Class | Catatan kunjungan pasien |
| 10 | `HospitalService` | Class | Logika bisnis utama |
| 11 | `HospitalApp` | Class | Entry point & menu interaktif |
| 12 | `ConsoleNotifier` | Class | Notifikasi via console |
| 13 | `EmailNotifier` | Class | Simulasi notifikasi email |
| 14 | `Schedulable` | Interface | Kontrak pengecekan jadwal |
| 15 | `Notifiable` | Interface | Kontrak pengiriman notifikasi |

---

## Diagram UML

<details>
<summary>📊 Klik untuk melihat Diagram UML</summary>

![Diagram UML SIM-RJ](docs/CLASS_DIAGRAM.png)

</details>

Diagram mencakup seluruh relasi antar class (inheritance, association, aggregation, composition) serta penerapan interface.

---

## Video Demo

Demonstrasi lengkap aplikasi SIM-RJ — mulai dari penjelasan konsep OOP hingga demo seluruh fitur — dapat dilihat di YouTube:

[![Tonton Video Demo SIM-RJ](https://img.youtube.com/vi/3Y2WvD1bBtQ/maxresdefault.jpg)](https://youtu.be/3Y2WvD1bBtQ)

🔗 **Link:** [https://youtu.be/3Y2WvD1bBtQ](https://youtu.be/3Y2WvD1bBtQ)


## Penulis

**M. Akmal Marsya Habiby**
- NRP: 3125600040
- Mata Kuliah: Praktikum Pemrograman Berbasis Objek
- Program Studi: S.Tr. Teknik Informatika
- Universitas: Politeknik Elektronika Negeri Surabaya

