import java.util.Scanner;

public class SistemPeminjaman {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Data Mahasiswa
        Mahasiswa[] mhs = {
            new Mahasiswa("22001", "Andi", "Teknik Informatika"),
            new Mahasiswa("22002", "Budi", "Teknik Informatika"),
            new Mahasiswa("22003", "Citra", "Sistem Informasi Bisnis")
        };

        // Data Buku
        Buku[] buku = {
            new Buku("B001", "Algoritma", 2020),
            new Buku("B002", "Basis Data", 2019),
            new Buku("B003", "Pemrograman", 2021),
            new Buku("B004", "Fisika", 2024)
        };

        // Data Peminjaman
        Peminjaman[] pinjam = {
            new Peminjaman("22001", "Andi", "Algoritma", 7),
            new Peminjaman("22002", "Budi", "Basis Data", 3),
            new Peminjaman("22003", "Citra", "Pemrograman", 10),
            new Peminjaman("22003", "Citra", "Fisika", 6),
            new Peminjaman("22001", "Andi", "Basis Data", 4)
        };

        int pilih;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Tampilkan Data Mahasiswa & Buku");
            System.out.println("2. Tampilkan Data Peminjaman");
            System.out.println("3. Tampilkan Denda");
            System.out.println("4. Sorting Denda Terbesar");
            System.out.println("5. Cari Peminjaman (NIM)");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();

            switch (pilih) {
                case 1:
                    System.out.println("\n=== DATA MAHASISWA ===");
                    for (Mahasiswa m : mhs) m.tampil();

                    System.out.println("\n=== DATA BUKU ===");
                    for (Buku b : buku) b.tampil();
                    break;

                case 2:
                    System.out.println("\n=== DATA PEMINJAMAN ===");
                    for (Peminjaman p : pinjam) {
                        System.out.printf("%-6s | %-5s | %-12s | %2d hari\n",
                                p.nim, p.nama, p.judul, p.lamaPinjam);
                    }
                    break;

                case 3:
                    System.out.println("\n=== DATA DENDA ===");
                    for (Peminjaman p : pinjam) p.tampil();
                    break;

                case 4:
                    // Insertion Sort (descending denda)
                    for (int i = 1; i < pinjam.length; i++) {
                        Peminjaman temp = pinjam[i];
                        int j = i - 1;

                        while (j >= 0 && pinjam[j].denda < temp.denda) {
                            pinjam[j + 1] = pinjam[j];
                            j--;
                        }
                        pinjam[j + 1] = temp;
                    }

                    System.out.println("\n=== SORTING DENDA TERBESAR ===");
                    for (Peminjaman p : pinjam) p.tampil();
                    break;

                case 5:
                    // Urutkan dulu berdasarkan NIM (Insertion Sort)
                    for (int i = 1; i < pinjam.length; i++) {
                        Peminjaman temp = pinjam[i];
                        int j = i - 1;

                        while (j >= 0 && pinjam[j].nim.compareTo(temp.nim) > 0) {
                            pinjam[j + 1] = pinjam[j];
                            j--;
                        }
                        pinjam[j + 1] = temp;
                    }

                    System.out.print("Masukkan NIM: ");
                    String cari = sc.next();

                    int left = 0, right = pinjam.length - 1;
                    boolean ketemu = false;

                    while (left <= right) {
                        int mid = (left + right) / 2;

                        if (pinjam[mid].nim.equals(cari)) {
                            ketemu = true;

                            System.out.println("\n=== HASIL PENCARIAN ===");

                            // cari ke kiri
                            int i = mid;
                            while (i >= 0 && pinjam[i].nim.equals(cari)) {
                                i--;
                            }
                            i++;

                            // tampilkan semua
                            while (i < pinjam.length && pinjam[i].nim.equals(cari)) {
                                pinjam[i].tampil();
                                i++;
                            }
                            break;

                        } else if (pinjam[mid].nim.compareTo(cari) < 0) {
                            left = mid + 1;
                        } else {
                            right = mid - 1;
                        }
                    }

                    if (!ketemu) {
                        System.out.println("Data tidak ditemukan!");
                    }
                    break;
            }

        } while (pilih != 0);
    }
}