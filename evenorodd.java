import java.util.Scanner;
class evenorodd{
    public static void main(String[] args)
    {
        Scanner scan= new Scanner(System.in);
        int a=scan.nextInt();
        if(a%2==0)
        {
            System.out.print("even");
        }
        else{
            System.out.print("odd");

        }

        
    }
}