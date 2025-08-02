package ControlStatements;
import java.util.*;
public class AcceptNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
	        int num;
	        do {
	            num = sc.nextInt();
	            System.out.println("Entered: " + num);
	        } while (num != 0);
	}

}
