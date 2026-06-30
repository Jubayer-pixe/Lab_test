import java.util.Scanner;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class Employee {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the name of employee");
        // String name = sc.nextLine();
        // System.out.println("Enter the age of employee");
        // int age = sc.nextInt();
        // System.out.println("Enter the salary of employee");
        // float salary = sc.nextFloat();
        // System.out.println("Welcome "+name);
        // System.out.println("Your age is "+age);
        // System.out.println("Your salary is "+salary);

        // int age = 15;
        // if(age>=50){
        // System.out.println("You are old");
        // }
        // else if(age >=18){
        // System.out.println("You are young");
        // }
        // else{
        // System.out.println("You are kid");
        // }

        // 1. Largest of two numbers.
        // System.out.print("Enter the first number: ");
        // int num1 = sc.nextInt();
        // System.out.print("Enter the second number: ");
        // int num2 = sc.nextInt();

        // if (num1 > num2) {
        // System.out.println(num1 + " is the largest number.");
        // } else {
        // System.out.println(num2 + " is the largest number.");
        // }
        // Scanner sc1 = new Scanner(System.in);
        // int age = 18;
        // double GPA = 3.8;

        // if (age>=18){
        // if(GPA>=3.8){
        // System.out.println("You are eligible for admission");
        // }
        // else if(GPA>=3.5){
        // System.out.println("Ragular admission");
        // }else{
        // System.out.println("Low GPA");
        // }
        // }
        // else{
        // System.out.println("You are not eligible for admission");
        // };

        // String day = "Monday";
        // switch (day) {
        // case "Monday":
        // System.out.println("It is Monday");
        // break;
        // case "Tuesday":
        // System.out.println("It is Tuesday");
        // break;
        // default:
        // System.out.println("It is not a weekday");

        // }

        // switch (day) {
        // case "Monday" -> {
        // System.out.println("It is Monday");
        // System.out.println("It is Monday");
        // System.out.println("It is Monday");

        // }
        // case "Tuesday" -> System.out.println("It is Tuesday");
        // default -> System.out.println("It is not a weekday");
        // }

        // System.out.println("RelationalOperators");
        // int num1 = 10;
        // int num2 = 20;
        // System.out.println(num1 > num2);
        // System.out.println(num1 < num2);
        // System.out.println(num1 >= num2);
        // System.out.println(num1 <= num2);
        // System.out.println(num1 == num2);
        // System.out.println(num1 != num2);

        // }

        // double amount = 1500;
        // double discount;

        // if (ammount >= 2000) {
        // discount = ammount * .20;
        // } else if (ammount >= 1000) {
        // discount = ammount * .10;
        // } else {
        // discount = 0;
        // }

        // System.out.println("Amount is " + amount);
        // System.out.println("Discount is " + discount);
        // System.out.println("Net amount is " + (amount - discount));

        // System.out.println("==For loop==");
        // for (int i = 1; i <= 10; i++) {
        // System.out.println("For Loop" + i);
        // }

        // System.out.println("==While loop==");
        // int i = 1;
        // while (i <= 10) {
        // System.out.println("While Loop" + i);
        // i++;
        // }

        // String[] fruits = {"Apple", "Banana", "Orange", "Mango", "Grapes"};
        // for (String fruit : fruits) {
        // if(fruit.equals("Banana")||fruit.equals("Mango")){
        // System.out.println(fruit);
        // }

        // }

        // for (String fruit : fruits) {
        // switch (fruit) {
        // case "Apple" -> System.out.println("pineapple");
        // case "Banana" -> System.out.println("mango");
        // case "Orange" -> System.out.println("orange");
        // default -> {}
        // }

        // int year = sc.nextInt();
        // if(year % 400 == 0|| (year % 4 == 0 && year % 100 != 0)){
        // System.out.println(year + " is a leap year");
        // }else{
        // System.out.println(year + " is not a leap year");
        // }

        // for (int i = 100; i >= 1; i--) {
        // for (int j = 1; j <= i; j++) {
        // System.out.print("* ");
        // }
        // System.out.println();
        // }

        // for(int i=1; i<=100; i++){
        // if (i%2==0){
        // System.out.println("Even number is "+i);
        // }else{
        // System.out.println("Odd number is "+i);
        // }
        // }

        // int sum = 0;
        // for (int i = 1; i <= 20; i++) {
        // sum += i;
        // }
        // System.out.println("Total sum is " + sum);

        // int Into = 1;
        // for (int i = 1; i <= 5; i++) {
        // Into *= i;
        // }
        // System.out.println("Total sum is " + Into);

        // int number = 5;
        // for (int i = 1; i <= 10; i++) {
        // System.out.println(number + " x " + i + " = " + (i * number));
        // }

        // for (int i = 1; i <= 10; i++) {
        // System.out.println(10 + " x " + i + " = " + (i * 10));
        // }

        // String text = "Hello";
        // System.out.println(text.length());

        // System.out.println(text.charAt(2));
        // System.out.println(text.charAt(3));
        // System.out.println(text.charAt(4));

        // System.out.println(text.toUpperCase());
        // System.out.println(text.toLowerCase());
        // System.out.println(text.contains("ll"));
        // System.out.println(text.startsWith("He"));
        // System.out.println(text.endsWith("lo"));
        // System.out.println(text.indexOf("l"));
        // System.out.println(text.lastIndexOf("l"));
        // System.out.println(text.substring(1));
        // System.out.println(text.substring(1, 3));
        // System.out.println(text.replace("l", "L"));
        // System.out.println(text.trim());

        // String empty;
        // // empty="";
        // // System.out.println(empty.isEmpty());
        // empty=null;
        // System.out.println(empty.isEmpty());

        // String blank = " ";
        // System.out.println(blank.isBlank());
        // System.out.println("Hello".concat(" World"));
        // System.out.println("Hello".equals("hello"));
        // System.out.println("Hello".equalsIgnoreCase("hello"));

        // String csv = "Apple,Banana,Orange,Mango,Grapes";
        // String[] fruits = csv.split(",");
        // // for (String fruit : fruits) {
        // // System.out.println(fruit);
        // // }

        // String val = String.join("-",fruits);
        // System.out.println(val);

        // System.out.println("*".repeat(10));

        // int[] marks = new int[5];
        // marks[0] = 10;
        // marks[1] = 20;
        // marks[2] = 30;
        // marks[3] = 40;
        // marks[4] = 50;
        // System.out.println(marks[2]);

        // for (int i = 0; i < marks.length; i++) {
        // System.out.println(marks[i]);
        // }

        // for (int i : marks) {
        // System.out.println(i);
        // }

        // System.out.println(Arrays.toString(marks));
        // System.out.println(marks.length);

        // Integer[] arr= {10,50,40,20,60,30,70,80,90,100};

        // int max = arr[0];
        // for (int i = 1; i < arr.length; i++) {
        // if(arr[i]>max){
        // max = arr[i];
        // }
        // }
        // System.out.println(max);

        // int min = arr[0];
        // for (int i = 1; i < arr.length; i++) {
        // if(arr[i]<min){
        // min = arr[i];
        // }
        // }
        // System.out.println(min);

        // Arrays.sort(arr);
        // System.out.println(Arrays.toString(arr));
        // Arrays.sort(arr,Collections.reverseOrder());
        // System.out.println(Arrays.toString(arr));
        // Arrays.sort(arr,2,6);
        // System.out.println(Arrays.toString(arr));

        // String[] names = { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K",
        // "L", "M", "N", "O", "P", "Q", "R",
        // "S", "T", "U", "V", "W", "X", "Y", "Z" };

        // Arrays.sort(names, Collections.reverseOrder());
        // System.out.println(Arrays.toString(names));

        // String[] Employee = { "Rofik", "Sofik", "Jobbar", "Borkot", "Munna", "Ali" };
        // Arrays.sort(Employee, (a, b) -> a.length() - b.length());
        // Arrays.sort(Employee, (a, b) -> b.length() - a.length());
        // System.out.println(Arrays.toString(Employee));

        // int[] abc = {5,2,7,8,55,44,1,2,5};
        // int[] xyz = Arrays.copyOf(abc, abc.length);
        // abc[0]=100;
        // xyz[2]=500;
        // System.out.println(Arrays.toString(abc));
        // System.out.println(Arrays.toString(xyz));
        // int[] arr2 = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        // for (int i = arr2.length - 1; i >= 0; i--) {
        // System.out.println(arr2[i]);
        // };


        // int[][] arr = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        // for (int i = 0; i < arr.length; i++) {
        //     for (int j = 0; j < arr[i].length; j++) {
        //         System.out.print(arr[i][j] + " ");
        //     }
        //     System.out.println();//line break
        // }







































        

    }
}
