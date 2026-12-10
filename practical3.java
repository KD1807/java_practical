import java.util.*; public class Practical3 {
public static void main(String args[]) { Scanner sc = new Scanner(System.in);

int r1, r2, c1, c2;

System.out.println("Enter rows and columns of first matrix:"); r1 = sc.nextInt();
c1 = sc.nextInt();

System.out.println("Enter rows and columns of second matrix:"); r2 = sc.nextInt();
c2 = sc.nextInt();

if (r1 == r2 && c1 == c2) {
int arr1[][] = new int[r1][c1];
int arr2[][] = new int[r2][c2];
int add[][] = new int[r1][c1];

System.out.println("Enter first matrix elements:"); for (int i = 0; i < r1; i++) {
for (int j = 0; j < c1; j++) { arr1[i][j] = sc.nextInt();
}
}

System.out.println("Enter second matrix elements:"); for (int i = 0; i < r2; i++) {
for (int j = 0; j < c2; j++) { arr2[i][j] = sc.nextInt();
}
}

for (int i = 0; i < r1; i++) { for (int j = 0; j < c1; j++) {
add[i][j] = arr1[i][j] + arr2[i][j];
}
 
}

System.out.println("Addition of two matrices:"); for (int i = 0; i < r1; i++) {
for (int j = 0; j < c1; j++) { System.out.print(add[i][j] + " ");
}
System.out.println();
}
} else {
System.out.println(
"Matrix addition is not possible. Dimensions must be same."
);
}

sc.close();
}
}
