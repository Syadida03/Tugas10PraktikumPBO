package TugasPraktikumPBO_P10;

public class Main_No4 {
    public static void main(String[] args) {
        Komik komik = new Komik(100, "Naruto", "Masashi Kishimoto");
        Games game = new Games(50, "Uncharted", "Neil Druckmann");

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}

class Produk {
    // 'public' diubah menjadi 'protected' 
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return "Judul: " + judul + ", Penulis: " + penulis;
    }
}

class Komik extends Produk {
    private int jumlahHalaman;

    public Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        // --------------------------------
        return "Komik | Judul: " + judul + ", Penulis: " + penulis + ", Jumlah Halaman: " + jumlahHalaman;
    }
}

class Games extends Produk {
    private int waktuMain;

    public Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        //-----------------------------------
        return "Games | Judul: " + judul + ", Penulis: " + penulis + ", Waktu Main: " + waktuMain + " jam";
    }
}


