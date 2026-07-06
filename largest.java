import java.util.Scanner;
class largest{
    public static void main(String[] args){
         Scanner largest=new Scanner(System.in);
         int a = largest.nextInt();
         int b = largest.nextInt();
         if(a>b){
            System.out.print(a+"is largest");
         }
         else{
            System.out.print(b+"is largest");

         }

    }
}
