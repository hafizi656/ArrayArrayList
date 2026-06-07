package tugas;

// Nama : Hafizi
// NPM  : 2410010138

public class MainTugas {

    public static void main(String[] args) {

        String[] mataKuliah = {
            "Pemrograman Java",
            "Basis Data",
            "Struktur Data"
        };

        System.out.println("=== DAFTAR MATA KULIAH ===");
        for (String mk : mataKuliah) {
            System.out.println("- " + mk);
        }

        System.out.println();

        KelasKuliah kelas = new KelasKuliah();

        kelas.tambahMahasiswa(
                new Mahasiswa("Andi", "2410010100", 85));

        kelas.tambahMahasiswa(
                new Mahasiswa("Budi", "2410010101", 70));

        kelas.tambahMahasiswa(
                new Mahasiswa("Citra", "2410010102", 55));

        kelas.tambahMahasiswa(
                new Mahasiswa("Doni", "2410010104", 90));

        kelas.tambahMahasiswa(
                new Mahasiswa("Eka", "2410010105", 50));

        kelas.tampilkanSemua();

        System.out.println();
        System.out.println("Rata-rata Nilai : "
                + kelas.hitungRataRata());

        System.out.println("Jumlah Lulus : "
                + kelas.jumlahLulus());

        System.out.println("Jumlah Mahasiswa : "
                + kelas.jumlahMahasiswa());

        System.out.println();
        System.out.println("=== Menambah Mahasiswa Baru ===");

        kelas.tambahMahasiswa(
                new Mahasiswa("Fajar", "2410010106", 88));

        System.out.println();
        System.out.println("=== Data Mahasiswa Terbaru ===");
        kelas.tampilkanSemua();

        System.out.println();
        System.out.println("Rata-rata Nilai : "
                + kelas.hitungRataRata());

        System.out.println("Jumlah Lulus : "
                + kelas.jumlahLulus());

        System.out.println("Jumlah Mahasiswa Terbaru : "
                + kelas.jumlahMahasiswa());
        System.out.println("Jumlah Mahasiswa Terbaru : "
                + kelas.jumlahMahasiswa());
    }
}