import java.util.Scanner;

public class array {
    public static void main(String[] args) {

        // membuat array kosong dengan panjang 5
        String[] buah = new String[5];

        // membuat scanner untuk mendapatakn nilai array
        Scanner scan = new Scanner(System.in);

        // mengisi data ke array
        for( int i = 0; i < buah.length; i++ ){
            System.out.print("Buah ke-" + i + ": ");
            buah[i] = scan.nextLine();
        }

        System.out.println("---------------------------");

        // menampilkan semua isi array
        for( String b : buah ){
            System.out.println(b);
        }

    }
}
