import java.util.Scanner;
class positive{
    public static void main(String[] args)
    {
        Scanner voting=new Scanner(System.in);
        int age=voting.nextInt();
        if(age>=18){
            System.out.print("eligible for voting");
        }
        else{
            System.out.print(" not eligible for voting");
        }


    }

}