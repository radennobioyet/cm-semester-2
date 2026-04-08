public class Peminjaman {
    Mahasiswa mhs;
    Buku buku;
    int lamaPinjam;
    int batasPinjam = 5; // Batas maksimal sesuai ketentuan [cite: 23, 27]
    int terlambat;
    int denda;

    public Peminjaman(Mahasiswa mhs, Buku buku, int lamaPinjam) {
        this.mhs = mhs;
        this.buku = buku;
        this.lamaPinjam = lamaPinjam;
        hitungDenda(); // Otomatis hitung saat objek dibuat [cite: 15]
    }

    public void hitungDenda() {
        if (lamaPinjam > batasPinjam) {
            terlambat = lamaPinjam - batasPinjam;
            denda = terlambat * 2000; // Denda Rp 2.000 per hari [cite: 24]
        } else {
            terlambat = 0;
            denda = 0; // Jika tidak terlambat denda = 0 [cite: 25]
        }
    }

    public void tampilPeminjaman() {
        System.out.println(mhs.nama + " | " + buku.judul + " | Lama: " + lamaPinjam + 
                           " | Terlambat: " + terlambat + " | Denda: " + denda);
    }
}