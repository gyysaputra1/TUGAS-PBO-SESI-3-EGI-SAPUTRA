import java.util.ArrayList;
import java.util.Scanner;

// Class Objek Mahasiswa untuk menyimpan data per individu
class Mahasiswa {
    private String nim;
    private String nama;
    private int nilai;
    private char grade;
    private String status;

    public Mahasiswa(String nim, String nama, int nilai) {
        this.nim = nim;
        this.nama = nama;
        this.nilai = nilai;
        hitungGradeDanStatus();
    }

    private void hitungGradeDanStatus() {
        if (nilai >= 80 && nilai <= 100) {
            this.grade = 'A';
            this.status = "lulus";
        } else if (nilai >= 70 && nilai <= 79) {
            this.grade = 'B';
            this.status = "lulus";
        } else if (nilai >= 60 && nilai <= 69) {
            this.grade = 'C';
            this.status = "lulus";
        } else if (nilai >= 50 && nilai <= 59) {
            this.grade = 'D';
            this.status = "tidak lulus";
        } else {
            this.grade = 'E';
            this.status = "tidak lulus";
        }
    }

    public String getNim() { return nim; }
    public String getNama() { return nama; }
    public int getNilai() { return nilai; }
    public char getGrade() { return grade; }
    public String getStatus() { return status; }

    public void tampilkanData() {
        System.out.println("NIM   : " + nim);
        System.out.println("Nama  : " + nama);
        System.out.println("Nilai : " + nilai);
        System.out.println("Grade : " + grade);
        System.out.println("=========================================");
    }
}

// Class Utama (Main Class)
public class Main {
    public static void main(String[] args) {
        // PERBAIKAN 1: Mengubah System.util.System.in menjadi System.in
        Scanner scanner = new Scanner(System.in);
        ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();
        
        System.out.println("--- Input Data Mahasiswa ---");
        System.out.print("Masukkan jumlah mahasiswa yang ingin diontri: ");
        int jumlahData = scanner.nextInt();
        scanner.nextLine(); // Membersihkan buffer

        for (int i = 0; i < jumlahData; i++) {
            System.out.println("\nData ke-" + (i + 1));
            System.out.print("Masukkan NIM   : ");
            String nim = scanner.nextLine();
            System.out.print("Masukkan Nama  : ");
            String nama = scanner.nextLine();
            
            int nilai;
            while (true) {
                System.out.print("Masukkan Nilai : ");
                nilai = scanner.nextInt();
                scanner.nextLine(); // Membersihkan buffer
                
                // Validasi range nilai 0 - 100
                if (nilai >= 0 && nilai <= 100) {
                    break;
                } else {
                    System.out.println("Input nilai anda salah. Silakan masukkan ulang (0-100).");
                }
            }

            // Membuat objek baru dan memasukkannya ke dalam list
            daftarMahasiswa.add(new Mahasiswa(nim, nama, nilai));
        }

        // ====== OUTPUT SESUAI LAYOUT GAMBAR ======
        System.out.println("\n\n====== HASIL OUTPUT ======");
        
        int totalNilai = 0;
        
        // PERBAIKAN 2: Menambahkan inisialisasi StringBuilder rumusRataRata yang sebelumnya hilang
        StringBuilder rumusRataRata = new StringBuilder();

        ArrayList<String> lulusNama = new ArrayList<>();
        ArrayList<String> tidakLulusNama = new ArrayList<>();
        ArrayList<String> gradeANama = new ArrayList<>();
        ArrayList<String> gradeBNama = new ArrayList<>();
        ArrayList<String> gradeCNama = new ArrayList<>();
        ArrayList<String> gradeDNama = new ArrayList<>();
        ArrayList<String> gradeENama = new ArrayList<>();

        // Proses cetak data per mahasiswa sekaligus klasifikasi statistik
        for (int i = 0; i < daftarMahasiswa.size(); i++) {
            Mahasiswa mhs = daftarMahasiswa.get(i);
            mhs.tampilkanData();

            totalNilai += mhs.getNilai();
            rumusRataRata.append(mhs.getNilai());
            if (i < daftarMahasiswa.size() - 1) {
                rumusRataRata.append("+");
            }

            // PERBAIKAN 3: Menyesuaikan nama variabel list dengan akhiran "Nama"
            if (mhs.getStatus().equals("lulus")) {
                lulusNama.add(mhs.getNama());
            } else {
                tidakLulusNama.add(mhs.getNama());
            }

            // Pengelompokan Grade
            switch (mhs.getGrade()) {
                case 'A' -> gradeANama.add(mhs.getNama());
                case 'B' -> gradeBNama.add(mhs.getNama());
                case 'C' -> gradeCNama.add(mhs.getNama());
                case 'D' -> gradeDNama.add(mhs.getNama());
                case 'E' -> gradeENama.add(mhs.getNama());
            }
        }

        // Penghitungan Rata-rata
        double rataRata = (double) totalNilai / daftarMahasiswa.size();

        // Menampilkan Statistik Ringkasan
        System.out.println("Jumlah Mahasiswa : " + daftarMahasiswa.size());
        System.out.println("Jumlah Mahasiswa yg Lulus : " + lulusNama.size() + " yaitu " + String.join(", ", lulusNama));
        System.out.println("Jumlah Mahasiswa yg Tidak Lulus : " + tidakLulusNama.size() + " yaitu " + String.join(", ", tidakLulusNama));
        
        if (!gradeANama.isEmpty()) System.out.println("Jumlah Mahasiswa dengan Nilai A = " + gradeANama.size() + " yaitu " + String.join(", ", gradeANama));
        if (!gradeBNama.isEmpty()) System.out.println("Jumlah Mahasiswa dengan Nilai B = " + gradeBNama.size() + " yaitu " + String.join(", ", gradeBNama));
        if (!gradeCNama.isEmpty()) System.out.println("Jumlah Mahasiswa dengan Nilai C = " + gradeCNama.size() + " yaitu " + String.join(", ", gradeCNama));
        if (!gradeDNama.isEmpty()) System.out.println("Jumlah Mahasiswa dengan Nilai D = " + gradeDNama.size() + " yaitu " + String.join(", ", gradeDNama));
        if (!gradeENama.isEmpty()) System.out.println("Jumlah Mahasiswa dengan Nilai E = " + gradeENama.size() + " yaitu " + String.join(", ", gradeENama));
        
        System.out.println("Rata-rata nilai mahasiswa adalah : " + rumusRataRata + " / " + daftarMahasiswa.size() + " = " + rataRata);
        
        scanner.close();
    }
}