import java.util.Scanner;

public class charInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter character");

        String ch2 = sc.next();//print full string 
        System.out.println("characher is : "+ch2);

        System.out.println("Enter character");

        char ch = sc.next().charAt(0);//print single value 
        System.out.println("characher is : "+ch);
    }

    
}
