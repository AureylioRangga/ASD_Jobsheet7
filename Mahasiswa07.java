public class Mahasiswa07 {
    public String nama;
    public String nim;
    public double nilaiIpk;
    public String kelas;
    
    public Mahasiswa07() {
    }
    
    public Mahasiswa07(String nm, String name, String kls, double ip) {
        this.nim = nm;
        this.nama = name;
        this.kelas = kls;
        this.nilaiIpk = ip;
    }

    public void tampilkanInfo() {
        System.out.println("=== Informasi Mahasiswa ===");
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Nilai IPK: " + nilaiIpk);
        System.out.println("Kelas: " + kelas);
    }
}