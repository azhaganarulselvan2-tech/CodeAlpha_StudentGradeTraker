package internship;

import java.util.*;

public class CodeAlpha_StudentGradeTraker {
    public static void main(String[] args) {
        int[] data = new int[1];
        String[] name = new String[1];
        Scanner sc = new Scanner(System.in);
        System.out.println("Give me the Number Of Student");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter the Name of the " + (i + 1) + "th Student: ");
            name = (String[]) arrayExtender(name).clone();
            name[i] = sc.next();
            System.out.print("Enter the mark of the " + (i + 1) + "th Student: ");
            data = (int[]) arrayExtender(data).clone();
            data[i] = sc.nextInt();
            System.out.println();
        }
        int greater = 0, lesser = 0,sum =0;
        for (int i = 0; i < data.length - 1; i++) {
            if (data[i] > data[greater]) {
                greater = i;
            }
            if (data[i] < data[lesser]) {
                lesser = i;
            }
            sum += data[i];     
        }
        System.out.println("Report\nfirst mark: " + name[greater] + "-" + data[greater] + "\nlast: " + name[lesser] + "-" + data[lesser] + "\nAverage Mark: " + (n > 0 ? (double) sum / n : 0));
        System.out.println("\nAll Students report\n");
        for (int i = 0 ; i< data.length-1; i++){
            System.out.println("Name: "+ name[i] +"\nMark "+data[i]);
            System.out.println();     
        }
    }

    public static int[] arrayExtender(int[] a) {
        int[] b = new int[a.length + 1];
        System.arraycopy(a, 0, b, 0, a.length); 
        return b;
    }

    public static String[] arrayExtender(String[] a) {
        String[] b = new String[a.length + 1];
        System.arraycopy(a, 0, b, 0, a.length); 
        return b;
    }
}
