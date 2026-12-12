import java.util.*;
public class fibo {
public static void main (String args[]){
Scanner sc = new Scanner(System.in);
System.out.println("enter  limit ");
int l = sc.nextInt();
int a =0 ; int b = 1;
System.out.println(a +"\n"+b);
int temp =0;
while (b<l){
System.out.println(a+b);
temp = a;
a = b ; 
b = temp+b;

}
}}
