import java.util.Scanner;

public class Day88 {

    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        System.out.print("masukkan angka: ");
        int m = n.nextInt();
        
        int[] angka = new int[m];
        for (int i = 0; i < angka.length; i++) {
            System.out.print("Masukkan angka ke-" + (i + 1) + " : ");
            angka[i] = n.nextInt();
        } 
        for(int nilai : angka){
            System.out.println("nilainya = " + nilai);
        }
    }
    
}
