classDiagram
direction TB
    class Kendaraan {
        +String merk
        +String model
        +Kendaraan(String merk, String model)
        +getMerk() String
        +setMerk(String merk)
        +getModel() String
        +setModel(String model)
        +tampilkanInfo()
    }

    class Mobil {
        +int jumlahPintu
        +Mobil(String merk, String model, int jumlahPintu)
        +getJumlahPintu() int
        +setJumlahPintu(int jumlahPintu)
        +tampilkanInfo()$
    }

    class Motor {
        +boolean adaBagasi
        +Motor(String merk, String model, boolean adaBagasi)
        +isAdaBagasi() boolean
        +setAdaBagasi(boolean adaBagasi)
        +tampilkanInfo()$
    }

    Kendaraan <|-- Mobil : Inheritance
    Kendaraan <|-- Motor : Inheritance

    class Mobil1 {
        +merk = "Toyota"
        +model = "Avanza"
        +jumlahPintu = 4
        +tampilkanInfo()
    }

    class Motor1 {
        +merk = "Honda"
        +model = "Vario"
        +adaBagasi = true
        +tampilkanInfo()
    }

    class Motor2 {
        +merk = "Yamaha"
        +model = "NMAX"
        +adaBagasi = true
        +tampilkanInfo()
    }

    Mobil -- Mobil1
    Motor -- Motor1
    Motor -- Motor2
