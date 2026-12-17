package TugasPraktikumPBO_P10;

class Bentuk {
    public double luas() {
        return 0;
    }
}

class PersegiPanjang extends Bentuk {
    private double panjang, lebar;

    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    public double luas() {
        return panjang * lebar;
    }
}

class BujurSangkar extends Bentuk {
    private double sisi;

    public BujurSangkar(double sisi) {
        this.sisi = sisi;
    }

    @Override
    public double luas() {
        return sisi * sisi;
    }
}

class Segitiga extends Bentuk {
    private double alas, tinggi;

    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }
}

class Lingkaran extends Bentuk {
    private double jariJari;

    public Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    @Override
    public double luas() {
        return Math.PI * jariJari * jariJari;
    }
}

public class MainBentuk {
    public static void main(String[] args) {
        Bentuk[] daftarBentuk = {
            new PersegiPanjang(10, 5),
            new BujurSangkar(6),
            new Segitiga(8, 4),
            new Lingkaran(7)
        };

        for (Bentuk b : daftarBentuk) {
            System.out.println(b.getClass().getSimpleName() + " -> Luas: " + b.luas());
        }
    }
}
