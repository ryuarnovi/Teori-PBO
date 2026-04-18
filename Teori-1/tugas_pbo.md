classDiagram
    class Mahasiswa {
        +String nim
        +String nama
        +String jurusan
        +int angkatan
        +double ipk
        +tampilkanData()
        +inputMataKuliah()
        +hitungIpk()
        +ubahAlamat()
        +cetakKTM()
    }

    class Dosen {
        +String nidn
        +String nama
        +String email
        +String spesialisasi
        +String jabatan
        +inputNilai()
        +beriMateri()
        +absensiMahasiswa()
        +penelitian()
        +tampilkanProfil()
    }

    class Mobil {
        +String merk
        +String tipe
        +String warna
        +int tahunProduksi
        +String nomorPlat
        +nyalakanMesin()
        +tambahKecepatan()
        +pengereman()
        +gantiWarna()
        +cekBahanBakar()
    }

    class Buku {
        +String judul
        +String penulis
        +String penerbit
        +int tahunTerbit
        +String isbn
        +pinjamBuku()
        +kembalikanBuku()
        +ubahHarga()
        +cekKetersediaan()
        +tampilkanDetail()
    }

    class Smartphone {
        +String merk
        +String model
        +int ram
        +int storage
        +String sistemOperasi
        +panggil()
        +kirimPesan()
        +ambilFoto()
        +cekBaterai()
        +resetPabrik()
    }

    %% Objek Mahasiswa (Lengkap 3 Section: Nama, Atribut, Method)
    class mhs1 {
        +nim: A11.2023.001
        +nama: Budi_Santoso
        +jurusan: Informatika
        +angkatan: 2023
        +ipk: 3.8
        +tampilkanData()
        +inputMataKuliah()
        +hitungIpk()
        +ubahAlamat()
        +cetakKTM()
    }
    class mhs2 {
        +nim: A11.2023.002
        +nama: Siti_Aminah
        +jurusan: Informatika
        +angkatan: 2023
        +ipk: 3.9
        +tampilkanData()
        +inputMataKuliah()
        +hitungIpk()
        +ubahAlamat()
        +cetakKTM()
    }
    class mhs3 {
        +nim: A11.2023.003
        +nama: Andi_Wijaya
        +jurusan: Sistem_Informasi
        +angkatan: 2023
        +ipk: 3.7
        +tampilkanData()
        +inputMataKuliah()
        +hitungIpk()
        +ubahAlamat()
        +cetakKTM()
    }

    %% Objek Dosen
    class dosen1 {
        +nidn: 0612038501
        +nama: Dr_Rudi_Hermawan
        +email: rudi@univ.ac.id
        +spesialisasi: AI
        +jabatan: Lektor
        +inputNilai()
        +beriMateri()
        +absensiMahasiswa()
        +penelitian()
        +tampilkanProfil()
    }
    class dosen2 {
        +nidn: 0612038502
        +nama: Dr_Lestari_Putri
        +email: lestari@univ.ac.id
        +spesialisasi: SE
        +jabatan: Asisten_Ahli
        +inputNilai()
        +beriMateri()
        +absensiMahasiswa()
        +penelitian()
        +tampilkanProfil()
    }
    class dosen3 {
        +nidn: 0612038503
        +nama: Dr_Hendra_Kusuma
        +email: hendra@univ.ac.id
        +spesialisasi: Data_Science
        +jabatan: Lektor_Kepala
        +inputNilai()
        +beriMateri()
        +absensiMahasiswa()
        +penelitian()
        +tampilkanProfil()
    }

    %% Objek Mobil
    class mobil1 {
        +merk: Toyota
        +tipe: Avanza
        +warna: Hitam
        +tahunProduksi: 2022
        +nomorPlat: H_1234_AB
        +nyalakanMesin()
        +tambahKecepatan()
        +pengereman()
        +gantiWarna()
        +cekBahanBakar()
    }
    class mobil2 {
        +merk: Honda
        +tipe: Civic
        +warna: Merah
        +tahunProduksi: 2023
        +nomorPlat: B_9999_XYZ
        +nyalakanMesin()
        +tambahKecepatan()
        +pengereman()
        +gantiWarna()
        +cekBahanBakar()
    }
    class mobil3 {
        +merk: Suzuki
        +tipe: Ertiga
        +warna: Putih
        +tahunProduksi: 2021
        +nomorPlat: L_5678_CD
        +nyalakanMesin()
        +tambahKecepatan()
        +pengereman()
        +gantiWarna()
        +cekBahanBakar()
    }

    %% Objek Buku
    class buku1 {
        +judul: Pemrograman_Java
        +penulis: James_Gosling
        +penerbit: Oracle_Press
        +tahunTerbit: 2020
        +isbn: 978-602-123
        +pinjamBuku()
        +kembalikanBuku()
        +ubahHarga()
        +cekKetersediaan()
        +tampilkanDetail()
    }
    class buku2 {
        +judul: Algoritma_Struktur_Data
        +penulis: Robert_Lafore
        +penerbit: Pearson
        +tahunTerbit: 2019
        +isbn: 978-602-456
        +pinjamBuku()
        +kembalikanBuku()
        +ubahHarga()
        +cekKetersediaan()
        +tampilkanDetail()
    }
    class buku3 {
        +judul: Basis_Data
        +penulis: CJ_Date
        +penerbit: Addison_Wesley
        +tahunTerbit: 2018
        +isbn: 978-602-789
        +pinjamBuku()
        +kembalikanBuku()
        +ubahHarga()
        +cekKetersediaan()
        +tampilkanDetail()
    }

    %% Objek Smartphone
    class hp1 {
        +merk: Samsung
        +model: Galaxy_S24
        +ram: 12GB
        +storage: 512GB
        +sistemOperasi: Android
        +panggil()
        +kirimPesan()
        +ambilFoto()
        +cekBaterai()
        +resetPabrik()
    }
    class hp2 {
        +merk: Xiaomi
        +model: 14_Ultra
        +ram: 16GB
        +storage: 512GB
        +sistemOperasi: Android
        +panggil()
        +kirimPesan()
        +ambilFoto()
        +cekBaterai()
        +resetPabrik()
    }
    class hp3 {
        +merk: Apple
        +model: iPhone_15_Pro
        +ram: 8GB
        +storage: 256GB
        +sistemOperasi: iOS
        +panggil()
        +kirimPesan()
        +ambilFoto()
        +cekBaterai()
        +resetPabrik()
    }

    %% Relasi objek ke class
    Mahasiswa <|-- mhs1
    Mahasiswa <|-- mhs2
    Mahasiswa <|-- mhs3

    Dosen <|-- dosen1
    Dosen <|-- dosen2
    Dosen <|-- dosen3

    Mobil <|-- mobil1
    Mobil <|-- mobil2
    Mobil <|-- mobil3

    Buku <|-- buku1
    Buku <|-- buku2
    Buku <|-- buku3

    Smartphone <|-- hp1
    Smartphone <|-- hp2
    Smartphone <|-- hp3
