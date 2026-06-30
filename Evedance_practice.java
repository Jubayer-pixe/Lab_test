import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Evedance_practice {
     public static void main(String[] args) {

          // Conditional Sum

          Scanner aa = new Scanner(System.in);

          // int a = 0;

          // while (true) {
          // int b = aa.nextInt();
          // if (b == -1) {
          // break;
          // }
          // a += b;
          // }

          // System.out.println("Conditisional Sum" + a);

          // Array Sum

          // int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
          // int sum = 0;

          // for (int i = 0; i < arr.length; i++) {
          // sum += arr[i];
          // }

          // System.out.println("Array Sum = " + sum);
          // System.out.println("Array " + Arrays.toString(arr));

          // 2d array sum

          // int sum1 = 0;
          // // System.out.println("2d Array " + Arrays.deepToString(arr1));

          // for (int i = 0; i < arr1.length; i++) {
          // for (int j = 0; j < arr1[i].length; j++) {
          // sum1 += arr1[i][j];
          // System.out.print(arr1[i][j] + " ");
          // }
          // System.out.println();

          // }

          // System.out.println("2d Array Sum = " + sum1);

          // //for each loop 2d array sum

          // int sum2 = 0;
          // for (int[] arr2 : arr1) {
          // for (int arr3 : arr2) {
          // System.out.println(arr3 + " ");
          // sum2 += arr3;
          // }
          // }
          // System.out.println("2d Array Sum = " + sum2);

          // Factorial
          // Scanner sc = new Scanner(System.in);
          // int fact = 1;
          // int num = sc.nextInt();
          // for (int i = 1; i <= num; i++) {
          // fact = fact * i;
          // }
          // System.out.println("Factorial of " + num + " is " + fact);

          // Prime Number

          // int num = sc.nextInt();
          // int count = 0;
          // for (int i = 2; i < num; i++) {
          // if (num % i == 0) {
          // count++;
          // }
          // }
          // if (count == 0) {
          // System.out.println(num + " is Prime Number");
          // } else {
          // System.out.println(num + " is not Prime Number");
          // }

          // boolean isprime = true;
          // if (num <= 1) {
          // isprime = false;
          // } else
          // for (int i = 2; i <= Math.sqrt(num) / 2; i++) {
          // if (num % i == 0) {
          // isprime = false;
          // break;
          // }
          // }
          // if (isprime) {
          // System.out.println(num + " is Prime Number");
          // } else {
          // System.out.println(num + " is not Prime Number");
          // }

          // Array sorting assending or desending

          // int arr[] = { 1, 6, 3, 10, 5, 2, 9, 8, 7, 4 };
          // int[][] arr1 = { { 1, 2, 9 }, { 4, 7, 6 }, { 5, 8, 3 } };

          // Sort(arr, true);
          // Print(arr, true);
          // Sort(arr, false);
          // Print(arr, false);

          // for (int[] p : arr1) {
          // Sort(p, true);
          // Print2d(p, true);

          // }

          // int numA = aa.nextInt();//10
          // int numB = aa.nextInt();//20
          // int numC = aa.nextInt();//30

          // if (numA > numB && numA > numC) {
          // System.out.println("A is largest"+numA);
          // } else if (numB > numA && numB > numC) {
          // System.out.println("B is largest"+numB);
          // } else if (numC > numA && numC > numB) {
          // System.out.println("C is largest"+numC);
          // } else {
          // System.out.println("All are equal");
          // }

          // int[] nummber = { 10, 80, 30, 40, 100, 60, 70, 20, 90, 50 };
          // int max = nummber[0];
          // for(int i:nummber){
          // if(i>max){
          // max=i;
          // }
          // }
          // System.out.println("Largest number is "+max);
          // int min = nummber[0];
          // for(int i:nummber){
          // if(i<min){
          // min=i;
          // }
          // }
          // System.out.println("Smallest number is "+min);

          // String line = aa.nextLine();
          // String[] words = line.split(",");
          // System.out.println("The Array" + Arrays.toString(words));
          // int max = Integer.parseInt(words[0].trim());
          // int min = Integer.parseInt(words[0].trim());


          // for(String arr:words){
          //      int num = Integer.parseInt(arr.trim());
          //      if(num>max){
          //           max=num;
          //      }
          //      if(num<min){
          //           min=num;
          //      }
          // }
          // System.out.println("The largest number is "+max);
          // System.out.println("The smallest number is "+min);

          //Email Validation===================================


          // System.out.println("Enter Email:");
          // String email = aa.nextLine();
          // if (email.contains("@")&& email.contains("."))  {
          //      System.out.println("Email is valid");
          // } else {
          //      System.out.println("Email is not valid");
          // }






     }

     public static void Sort(int[] arr, boolean isassanding) {
          if (isassanding) {
               for (int i = 0; i < arr.length; i++) {
                    for (int j = i + 1; j < arr.length; j++) {
                         if (arr[i] > arr[j]) {
                              int temp = arr[i];
                              arr[i] = arr[j];
                              arr[j] = temp;
                         }
                    }
               }
          } else {
               for (int i = 0; i < arr.length; i++) {
                    for (int j = i + 1; j < arr.length; j++) {
                         if (arr[i] < arr[j]) {
                              int temp = arr[i];
                              arr[i] = arr[j];
                              arr[j] = temp;
                         }
                    }
               }
          }
     }

     public static void Print(int[] arr, boolean print) {

          if (print) {
               System.out.println("Assending Order");
               for (int num : arr) {
                    System.out.print(num + " ");
               }
               System.out.println();
          } else {
               System.out.println("Desending Order");
               for (int num : arr) {
                    System.out.print(num + " ");
               }
               System.out.println();
          }
     }

     public static void Print2d(int[] arr1, boolean istrue) {
          if (istrue) {
               System.out.println("Assending Order");
               for (int num : arr1) {
                    System.out.print(num + " ");
               }
               System.out.println();
          } else {
               System.out.println("Desending Order");
               for (int num : arr1) {
                    System.out.print(num + " ");
               }
               System.out.println();
          }
     }


     public static void problem12(){
          Set<Integer> unique = new HashSet<>();

          while(unique.size() < 10){
               unique.add((int)(Math.random()*100)+1);
          }
          System.out.println(unique);
          
          
     }
}
