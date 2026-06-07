package tugas;

import java.util.ArrayList;

public class KelasKuliah {

    private ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();

    public void tambahMahasiswa(Mahasiswa mhs) {
        daftarMahasiswa.add(mhs);
    }

    public void tampilkanSemua() {
        System.out.println("=== DAFTAR MAHASISWA ===");

        for (Mahasiswa m : daftarMahasiswa) {
            System.out.println(
                    "Nama  : " + m.getNama()
                    + ", NPM : " + m.getNpm()
                    + ", Nilai : " + m.getNilai()
                    + ", Status : "
                    + (m.lulus() ? "Lulus" : "Tidak Lulus"));
        }
    }

    public double hitungRataRata() {
        double total = 0;

        for (Mahasiswa m : daftarMahasiswa) {
            total += m.getNilai();
        }

        return total / daftarMahasiswa.size();
    }

    public int jumlahLulus() {
        int jumlah = 0;

        for (Mahasiswa m : daftarMahasiswa) {
            if (m.lulus()) {
                jumlah++;
            }
        }

        return jumlah;
    }

    public int jumlahMahasiswa() {
        return daftarMahasiswa.size();
    }
}