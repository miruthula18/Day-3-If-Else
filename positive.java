
import java.util.Scanner;
class positive{
    public static void main(String[] args)
    {
        Scanner number=new Scanner(System.in);
        int a=number.nextInt();
        if(a>0){
            System.out.print("positive number");
        }
        else if(a<0){
            System.out.print("negative number");

        }
        else{
            System.out.print("zero");
        }
    }
}