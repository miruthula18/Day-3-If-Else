import java.util.Scanner;
class vowel{
    public static void main(String[] args)
    {
        Scanner character=new Scanner(System.in);
        char ch=character.next().charAt(0) ;
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
            System.out.print("vowel");
        }
        else{
            System.out.print(" consonant");
        }


    }

}
