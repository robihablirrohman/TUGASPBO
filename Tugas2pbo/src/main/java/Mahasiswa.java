public class Mahasiswa {
   
    // Atribut
    String nama;
    double ipk;

    // 1. Constructor Pertama (Tanpa Parameter)
    public Mahasiswa() {
        this.nama = "Belum Ada Nama";
        this.ipk = 0.0;
    }

    // 2. Constructor Kedua (Dengan Parameter)
    public Mahasiswa(String nama, double ipk) {
        this.nama = nama;
        this.ipk = ipk;
    }

    // Method Tanpa Nilai Balik (void)
    public void tampilkanProfil() {
        System.out.println("Nama Mahasiswa: " + nama);
        System.out.println("IPK: " + ipk);
    }

    // Method Dengan Nilai Balik (return value)
    public String cekKelulusan() {
        if (ipk >= 3.0) {
            return "Lulus dengan Baik";
        } else {
            return "Perlu Bimbingan";
        }
    }
}

