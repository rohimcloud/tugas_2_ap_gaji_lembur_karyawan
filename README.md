# Program Perhitungan Gaji + Lembur Karyawan (Java)

## 📄 Deskripsi Program
Program ini dibuat untuk menghitung **total penghasilan karyawan** berdasarkan:

1. **Golongan Karyawan**
2. **Jumlah Jam Lembur**

Program menerima input berupa Golongan (`A`, `B`, atau `C`) dan jumlah jam lembur (angka ≥ 0).  
Output yang ditampilkan meliputi: gaji pokok, gaji lembur, dan total penghasilan.

---

## 🧮 Aturan Perhitungan

### ✅ Gaji Pokok per Golongan

| Golongan | Gaji Pokok        |
|----------|------------------:|
| A        | Rp 5.000.000      |
| B        | Rp 6.500.000      |
| C        | Rp 9.500.000      |

### ✅ Persentase Lembur

| Jam Lembur | Persentase dari Gaji Pokok |
|------------|-----------------------------|
| 1 Jam      | 30%                         |
| 2 Jam      | 32%                         |
| 3 Jam      | 34%                         |
| 4 Jam      | 36%                         |
| ≥ 5 Jam    | 38%                         |

> **Total Penghasilan = Gaji Pokok + Gaji Lembur**

---

## 📌 Flow Program (Simplified)

```text
Input Golongan
Input Jam Lembur
↓
Tentukan gaji pokok berdasarkan golongan
↓
Tentukan persentase lembur berdasarkan jam lembur
↓
Hitung gaji lembur (gajiPokok × persenLembur)
↓
Hitung total penghasilan (gajiPokok + gajiLembur)
↓
Tampilkan ke layar (console)
```
## ✅ Contoh Output
```text
Masukkan Golongan (A/B/C): B
Masukkan Jam Lembur (>=0): 3

=========== RINCIAN PENGHASILAN ===========
Golongan                : B
Gaji Pokok              : Rp6.500.000,00
Jam Lembur              : 3 jam
Persentase Lembur       : 34 %
Gaji Lembur             : Rp2.210.000,00
--------------------------------------------
TOTAL PENGHASILAN       : Rp8.710.000,00
============================================
```
## 🛠 Cara Menjalankan Program
```sh
javac GajiLemburKaryawan.java
```
## 📚 Teknologi yang digunakan

- Java Standard Edition
- Console Input (Scanner)
- NumberFormat untuk format mata uang Rupiah
