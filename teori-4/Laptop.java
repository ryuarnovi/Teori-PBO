public class Laptop {
    // Attributes (private)
    private String merk;
    private String prosesor;
    private int harga;

    // Constructor
    public Laptop(String merk, String prosesor, int harga) {
        this.merk = merk;
        this.prosesor = prosesor;
        this.harga = harga;
    }

    // Getter and Setter for merk
    public String getMerk() {
        return merk;
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    // Getter and Setter for prosesor
    public String getProsesor() {
        return prosesor;
    }

    public void setProsesor(String prosesor) {
        this.prosesor = prosesor;
    }

    // Getter and Setter for harga
    public int getHarga() {
        return harga;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    // Method to display specifications
    public void tampilkanSpesifikasi() {
        System.out.println("Spesifikasi Laptop:");
        System.out.println("- Merk     : " + this.merk);
        System.out.println("- Prosesor : " + this.prosesor);
        System.out.println("- Harga    : Rp " + this.harga);
        System.out.println("---------------------------");
    }

    // Main Method to create 3 objects
    public static void main(String[] args) {
        // Object 1: ASUS
        Laptop laptop1 = new Laptop("ASUS", "Intel i7", 15000000);
        
        // Object 2: MacBook
        Laptop laptop2 = new Laptop("MacBook", "M3", 20000000);
        
        // Object 3: Lenovo
        Laptop laptop3 = new Laptop("Lenovo", "Ryzen 7", 12000000);

        // Displaying details for each object
        laptop1.tampilkanSpesifikasi();
        laptop2.tampilkanSpesifikasi();
        laptop3.tampilkanSpesifikasi();
    }
}
