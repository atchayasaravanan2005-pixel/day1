import java.util.Scanner;
class hellodemo{
    public static void main( String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();
        int f = a + b + c + d + e;
        int score;
        score = f / 5;
        System.out.println("score :" +score);
       
    if (score < 35){
        System.out.println("need special class");
    }
    else
    {
        System.out.println("You may go");
    }
    }
    }

