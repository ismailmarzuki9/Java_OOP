import java.util.Scanner;

public class inputan {

    public static void main (String[] args) {

        //deklarasi variabel
        String nama,alamat;
        int umur, gaji;

        // membuat scannner baru
        Scanner keyboard = new Scanner(System.in);

        //Tampilkan output ke user
        System.out.println("############################");
        System.out.println("#       Program pertama Ku #");
        System.out.println("############################");

        System.out.print(" Nama Karyawan : ");
        nama = keyboard.nextLine();

        System.out.print(" Alamat : ");
        alamat = keyboard.nextLine();

        System.out.print(" Usia : ");
        umur = keyboard.nextInt();

        System.out.print(" Gaji : ");
        gaji = keyboard.nextInt();

        // Menampilkan apa yang sudah di di simpan di variabael
        System.out.println("---------------------------------");
        System.out.println("Nama Karyawan : " + nama);
        System.out.println("Alamat        : " + alamat);
        System.out.println("Usia          : " + umur  + "Tahun");
        System.out.println("Gaji          : " + gaji);

    }
}