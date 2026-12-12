import java.util.*;
public class Swap {
public static void main (String args[]){
Scanner sc = new Scanner(System.in);
System.out.println("enter 1st value ");
int a = sc.nextInt();
System.out.println("enter 2nd value ");
int b = sc.nextInt();
System.out.println("values before swap " + a +" " + b);
int temp = a; a = b ;
b= temp ; 
System.out.println("values after  swap " + a+ " " + b);
}}

