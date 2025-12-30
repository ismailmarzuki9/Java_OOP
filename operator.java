import java.util.Scanner;

public class operator {
    public static void main (String[] args){

        //deklarasi
        String nama,alamat;
        int umur, gaji, lamaBekerja, angka;
        float nilaiA, nilaiB;
        String kesimpulan="";

         

        Scanner keyboardScan = new Scanner(System.in);

        System.out.println("############################");
        System.out.println("#       SEPIRING B MAIL ---__ #");
        System.out.println("############################");

        System.out.print(" Nama : ");
        nama = keyboardScan.nextLine();

        System.out.print(" Alamat : ");
        alamat = keyboardScan.nextLine();

        System.out.print(" Usia : ");
        umur = keyboardScan.nextInt();

        System.out.print(" Gaji : ");
        gaji = keyboardScan.nextInt();

        System.out.print(" Pilih angka 1 - 9 : ");
        angka = keyboardScan.nextInt();

        System.out.print(" lama Bekerja : ");
        lamaBekerja = keyboardScan.nextInt();

        System.out.print(" Nilai A  : "  );
        nilaiA = keyboardScan.nextInt();

        System.out.print(" Nilai B : " );
        nilaiB = keyboardScan.nextInt();

        if (angka > 10){
            System.out.print(" angka lebih dari 10");
        }else{

            int t_otG = gaji * 12;
            int t_lamaBekerja = (lamaBekerja * gaji)/2;

            for (int h= 0; h < angka; h++){
                nilaiA += nilaiB;

                if(t_otG > 60 && t_lamaBekerja >= 50 || nilaiA >= 5){
                    kesimpulan = "Sudah Boleh";
                }else {
                    kesimpulan = "Belum Boleh";
                }
            }
                // menampilkan hasil
                System.out.println("|____________________________|");
                System.out.println("|_______*__________*_________|");
                System.out.println("|____________________________|");
                System.out.println("Nama                : " + nama);
                System.out.println("Gaji satu tahun     : " + t_otG);
                System.out.println(" perkiraan tabungan : " + t_lamaBekerja);
                System.out.println("Nilai A : " + nilaiA);
                System.out.println("Kesimpulan : " + kesimpulan);
        }

    }
}