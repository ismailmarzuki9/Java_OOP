import java.util.HashMap;

class HashMap_tes {
    public static void main(String[] args){
        // object hashmap dengan key integer dan value string
        HashMap<Integer, String> days = new HashMap <Integer, String>();

        // Mengisi nilai ke Object
        days.put(1, "Senin");
        days.put(2, "Selasa");
        days.put(3, "Rabu");
        days.put(4, "Kamis");
        days.put(5, "Jumat");
        days.put(6, "Sabtu");
        days.put(7, "Minggu");
        
        System.out.println("Isi object Days : " + days);

        // get. 2 key yang value nya 2 ini bukan array
        System.out.println("Hari kedua: " + days.get(2));

        // 1. Remove
        days.remove(1);
        System.out.println("Isi object Days : " + days);

        // 2.clear
        // days.clear();
        // System.out.println("Isi object Days : " + days);

         // mengubah hari senin menjadi hari Sinayan
        days.put(8, "Sinayan");
        
        // mengubah hari rabu menjadi rabo
        days.replace(3, "Rabo");

        System.out.println("Isi object Days : " + days);
    }
}