public class Main {
    public static void main(String[] args) {
        // Objek 1: Menggunakan Constructor Pertama
        Mahasiswa mhs1 = new Mahasiswa();
        
        // Objek 2: Menggunakan Constructor Kedua
        Mahasiswa mhs2 = new Mahasiswa("Muhammad Robi Hablorrohman", 3.75);

        // Output Data Mahasiswa 1
        System.out.println("--- Data Mahasiswa 1 ---");
        mhs1.tampilkanProfil();
        System.out.println("Status: " + mhs1.cekKelulusan());

        System.out.println(); // Spasi

        // Output Data Mahasiswa 2
        System.out.println("--- Data Mahasiswa 2 ---");
        mhs2.tampilkanProfil();
        System.out.println("Status: " + mhs2.cekKelulusan());
    }
}

