import java.util.Scanner;
public class calculator{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your name");
		String name=sc.nextLine();
		System.out.println("enter your science mark");
		int science=sc.nextInt();
		System.out.println("enter your math mark");
		int math=sc.nextInt();
		int totalmark=science+math;
		if (totalmark>=70) {
		    System.out.println(name+",you are pass! your total mark: "+totalmark);
		}
		else if (totalmark >=50) {
		   System.out.println(name+",you are second! your total mark: "+totalmark);
		}
		else {
		  	System.out.println(name+",you are fail!you total mark: "+totalmark);
		}
		double percentage=(totalmark/200.0)*100;     System.out.println("percentage: "+percentage);
		
	}
}
