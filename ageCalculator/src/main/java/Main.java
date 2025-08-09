import java.util.Scanner;

//Instructions:
//Write a Java program that prompts the user to enter their age and then prints a
//message to the console that tells them how many years they have until they are
//100 years old.
//Your program should:
//    ● Take in an age from the user.
//    ● Calculate the years left until they are 100 years old.
//    ● Return a message to tell the user how many years they have until they are 100.
//

public  class Main{
    public static void main(String[] args){

        int age;
        Scanner scanner = new Scanner(System.in);
        int yearsLeft;

        System.out.print("How old are you? ");
        age = scanner.nextInt();
        yearsLeft = 100 - age;
        System.out.println("You have " + yearsLeft + " years left until you are 100 years old!!!");

        scanner.close();

    }
}