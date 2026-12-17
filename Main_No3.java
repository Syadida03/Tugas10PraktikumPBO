package TugasPraktikumPBO_P10;

class Produk {
    // [NO. 3] Masih menggunakan akses 'public' pada property superclass
    public String judul;
    public String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    // [NO. 3] Method di superclass yang nantinya di-override subclass
    public String getInfoProduk() {
        return "Judul: " + judul + ", Penulis: " + penulis;
    }
}

class Komik extends Produk {
    public int jumlahHalaman;

    public Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    // [NO. 3] Override mengembalikan property superclass (judul, penulis) + subclass (jumlahHalaman)
    @Override
    public String getInfoProduk() {
        return "Komik | " + super.getInfoProduk() + ", Jumlah Halaman: " + jumlahHalaman;
    }
}

class Games extends Produk {
    public int waktuMain;

    public Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    // [NO. 3] Override mengembalikan property superclass (judul, penulis) + subclass (waktuMain)
    @Override
    public String getInfoProduk() {
        return "Games | " + super.getInfoProduk() + ", Waktu Main: " + waktuMain + " jam";
    }
}

public class Main_No3 {
    public static void main(String[] args) {
        Komik komik = new Komik(100, "Naruto", "Masashi Kishimoto");
        Games game = new Games(50, "Uncharted", "Neil Druckmann");

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}
