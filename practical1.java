import java.util.*; public class Practical1 {
int no1,no2,res;
public static void main(String args[]){ Practical1 p=new Practical1();
int ch;

do {
System.out.println("******Calculator application******"); System.out.println("1. Addition");
System.out.println("2. Substraction"); System.out.println("3. Multiplication"); System.out.println("4. Division"); System.out.println("0. Exit");
Scanner sc=new Scanner(System.in); System.out.println("enter the our choice:"); ch=sc.nextInt();
switch(ch){ case 1:
System.out.println("Addition "); System.out.println("enter the two number :"); p.no1=sc.nextInt();
p.no2=sc.nextInt(); p.res=p.no1+p.no2;
System.out.println("addition is :"+p.res); break;

case 2:
System.out.println("substraction "); System.out.println("enter the two number :"); p.no1=sc.nextInt();
p.no2=sc.nextInt(); p.res=p.no1-p.no2;
System.out.println("asubstraction is :"+p.res); break;

case 3:
System.out.println("multuplication "); System.out.println("enter the two number :"); p.no1=sc.nextInt();
p.no2=sc.nextInt(); p.res=p.no1*p.no2;
System.out.println("multiplication is :"+p.res);
 
break;

case 4:
try { System.out.println("division ");
System.out.println("enter the two number :"); p.no1=sc.nextInt();
p.no2=sc.nextInt(); p.res=p.no1/p.no2;
System.out.println("division is :"+p.res);
} catch (ArithmeticException e) { System.out.println("cannot divided by zero");
}
break;

case 0:
System.out.println("Calculator closed."); break;


default:
System.out.println("\n number(1-4)or 0 for a exit \n");


}
} while (ch!=0);

}
}
