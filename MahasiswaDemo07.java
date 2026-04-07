import java.util.Scanner;
public class MahasiswaDemo07 {
    public static void main(String[] args) {
        System.out.println("===============================================");
        System.out.println("Program Demo Mahasiswa dengan Sequential Search");
        System.out.println("===============================================\n");
        
        Scanner sc = new Scanner(System.in);

        // input jumlah mahasiswa dari user
        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlahMahasiswa = sc.nextInt();
        sc.nextLine();

        MahasiswaBerprestasi07 list = new MahasiswaBerprestasi07();

        System.out.println("\n--- Input Data Mahasiswa ---");
        for (int i = 0; i < jumlahMahasiswa; i++) {
            System.out.println("Mahasiswa ke-" + (i + 1));
            System.out.print("NIM    : ");
            String nim = sc.nextLine();
            System.out.print("Nama   : ");
            String nama = sc.nextLine();
            System.out.print("Kelas  : ");
            String kelas = sc.nextLine();
            System.out.print("IPK    : ");
            double ipkValue = sc.nextDouble();
            sc.nextLine(); // buang enter lagi

            list.tambah(new Mahasiswa07(nim, nama, kelas, ipkValue));
            System.out.println();
        }
        
        list.tampil();
        
        // binary search
        System.out.println("\n--- Pencarian Binary Search ---");
        System.out.print("Masukkan nilai IPK yang ingin dicari: ");
        double nilaiCariBinary = sc.nextDouble();
        System.out.println("Mencari mahasiswa dengan IPK: " + nilaiCariBinary);

        System.out.println("\n--- Hasil Pencarian menggunakan binary searching ---");
        int posisiBinary = list.findBinarySearch(nilaiCariBinary, 0, jumlahMahasiswa - 1);
        list.tampilPoisisi(nilaiCariBinary, posisiBinary);
        list.tampilDataSearch(nilaiCariBinary, posisiBinary);
    }
}