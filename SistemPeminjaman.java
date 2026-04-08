import java.util.Scanner;

public class SistemPeminjaman {
    public static void main(String[] args) {
        // Inisialisasi Data Mahasiswa [cite: 32]
        Mahasiswa[] daftarMhs = {
            new Mahasiswa("22001", "Andi", "Teknik Informatika"),
            new Mahasiswa("22002", "Budi", "Teknik Informatika"),
            new Mahasiswa("22003", "Citra", "Sistem Informasi Bisnis")
        };

        // Inisialisasi Data Buku [cite: 34]
        Buku[] daftarBuku = {
            new Buku("B001", "Algoritma", 2020),
            new Buku("B002", "Basis Data", 2019),
            new Buku("B003", "Pemrograman", 2021),
            new Buku("B004", "Fisika", 2024)
        };

        // Inisialisasi Data Peminjaman (Array of Object) [cite: 36]
        Peminjaman[] daftarPinjam = {
            new Peminjaman(daftarMhs[0], daftarBuku[0], 7),
            new Peminjaman(daftarMhs[1], daftarBuku[1], 3),
            new Peminjaman(daftarMhs[2], daftarBuku[2], 10),
            new Peminjaman(daftarMhs[2], daftarBuku[3], 6),
            new Peminjaman(daftarMhs[0], daftarBuku[1], 4)
        };

        Scanner sc = new Scanner(System.in);
        int pilih;

        do {
            System.out.println("\n=== SISTEM PEMINJAMAN RUANG BACA JTI ===");
            System.out.println("1. Tampilkan Mahasiswa");
            System.out.println("2. Tampilkan Buku");
            System.out.println("3. Tampilkan Peminjaman");
            System.out.println("4. Urutkan Berdasarkan Denda (Terbesar)");
            System.out.println("5. Cari Berdasarkan NIM");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();

            switch (pilih) {
                case 1:
                    System.out.println("\nDaftar Mahasiswa:");
                    for (Mahasiswa m : daftarMhs) m.tampilMahasiswa();
                    break;
                case 2:
                    System.out.println("\nDaftar Buku:");
                    for (Buku b : daftarBuku) b.tampilBuku();
                    break;
                case 3:
                    System.out.println("\nData Peminjaman:");
                    for (Peminjaman p : daftarPinjam) p.tampilPeminjaman();
                    break;
                case 4:
                    // Implementasi Insertion Sort (Denda Terbesar) [cite: 20, 44]
                    for (int i = 1; i < daftarPinjam.length; i++) {
                        Peminjaman temp = daftarPinjam[i];
                        int j = i - 1;
                        while (j >= 0 && daftarPinjam[j].denda < temp.denda) {
                            daftarPinjam[j + 1] = daftarPinjam[j];
                            j--;
                        }
                        daftarPinjam[j + 1] = temp;
                    }
                    System.out.println("\nSetelah diurutkan (Denda terbesar):");
                    for (Peminjaman p : daftarPinjam) p.tampilPeminjaman();
                    break;
                case 5:
                    // Implementasi Binary Search berdasarkan NIM [cite: 21, 44]
                    // Langkah 1: Urutkan data berdasarkan NIM sebelum Binary Search
                    for (int i = 0; i < daftarPinjam.length - 1; i++) {
                        for (int j = 0; j < daftarPinjam.length - i - 1; j++) {
                            if (daftarPinjam[j].mhs.nim.compareTo(daftarPinjam[j+1].mhs.nim) > 0) {
                                Peminjaman temp = daftarPinjam[j];
                                daftarPinjam[j] = daftarPinjam[j+1];
                                daftarPinjam[j+1] = temp;
                            }
                        } 
                    }
                    
                    System.out.print("Masukkan NIM: ");
                    String cariNim = sc.next();
                    int awal = 0, akhir = daftarPinjam.length - 1;
                    boolean ketemu = false;
                    
                    while (awal <= akhir) {
                        int tengah = (awal + akhir) / 2;
                        if (daftarPinjam[tengah].mhs.nim.equals(cariNim)) {
                            daftarPinjam[tengah].tampilPeminjaman();
                            ketemu = true;
                            // Melanjutkan pengecekan jika ada NIM yang sama di sekitar indeks tengah
                            int k = tengah - 1;
                            while(k >= 0 && daftarPinjam[k].mhs.nim.equals(cariNim)) {
                                daftarPinjam[k--].tampilPeminjaman();
                            }
                            k = tengah + 1;
                            while(k < daftarPinjam.length && daftarPinjam[k].mhs.nim.equals(cariNim)) {
                                daftarPinjam[k++].tampilPeminjaman();
                            }
                            break;
                        } else if (daftarPinjam[tengah].mhs.nim.compareTo(cariNim) < 0) {
                            awal = tengah + 1;
                        } else {
                            akhir = tengah - 1;
                        }
                    }
                    if (!ketemu) System.out.println("Data dengan NIM " + cariNim + " tidak ditemukan.");
                    break;
            }
        } while (pilih != 0);
        sc.close();
    }
}