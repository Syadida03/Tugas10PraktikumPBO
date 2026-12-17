package TugasPraktikumPBO_P10;

interface InfoUniversitas {
    void tampilkanData();
}

class UniversitasCianjur implements InfoUniversitas {
    private String namaUniversitas = "Universitas Suryakancana";
    private String alamat = "Pasir Gede";
    private String telepon = "08123-3210-3123";
    private String provinsi = "Jawa Barat";
    private String negara = "Indonesia";

    @Override
    public void tampilkanData() {
        System.out.println("==========================================");
        System.out.println("           Data Universitas Cianjur");
        System.out.println("==========================================");
        System.out.println("Nama Universitas : " + namaUniversitas);
        System.out.println("Alamat           : " + alamat);
        System.out.println("Telepon          : " + telepon);
        System.out.println("Provinsi         : " + provinsi);
        System.out.println("Negara           : " + negara);
        System.out.println("==========================================");
    }
}

public class MainUniversitas {
    public static void main(String[] args) {
        InfoUniversitas univ = new UniversitasCianjur();
        univ.tampilkanData();
    }
}
