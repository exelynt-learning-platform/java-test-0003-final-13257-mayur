package best;

public class Test3 {

	public static void main(String[] args) {
		 for (int i = 1; i <= 6; i++) {
	            int number = (i % 2 == 1) ? 1 : 0;

	            for (int j = 1; j <= i; j++) {
	                System.out.print(number + " ");
	                number = (number == 1) ? 0 : 1;
	            }

	            System.out.println();
	        }
	    }
	}


