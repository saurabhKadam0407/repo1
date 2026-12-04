public class SumOfDigit
{
	public static void main(String[] args) {
		int num =21345, sum=0;
		int i = num;
		while(i !=0){
		    sum +=i%10;
		    i=i/10;
		}
        System.out.println(num +" = "+sum);
	}
}