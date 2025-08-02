package operators;
import java.util.*;
public class LeftShiftAndRightShift {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner sc = new Scanner(System.in);
	        int num = sc.nextInt();
	        int shiftBy = sc.nextInt();
	        int leftShift = num << shiftBy;
	        int rightShift = num >> shiftBy;
	        System.out.println("Original number: " + num);
	        System.out.println("Left Shift (" + num + " << " + shiftBy + ") = " + leftShift);
	        System.out.println("Right Shift (" + num + " >> " + shiftBy + ") = " + rightShift);
	}

}
