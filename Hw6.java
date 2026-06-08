package test;
import java.util.Scanner;
public class Hw6 {
	public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();

	        int rotated = 0;

	        while (num > 0) {
	            int digit = num % 10;
	            rotated = rotated * 10 + digit;
	            num = num / 10;
	        }

	        System.out.println("Rotated Number: " + rotated);

	        sc.close();
	    
	}
}

