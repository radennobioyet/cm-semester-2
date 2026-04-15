class Peminjaman {
    String nim, nama, judul;
    int lamaPinjam, denda;

    Peminjaman(String nim, String nama, String judul, int lamaPinjam) {
        this.nim = nim;
        this.nama = nama;
        this.judul = judul;
        this.lamaPinjam = lamaPinjam;
        hitungDenda();
    }

    void hitungDenda() {
        int batas = 5;
        int telat = lamaPinjam - batas;

        if (telat > 0) {
            denda = telat * 2000;
        } else {
            denda = 0;
        }
    }

    void tampil() {
        System.out.printf("%-6s | %-5s | %-12s | %2d hari | Denda: %d\n",
                nim, nama, judul, lamaPinjam, denda);
    }
}