import java.util.Scanner;

class Calculator {

	public void addition(double num1,double num2){

		System.out.println("Addition = "+(num1+num2));
	}

	public void subtraction(double num1,double num2){
		System.out.println("Subtraction = "+(num1-num2));

	}

	public void multiplication(double num1,double num2){

		 System.out.println("Multiplication = "+num1*num2);
	}

	public void division(double num1,double num2){
		
		if(num2!=0){
		System.out.println("Division = "+num1/num2);
		}
		else{
			System.out.println("Divide by zero is undefined");
		}
	}

	public static void main(String[] args){


			Scanner scan=new Scanner(System.in);
			Calculator calculate=new Calculator();
			boolean check=true;
			while(check){
				System.out.println("******** Calculator ********");
				System.out.println("Enter values");
				double num1=scan.nextDouble();
				double num2=scan.nextDouble();
				System.out.println();
				System.out.println(" 1 : Addition \n 2 : Subtraction \n 3 : Multiplication \n 4 : Divide \n 5 : Exit");
				System.out.println();
				System.out.println(" Enter your choice");
				int choice=scan.nextInt();
                                switch(choice){
				
				case 1:calculate.addition(num1,num2);
					break;
				case 2:calculate.subtraction(num1,num2);
					break;
				case 3:calculate.multiplication(num1,num2);
					break;
				case 4:calculate.division(num1,num2);
					break;
				case 5:check=false;
					break;
				default:System.out.println("invalid input");
				
				}
				                    
		}

	}

}