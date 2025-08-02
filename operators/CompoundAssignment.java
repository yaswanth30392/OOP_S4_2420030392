package operators;

public class CompoundAssignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		  int a = 10;

	        System.out.println("a="+ a);

	        a += 5; 
	        System.out.println("a += 5: "+ a);

	        a -= 3; 
	        System.out.println("a -= 3: "+ a);

	        a *= 2;  
	        System.out.println("a *= 2: "+ a);

	        a /= 4;  
	        System.out.println("a /= 4: "+ a);

	        a %= 3;
	        System.out.println("a %= 3: "+ a);

	        a |= 2;  
	        System.out.println("a |= 2: "+ a);

	        a &= 1; 
	        System.out.println("After a &= 1: " + a);

	        a ^= 4;  
	        System.out.println("After a ^= 4: " + a);
	    }
	}