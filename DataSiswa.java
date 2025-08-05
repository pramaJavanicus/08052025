import java.util.Scanner;

public class DataSiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        //gataw Noach gay for real
        System.out.println("=== Pilih Data Siswa ===");
        System.out.println("1. Noach Zefanya Putri");
        System.out.println("2. Muhammad Amzar Amizan");
        System.out.println("3. Farell Dorea Alpha Felix");
        System.out.println("4. Rakhean Jaya Garibaldi");
        System.out.println("5. Sinatrya Adjie Ramadhan");
        System.out.print("Masukkan pilihan (1-5): ");
        pilihan = input.nextInt();

        System.out.println("\n=== Data Siswa ===");
        switch (pilihan) {
            case 1:
                System.out.println("Nama: Noach Zefanya Putri");
                System.out.println("Asal Sekolah: SMPK Imanuel");
                System.out.println("Umur: 15");
                System.out.println("Kelamin: Pansexual");
                break;
            case 2:
                System.out.println("Nama: Muhammad Amzar Amizan");
                System.out.println("Asal Sekolah: Pondok");
                System.out.println("Umur: 15");
                System.out.println("Kelamin: Laki-laki");
                break;
            case 3:
                System.out.println("Nama: Farell Dorea Alpha Felix");
                System.out.println("Asal Sekolah: SMPK YBPK TEMPURSARI");
                System.out.println("Umur: 15");
                System.out.println("Kelamin: Laki-laki");
                break;
            case 4:
                System.out.println("Nama: Rakhean Jaya Garibaldi");
                System.out.println("Asal Sekolah: SMPN 2 MANTUB");
                System.out.println("Umur: 15");
                System.out.println("Kelamin: Laki-laki");
                break;
            case 5:
                System.out.println("Nama: Sinatrya Adjie Ramadhan");
                System.out.println("Asal Sekolah: SMP Ar-rohmah");
                System.out.println("Umur: 14");
                System.out.println("Kelamin: Laki-laki");
                break;
            default:
                System.out.println("Pilihan tidak valid!");
        }

        input.close();
    }
}