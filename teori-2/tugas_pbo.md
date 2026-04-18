classDiagram
direction TB
    class KOV {
	    +String kopi
	    +String gula
	    +integer harga
	    +hitungHarga()
	    +struk()
    }

class Pelanggan1 {
    +kopi = Butter Scot
    +gula = Nomal
    +harga = 26000
    +hitungHarga()
    +struk()
}
class Pelanggan2 {
    +kopi = Americano Ice
    +gula = No Sugar
    +harga = 20000
    +hitungHarga()
    +struk()
}
class Pelanggan3 {
    +kopi = Pistacio Bliss
    +gula = Less Sugar
    +harga = 26000
    +hitungHarga()
    +struk()
}

KOV -- Pelanggan1
KOV -- Pelanggan2
KOV -- Pelanggan3