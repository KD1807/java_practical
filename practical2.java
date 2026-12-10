import java.util.*; public class Practical2 {
public static void main(String[] args) { Scanner sc=new Scanner(System.in); int arr[]=new int[10];
int even=0; int odd=0;
System.out.println("enter the array elements :"); for(int i=0;i<10;i++){
arr[i]=sc.nextInt();
}
System.out.println("array elements are :"); for(int i=0;i<10;i++){
System.out.println(+arr[i]);

if(arr[i]%2==0){ even++;
}
else{
odd++;
}
}
System.out.println("even nuumber on the array is :"+even); System.out.println("odd number on array :"+odd);
}
}
