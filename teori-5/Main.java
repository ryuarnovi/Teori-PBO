// Base Class
class Kendaraan {
    private String merk;
    private String model;

    // Constructor
    public Kendaraan(String merk, String model) {
        this.merk = merk;
        this.model = model;
    }

    // Getters and Setters
    public String getMerk() { return merk; }
    public void setMerk(String merk) { this.merk = merk; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    // Method to be overridden
    public void tampilkanInfo() {
        System.out.println("Kendaraan: " + merk + " " + model);
    }
}

// Subclass Mobil (Inheritance)
class Mobil extends Kendaraan {
    private int jumlahPintu;

    public Mobil(String merk, String model, int jumlahPintu) {
        super(merk, model);
        this.jumlahPintu = jumlahPintu;
    }

    public int getJumlahPintu() { return jumlahPintu; }
    public void setJumlahPintu(int jumlahPintu) { this.jumlahPintu = jumlahPintu; }

    // Overriding Method
    @Override
    public void tampilkanInfo() {
        System.out.println("Detail Mobil:");
        System.out.println("- Merk         : " + getMerk());
        System.out.println("- Model        : " + getModel());
        System.out.println("- Jumlah Pintu : " + jumlahPintu);
        System.out.println("---------------------------");
    }
}

// Subclass Motor (Inheritance)
class Motor extends Kendaraan {
    private boolean adaBagasi;

    public Motor(String merk, String model, boolean adaBagasi) {
        super(merk, model);
        this.adaBagasi = adaBagasi;
    }

    public boolean isAdaBagasi() { return adaBagasi; }
    public void setAdaBagasi(boolean adaBagasi) { this.adaBagasi = adaBagasi; }

    // Overriding Method
    @Override
    public void tampilkanInfo() {
        System.out.println("Detail Motor:");
        System.out.println("- Merk       : " + getMerk());
        System.out.println("- Model      : " + getModel());
        System.out.println("- Ada Bagasi : " + (adaBagasi ? "Ya" : "Tidak"));
        System.out.println("---------------------------");
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {
        // Objek 1: Mobil
        Mobil mobil1 = new Mobil("Toyota", "Avanza", 4);
        
        // Objek 2: Motor
        Motor motor1 = new Motor("Honda", "Vario", true);
        
        // Objek 3: Motor
        Motor motor2 = new Motor("Yamaha", "NMAX", true);

        // Memanggil method yang telah di-override
        mobil1.tampilkanInfo();
        motor1.tampilkanInfo();
        motor2.tampilkanInfo();
    }
}
