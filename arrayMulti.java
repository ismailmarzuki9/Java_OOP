import java.util.Scanner;

public class arrayMulti{
    public static void main(String[] args){

        String[][] arrayMulti = {{"A","1","3D"},{"B","1","null"}, {"C","1", " "}};
        //Error karena '' String[][] arrayMulti = {{'A','1'}};

        for (int x=0; x < arrayMulti.length ; x++){
            System.out.println("kolom ke " + x + "_" + arrayMulti[x][0]);
            System.out.println("Baris ke " + x + "_" + arrayMulti[x][1]);
            System.out.println("Baris ke " + x + "_" + arrayMulti[x][2]);
            System.out.println("++++++++++++++++++++++++++++++");
        }
    }
}