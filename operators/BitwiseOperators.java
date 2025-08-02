package operators; 

public class BitwiseOperators {
	public static void main(String[] args) {
    int a = 5;   
    int b = 7;   

    int andResult = a & b;  
 
    int orResult = a | b;   
    int xorResult = a ^ b; 
    
   

    System.out.println("a = " + a);
    System.out.println("b = " + b);
    System.out.println("a & b = " + andResult);
    System.out.println("a | b = " + orResult);
    System.out.println("a ^ b = " + xorResult);
	
}
}