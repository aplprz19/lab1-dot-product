import java.util.Arrays;
import java.util.Random;

public class DotProduct {
    public static void main(String[]args){
       int n = 5;
       int[] arrayA = new int[n];
       int[] arrayB = new int[n];
       int[] arrayC = new int[n];

       Random rand = new Random();

       for (int i = 0; i < n; i++) {
           arrayA[i] = rand.nextInt(11);
           arrayB[i] = rand.nextInt(11);
       }

       for (int i = 0; i <n; i++) {
           arrayC[i] = arrayA[i] * arrayB[i];
       }

           System.out.println("Array A: " + Arrays.toString(arrayA));
           System.out.println("Array B: " + Arrays.toString(arrayB));
           System.out.println("Array C: " + Arrays.toString(arrayC));
    }

}
