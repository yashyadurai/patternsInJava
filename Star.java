import java.util.Scanner;
class Star{
	public static void main(String[] args){
		Scanner inp = new Scanner(System.in);
		int row = inp.nextInt();
		for(int i = 0; i < row; i++){
			for(int j = 0; j < i; j++){
				System.out.print("*");
			}
			System.out.println("");
		}
	}
}
