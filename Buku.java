class Buku {
    String kode, judul;
    int tahun;

    Buku(String kode, String judul, int tahun) {
        this.kode = kode;
        this.judul = judul;
        this.tahun = tahun;
    }

    void tampil() {
        System.out.printf("%-5s | %-12s | %d\n", kode, judul, tahun);
    }
}