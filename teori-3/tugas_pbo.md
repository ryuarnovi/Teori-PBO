classDiagram
direction TB
    class Bibit {
        +String nama
        +String varietas
        +int harga
        +getNama() String
        +setNama(String nama)
        +getVarietas() String
        +setVarietas(String varietas)
        +getHarga() int
        +setHarga(int harga)
        +tampilkanDetail()
    }

    class Bibit1 {
        +nama = "Kelapa Sawit"
        +varietas = "Tenera"
        +harga = 50000
        +getNama()
        +setNama()
        +getVarietas()
        +setVarietas()
        +getHarga()
        +setHarga()
        +tampilkanDetail()
    }

    class Bibit2 {
        +nama = "Karet"
        +varietas = "PB 260"
        +harga = 35000
        +getNama()
        +setNama()
        +getVarietas()
        +setVarietas()
        +getHarga()
        +setHarga()
        +tampilkanDetail()
    }

    class Bibit3 {
        +nama = "Kopi"
        +varietas = "Robusta"
        +harga = 25000
        +getNama()
        +setNama()
        +getVarietas()
        +setVarietas()
        +getHarga()
        +setHarga()
        +tampilkanDetail()
    }

    Bibit -- Bibit1
    Bibit -- Bibit2
    Bibit -- Bibit3
