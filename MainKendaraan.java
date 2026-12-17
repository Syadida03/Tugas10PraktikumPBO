package TugasPraktikumPBO_P10;

// Superclass
class Kendaraan {
    public String model;

    public void informasi() {
        System.out.println("Model Kendaraan: " + model);
    }
}

class Mobil extends Kendaraan {
    public String nama;
    public String jenis;

    // Override method informasi() dari Kendaraan
    @Override
    public void informasi() {
        System.out.println("Mobil      -> Nama: " + nama + ", Jenis: " + jenis + ", Model: " + model);
    }
}

class Pesawat extends Kendaraan {
    public String nama;
    public String jenis;

    // Override method informasi() dari Kendaraan
    @Override
    public void informasi() {
        System.out.println("Pesawat    -> Nama: " + nama + ", Jenis: " + jenis + ", Model: " + model);
    }
}

class KapalLaut extends Kendaraan {
    public String nama;
    public String jenis;

    // Override method informasi() dari Kendaraan
    @Override
    public void informasi() {
        System.out.println("Kapal Laut -> Nama: " + nama + ", Jenis: " + jenis + ", Model: " + model);
    }
}

// Class Utama
public class MainKendaraan {
    public static void main(String[] args) {
        // Instansiasi dan pengisian atribut objek Mobil
        Mobil mobil = new Mobil();
        mobil.nama = "Avanza";
        mobil.jenis = "MPV";
        mobil.model = "Darat";

        // Instansiasi dan pengisian atribut objek Pesawat
        Pesawat pesawat = new Pesawat();
        pesawat.nama = "Boeing 737";
        pesawat.jenis = "Komersial";
        pesawat.model = "Udara";

        // Instansiasi dan pengisian atribut objek KapalLaut
        KapalLaut kapal = new KapalLaut();
        kapal.nama = "KM Kelud";
        kapal.jenis = "Penumpang";
        kapal.model = "Laut";

        // Memanggil method informasi() masing-masing objek
        mobil.informasi();
        pesawat.informasi();
        kapal.informasi();
    }
}
