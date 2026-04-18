classDiagram
direction TB
    class Laptop {
        +String merk
        +String prosesor
        +int harga
        +Laptop(String merk, String prosesor, int harga)
        +getMerk() String
        +setMerk(String merk)
        +getProsesor() String
        +setProsesor(String prosesor)
        +getHarga() int
        +setHarga(int harga)
        +tampilkanSpesifikasi()
    }

    class Laptop1 {
        +merk = "ASUS"
        +prosesor = "Intel i7"
        +harga = 15000000
        +Laptop()
        +getMerk()
        +setMerk()
        +getProsesor()
        +setProsesor()
        +getHarga()
        +setHarga()
        +tampilkanSpesifikasi()
    }

    class Laptop2 {
        +merk = "MacBook"
        +prosesor = "M3"
        +harga = 20000000
        +Laptop()
        +getMerk()
        +setMerk()
        +getProsesor()
        +setProsesor()
        +getHarga()
        +setHarga()
        +tampilkanSpesifikasi()
    }

    class Laptop3 {
        +merk = "Lenovo"
        +prosesor = "Ryzen 7"
        +harga = 12000000
        +Laptop()
        +getMerk()
        +setMerk()
        +getProsesor()
        +setProsesor()
        +getHarga()
        +setHarga()
        +tampilkanSpesifikasi()
    }

    Laptop -- Laptop1
    Laptop -- Laptop2
    Laptop -- Laptop3
