public class PengunjungCafe20 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
    System.out.println("Meja " + nomorMeja + " - Daftar Nama Pengunjung:");
    for (String nama : namaPengunjung) {
        System.out.println("- " + nama);
    }
}

    static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra");

        daftarPengunjung("Andi");
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");
    }
    
}
