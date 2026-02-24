import java.util.Scanner;
public class ifelse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("entered the marks of an student:");
        int marks = sc.nextInt();

        if(marks >= 90){
            System.out.println("grade A");
        }
        else if(marks >= 70){
            System.out.println("grade B");
        }
        else if(marks >= 50){
            System.out.println("grade C");
        }
        else if(marks >= 35){
            System.out.println("grade D");
        }
        else{
            System.out.println("you are fail");
        }
        System.out.println("your marks is: " + marks);
    }
}
