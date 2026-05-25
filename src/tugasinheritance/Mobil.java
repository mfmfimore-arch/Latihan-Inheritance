package tugasinheritance;

public class Mobil {

    // === 5 ATRIBUT ===
    private String nopol;
    private String merek;
    private String model;
    private int    tahun;
    private double harga;

    // === CONSTRUCTOR 1: Tanpa parameter ===
    public Mobil() {
        this.nopol  = "XX 0000 XX";
        this.merek  = "Unknown";
        this.model  = "Unknown";
        this.tahun  = 2000;
        this.harga  = 0.0;
    }

    // === CONSTRUCTOR 2: Sebagian parameter ===
    public Mobil(String nopol, String merek) {
        this.nopol  = nopol;
        this.merek  = merek;
        this.model  = "Standard";
        this.tahun  = 2020;
        this.harga  = 150000000.0;
    }

    // === CONSTRUCTOR 3: Semua parameter ===
    public Mobil(String nopol, String merek, String model, int tahun, double harga) {
        this.nopol  = nopol;
        this.merek  = merek;
        this.model  = model;
        this.tahun  = tahun;
        this.harga  = harga;
    }

    // =========================================
    // METHOD TANPA NILAI BALIK (void)
    // =========================================

    public void setNopol(String nopol)   { this.nopol = nopol; }
    public void setMerek(String merek)   { this.merek = merek; }
    public void setModel(String model)   { this.model = model; }
    public void setTahun(int tahun)      { this.tahun = tahun; }
    public void setHarga(double harga)   { this.harga = harga; }

    public void tampilkanInfo() {
        System.out.println("=============================");
        System.out.println("Nopol  : " + nopol);
        System.out.println("Merek  : " + merek);
        System.out.println("Model  : " + model);
        System.out.println("Tahun  : " + tahun);
        System.out.println("Harga  : Rp " + harga);
        System.out.println("=============================");
    }

    // CREATE — INSERT SQL (void)
    public void create() {
        String sql = "INSERT INTO mobil (nopol, merek, model, tahun, harga) " +
                     "VALUES ('" + nopol + "', '" + merek + "', '" + model + "', "
                     + tahun + ", " + harga + ")";
        System.out.println("[CREATE] " + sql);
    }

    // DELETE — DELETE SQL (void)
    public void delete() {
        String sql = "DELETE FROM mobil WHERE nopol = '" + nopol + "'";
        System.out.println("[DELETE] " + sql);
    }

    // =========================================
    // METHOD DENGAN NILAI BALIK (return)
    // =========================================

    public String getNopol()   { return nopol; }
    public String getMerek()   { return merek; }
    public String getModel()   { return model; }
    public int    getTahun()   { return tahun; }
    public double getHarga()   { return harga; }

    // READ — SELECT SQL (return String)
    public String read() {
        String sql = "SELECT * FROM mobil WHERE nopol = '" + nopol + "'";
        System.out.println("[READ] " + sql);
        return sql;
    }

    // UPDATE — UPDATE SQL (return String)
    public String update() {
        String sql = "UPDATE mobil SET merek='" + merek + "', model='" + model +
                     "', tahun=" + tahun + ", harga=" + harga +
                     " WHERE nopol='" + nopol + "'";
        System.out.println("[UPDATE] " + sql);
        return sql;
    }

    // Cek apakah mobil masih baru (<= 3 tahun) (return boolean)
    public boolean isMobilBaru() {
        return (2025 - this.tahun) <= 3;
    }
}
