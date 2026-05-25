package tugasinheritance;

public class TugasInheritance {
    public static void main(String[] args) {
     

        System.out.println("\n===== OBJECT DARI CONSTRUCTOR 1 (default) =====");
        Mobil mobil1 = new Mobil();
        mobil1.tampilkanInfo();
        mobil1.create();
        mobil1.read();
        mobil1.update();
        mobil1.delete();
        System.out.println("Mobil Baru? " + mobil1.isMobilBaru());

        System.out.println("\n===== OBJECT DARI CONSTRUCTOR 2 (nopol + merek) =====");
        Mobil mobil2 = new Mobil("DA 1234 AB", "Toyota");
        mobil2.setModel("Avanza");
        mobil2.setTahun(2023);
        mobil2.tampilkanInfo();
        mobil2.create();
        mobil2.read();
        mobil2.update();
        mobil2.delete();
        System.out.println("Mobil Baru? " + mobil2.isMobilBaru());

        System.out.println("\n===== OBJECT DARI CONSTRUCTOR 3 (semua parameter) =====");
        Mobil mobil3 = new Mobil("B 5678 CD", "Honda", "Civic", 2022, 350000000.0);
        mobil3.tampilkanInfo();
        mobil3.create();
        mobil3.read();
        mobil3.update();
        mobil3.delete();
        System.out.println("Mobil Baru? " + mobil3.isMobilBaru());

        System.out.println("\n===== OBJECT SUBCLASS (MobilSport) =====");
        MobilSport sport = new MobilSport(
            "B 9999 ZZ", "Lamborghini", "Huracan",
            2024, 5000000000.0, 325, true
        );
        sport.tampilkanInfo();          // method dari parent
        sport.create();                 // method dari parent
        sport.read();                   // method dari parent
        sport.update();                 // method dari parent
        sport.delete();                 // method dari parent
        System.out.println("Mobil Baru? " + sport.isMobilBaru()); // method parent
        sport.tampilkanSpesifikasi();   // method subclass
        sport.getKategori();            // method subclass
    }
}   
    
    

