import java.util.Scanner;
public class calculator {
public static void main(String [] args){
    Scanner sc = new Scanner (System.in);
    int a,b,sum,prod,sub,div,rem,choice;
    sum =0;
    prod=1;
    sub =0;
    rem =0;
    div=0;
    System.out.println("Enter the number 1st: ");
    a =sc.nextInt();
    System.out.println("Enter the number 2nd: ");
    b=sc.nextInt();
    do{
    System.out.println("1.sum");
    System.out.println("2.prod");
    System.out.println("3.sub");
    System.out.println("4.div");
    System.out.println("5.rem");
    System.out.println("6.exit");
    System.out.println("Enter your choice:");
    choice = sc.nextInt();
    if(choice==1){
        sum=a+b;
        System.out.println("sum is:"+sum);
    }
    if(choice==2){
        prod=a*b;
        System.out.println(prod);
    }
    if(choice==3){
        sub=a-b;
        System.out.println(sub);
    }
    if(choice==4){
        div=a/b;
        System.out.println(div);
    }
    if(choice==5){
        rem=a%b;
        System.out.println(rem);
    }
}while(choice!=6);
}
    
}
