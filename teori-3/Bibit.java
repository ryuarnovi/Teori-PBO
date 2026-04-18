public class Bibit {
    // Attributes
    private String nama;
    private String varietas;
    private int harga;

    // Constructor
    public Bibit(String nama, String varietas, int harga) {
        this.nama = nama;
        this.varietas = varietas;
        this.harga = harga;
    }

    // Getter and Setter for nama
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    // Getter and Setter for varietas
    public String getVarietas() {
        return varietas;
    }

    public void setVarietas(String varietas) {
        this.varietas = varietas;
    }

    // Getter and Setter for harga
    public int getHarga() {
        return harga;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    // Method to display details
    public void tampilkanDetail() {
        System.out.println("Detail Bibit:");
        System.out.println("- Nama     : " + this.nama);
        System.out.println("- Varietas : " + this.varietas);
        System.out.println("- Harga    : Rp " + this.harga);
        System.out.println("---------------------------");
    }

    // Main Method to create 3 objects
    public static void main(String[] args) {
        // Object 1: Kelapa Sawit
        Bibit bibit1 = new Bibit("Kelapa Sawit", "Tenera", 50000);
        
        // Object 2: Karet
        Bibit bibit2 = new Bibit("Karet", "PB 260", 35000);
        
        // Object 3: Kopi
        Bibit bibit3 = new Bibit("Kopi", "Robusta", 25000);

        // Displaying details for each object
        bibit1.tampilkanDetail();
        bibit2.tampilkanDetail();
        bibit3.tampilkanDetail();
    }
}
