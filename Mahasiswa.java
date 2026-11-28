import java.util.Locale;

public class Mahasiswa {
    private final String nama;
    private final String nim;
    private final String jurusan;
    private double ipk;

    // Constructor mengisi identitas dan memvalidasi IPK awal.
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        setIpk(ipk);
    }

    public String getNim() {
        return nim;
    }

    public double getIpk() {
        return ipk;
    }

    // Tolak nilai di luar skala IPK sebelum mengubah atribut.
    public void setIpk(double ipk) {
        if (!Double.isFinite(ipk) || ipk < 0.0 || ipk > 4.0) {
            throw new IllegalArgumentException("IPK harus antara 0.00 dan 4.00.");
        }
        this.ipk = ipk;
    }

    public void updateIpk(double ipkBaru) {
        setIpk(ipkBaru);
    }

    public String cekKelulusan() {
        return ipk >= 3.00 ? "Lulus" : "Belum Lulus";
    }

    // Periksa batas dari tertinggi ke terendah.
    public String hitungPredikat() {
        if (ipk >= 3.75) {
            return "Dengan Pujian";
        }
        if (ipk >= 3.50) {
            return "Sangat Memuaskan";
        }
        if (ipk >= 3.00) {
            return "Memuaskan";
        }
        return "Perlu Perbaikan";
    }

    // Tampilkan identitas dan hasil penilaian akademik.
    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
        System.out.printf(Locale.US, "IPK: %.2f%n", getIpk());
        System.out.println("Status: " + cekKelulusan());
        System.out.println("Predikat: " + hitungPredikat());
    }
}
