import java.util.Scanner;
class positive{
    public static void main(String[] args)
    {
        Scanner scan=new Scanner(System.in);
        int number=scan.nextInt();
        if(number%5==0){
            System.out.print(number+"divisible by 5");
        }
        else{
            System.out.print(number+" not divisible by 5");
        }


    }

}

