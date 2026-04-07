import java.util.Scanner;
public class MahasiswaDemo07 {
    public static void main(String[] args) {
        MahasiswaBerprestasi07 list = new MahasiswaBerprestasi07(5);
        Scanner sc = new Scanner(System.in);
        int jumMhs=5;

        for(int i=0; i<jumMhs; i++){
            System.out.println("Masukkan Data Mahasiswa ke-" + (i + 1));
            System.out.print("NIM   : ");
            String nim = sc.nextLine();
            System.out.print("Nama  : ");
            String nama = sc.nextLine();
            System.out.print("Kelas : ");
            String kelas = sc.nextLine();
            System.out.print("IPK   : ");
            double ipk = sc.nextDouble();
            sc.nextLine(); // membersihkan buffer
            System.out.println("--------------------------");
            list.tambah (new Mahasiswa07(nim, nama, kelas, ipk));
        }

        list.tampil();
        //melakukan pencarian data sequential
        System.out.println("--------------------------");
        System.out.println("Pencarian Data");
        System.out.println("--------------------------");
        System.out.println("IPK: ");
        double cari = sc.nextDouble();

        //melakukan pencarian data Binary
        System.out.println("-----------------------------");
        System.out.println("Pencarian data");
        System.out.println("-----------------------------");
        System.out.println("masukkan ipk mahasiswa yang dicari: ");
        System.out.println("IPK: ");
        cari = sc.nextDouble();
        System.out.println("-----------------------------");
        System.out.println("menggunakan binary search");
        System.out.println("-----------------------------");
        double posisi2 = list.findBinarySearch(cari, 0, jumMhs-1);
        int pss2 = (int) posisi2;
        list.tampilPosisi(cari, pss2);
        list.tampilDataSearch(cari, pss2);

        System.out.println("Menggunakan Sequential Search");
        int posisi = list.sequentialSearching(cari);
        list.tampilPosisi(cari, posisi);
        list.tampilDataSearch(cari, posisi);
    }
}