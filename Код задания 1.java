import java.io.PrintStream;
import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static Scanner in = new Scanner(System.in);
    public static PrintStream out = System.out;

    static void generate(int index, int n, int[] current, boolean[] was){
        if(index== n){
            out.println((Arrays.toString(current)));
            return;
        }

        for (int i = 1; i<= n; i++){
            if( !was[i]){
                current[index]= i;
                was[i] = true;

                generate(index+1,n , current, was);
                was[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        int n = 4;
        int[] current = new int[n];
        boolean[] was= new boolean[n+1];

        generate(0,n, current, was);

    }
}
