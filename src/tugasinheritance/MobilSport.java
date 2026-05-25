package tugasinheritance;

public class MobilSport extends Mobil {

    // === 2 ATRIBUT TAMBAHAN ===
    private int     topSpeed;   // km/h
    private boolean turbo;

    // Constructor subclass
    public MobilSport(String nopol, String merek, String model,
                      int tahun, double harga,
                      int topSpeed, boolean turbo) {
        super(nopol, merek, model, tahun, harga);
        this.topSpeed = topSpeed;
        this.turbo    = turbo;
    }

    // === METHOD TAMBAHAN 1 — void ===
    public void tampilkanSpesifikasi() {
        System.out.println("=============================");
        System.out.println("Mobil Sport  : " + getMerek() + " " + getModel());
        System.out.println("Top Speed    : " + topSpeed + " km/h");
        System.out.println("Turbo        : " + (turbo ? "Ya" : "Tidak"));
        System.out.println("=============================");
    }

    // === METHOD TAMBAHAN 2 — return String ===
    public String getKategori() {
        String kategori;
        if (topSpeed >= 300) {
            kategori = "Supercar";
        } else if (topSpeed >= 200) {
            kategori = "Sport";
        } else {
            kategori = "Semi-Sport";
        }
        System.out.println("[KATEGORI] " + getMerek() + " termasuk: " + kategori);
        return kategori;
    }

    public int     getTopSpeed() { return topSpeed; }
    public boolean isTurbo()     { return turbo; }
}