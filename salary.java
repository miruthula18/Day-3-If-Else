import java.util.Scanner;
class largest{
    public static void main(String[] args){
         Scanner scan=new Scanner(System.in);
         int salary = scan.nextInt();
         
         if(salary>=50000){
            System.out.print("bonus eligible");
         }
         else{
            System.out.print("no bonus");

         }

    }
}
