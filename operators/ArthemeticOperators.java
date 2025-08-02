package operators;
import java.util.*;
public class ArthemeticOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the two numbers");
		Scanner sc = new Scanner(System.in);
	
		int a = sc.nextInt(); 
		int b = sc.nextInt();
		int c = a+b;
		int d = a-b;
		int e = a*b;
		int f = a/b;
		int g = a%b;
		System.out.println("The addition of two numbers is "+c);
		System.out.println("The subtraction of two numbers is "+d);
		System.out.println("The Multiplication of two numbers is "+e);
		System.out.println("The division of two numbers is "+f);
        System.out.println("The modulus of two numbers is "+g);
	}

}
