import java.util.ArrayList;

public class arrayList {
    public static void main(String[] args){

        ArrayList namaArray = new ArrayList();

        namaArray.add("Data String");
        namaArray.add("Data dua");
        namaArray.add(10.00001);
        namaArray.add(3,14);
        namaArray.add(true);

        namaArray.remove("Data dua"); 
        // harus sama persis dengan isi arry huruf kecil besar di perhatikan

        // Fungsi size() untuk mengambil ukuran Array List;
        namaArray.size();

        // Fungsi get(id) untuk mengambil item dalam Array List berdasarkan id atau indeks tertentu.
        System.out.println(namaArray);
        System.out.println("isi array adalah " + namaArray.size() + " item");
        System.out.println("isi array ke " + namaArray.get(2) + "item");

    }
}