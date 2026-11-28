import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Mahasiswa[] daftar = {
            new Mahasiswa("Andi Pratama", "2440001", "Teknik Informatika", 3.75),
            new Mahasiswa("Budi Santoso", "2440002", "Sistem Informasi", 3.40),
            new Mahasiswa("Citra Lestari", "2440003", "Teknik Informatika", 3.90),
            new Mahasiswa("Joni Suhartono", "2440004", "Teknik Industri", 3.00),
            new Mahasiswa("Bulan Suci", "2440005", "Akuntansi", 3.20)
        };

        // Tampilkan seluruh objek yang tersimpan di dalam array.
        System.out.println("=== Data Mahasiswa ===");
        for (Mahasiswa mahasiswa : daftar) {
            mahasiswa.tampilkanInfo();
            System.out.println();
        }

        // Baca NIM, cari objek yang sesuai, lalu perbarui IPK-nya.
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
            if (!scanner.hasNextLine()) {
                return;
            }

            String nim = scanner.nextLine().trim();
            Mahasiswa mahasiswa = cariMahasiswa(daftar, nim);
            if (mahasiswa == null) {
                System.out.println("NIM tidak ditemukan.");
                return;
            }

            System.out.print("Masukkan IPK baru: ");
            if (!scanner.hasNextLine()) {
                return;
            }

            try {
                String inputIpk = scanner.nextLine().trim().replace(',', '.');
                mahasiswa.updateIpk(Double.parseDouble(inputIpk));
            } catch (IllegalArgumentException e) {
                System.out.println("Masukkan IPK yang valid antara 0.00 dan 4.00.");
                return;
            }

            System.out.println("Data berhasil diperbarui!");
            System.out.println("\n=== Data Mahasiswa Setelah Pembaruan ===");
            mahasiswa.tampilkanInfo();
        }
    }

    // Cari NIM secara linear dan hentikan pencarian begitu ditemukan.
    public static Mahasiswa cariMahasiswa(Mahasiswa[] daftar, String nim) {
        for (Mahasiswa mahasiswa : daftar) {
            if (mahasiswa.getNim().equals(nim)) {
                return mahasiswa;
            }
        }
        return null;
    }
}
