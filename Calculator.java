public class Calculator{
	private int no1;
	private int no2;

	public Calculator(){
		no1 = no2 = 1;
	}
	public Calculator(int n1, int n2){
		no1 = n1;	
		no2 = n2;
	}
	
	public void display(){
		System.out.println("Number 1 :: "+no1+" Number 2 :: "+no2);
	}

	public void addition(){
		System.out.println("Addition :: "+ (no1+no2));
	}
	public void subtraction(){
		System.out.println("Subtraction :: "+ (no1-no2));
	}
	public void multiplication(){
		System.out.println("Multiplication :: "+ (no1*no2));
	}
	public void division(){
		if(no2!=0)
			System.out.println("Division :: "+ (no1/no2));
		else
			System.out.println("Division :: "+ (no1));

	}

}