//Alhanouf Allazam

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
//      1. Write a Java program to print the sum (addition), multiply, subtract, divide and remainder of
//      two numbers , takes two numbers as input
//      Test Data:
//      Input first number: 125
//      Input second number: 24
//      Expected Output :
//      125 + 24 = 149
//      125 - 24 = 101
//      125 x 24 = 3000
//      125 / 24 = 5
//      125 mod 24 = 5
        System.out.println("-------------------");
        System.out.println("EXERCISE #1");
        System.out.println("-------------------");

        int num1 = 0;
        int num2 = 0;

        try{
            System.out.print("Input first number: " );
            num1 = input.nextInt();
            System.out.print("Input second number: " );
            num2 = input.nextInt();
            calculate(num1, num2);//method calculate() handles the exceptions
        }catch (InputMismatchException e){
            System.out.println("Invalid input.");
            input.nextLine(); //clean the buffer
        }catch (Exception e){
            System.out.println("Unexpected error: " + e.getMessage());
            input.nextLine(); //clean the buffer
        }



//      2. Write a Java program that takes a number as input and prints its multiplication table up to
//      10.
//      Test Data:
//      Input a number: 8 Expected
//      Output :
//      8 x 1 = 8
//      8 x 2 = 16
//      8 x 3 = 24
//      ...
//      8 x 10 = 80
        System.out.println("\n-------------------");
        System.out.println("EXERCISE #2");
        System.out.println("-------------------");

        System.out.print("Input a number: " );
        int num = 0;
        try{
            num = input.nextInt();
            printMultiplicationTable(num);
        }catch (InputMismatchException e){
            System.out.println("Invalid input.");
            input.nextLine(); //clean the buffer
        }catch (Exception e){
            System.out.println("Unexpected error: " + e.getMessage());
            input.nextLine(); //clean the buffer
        }



//      3. Write a Java program to print the area and perimeter of a circle.
//      Test Data:
//      Radius = 7.5
//      Expected Output
//      Perimeter is = 47.12388980384689
//      Area is = 176.71458676442586
        System.out.println("\n-------------------");
        System.out.println("EXERCISE #3");
        System.out.println("-------------------");

        System.out.print("Radius = " );
        try{
            double radius = input.nextDouble();
            double area = calculateCircleArea(radius); //method calculateArea() throws exception
            double perimeter = calculateCirclePerimeter(radius); //method calculatePerimeter() throws exception
            System.out.println("Perimeter is = " + perimeter + "\nArea is = " + area);
        }catch (InputMismatchException e){
            System.out.println("Invalid input.");
            input.nextLine(); //clean the buffer
        }catch (Exception e){
            System.out.println(e.getMessage());
            input.nextLine(); //clean the buffer
        }



//      4. Java program to find out the average of a set of integers
//      Enter the count of numbers: 5
//      Enter an integer: 3
//      Enter an integer: 8
//      Enter an integer: 6
//      Enter an integer: 7
//      Enter an integer: 2
//      The average is: 5.2
        System.out.println("\n-------------------");
        System.out.println("EXERCISE #4");
        System.out.println("-------------------");

        try{
            System.out.print("Enter the count of numbers: " );
            int count = input.nextInt();

            if(count < 1){
                throw new Exception("Count must be 1 or more.");
            }

            int totalSum = acceptNumbers(count); //method acceptNumbers() handles exceptions
            System.out.println("The average is: " + ((double)totalSum/count));
        }catch (InputMismatchException e){
            System.out.println("Invalid input.");
            input.nextLine(); //clean the buffer
        }catch (Exception e){
            System.out.println(e.getMessage());
            input.nextLine(); //clean the buffer
        }



//      5. Write a Java program that accepts three integers as input, adds the first two integers
//      together, and then determines whether the sum is equal to the third integer.
//      Sample Output:
//      Input the first number : 5
//      Input the second number: 10
//      Input the third number : 15
//      The result is: true
//                --------
//      Input the first number : 10
//      Input the second number: 20
//      Input the third number : 25
//      The result is: false
        System.out.println("\n-------------------");
        System.out.println("EXERCISE #5");
        System.out.println("-------------------");

        try {
            System.out.print("Input the first number: ");
            int number1 = input.nextInt();
            System.out.print("Input the second number: ");
            int number2 = input.nextInt();
            System.out.print("Input the third number: ");
            int number3 = input.nextInt();
            System.out.println("The result is: " + (number1 + number2 == number3));
            input.nextLine(); //clean the buffer
        }catch (InputMismatchException e){
            System.out.println("Invalid input.");
            input.nextLine(); //clean the buffer
        }catch (Exception e){
            System.out.println("Unexpected error: " + e.getMessage());
            input.nextLine(); //clean the buffer
        }



//      6. Write a Java program to reverse a word.
//      Sample Output:
//      Input a word: dsaf
//      Reverse word: fasd
        System.out.println("\n-------------------");
        System.out.println("EXERCISE #6");
        System.out.println("-------------------");

        System.out.print("Input a word: " );
        String word = input.nextLine();
        try{
            String reversedWord = reverseWord(word); //method reverseWord() throws exception
            System.out.println("Reversed word: " + reversedWord);
        }catch (Exception e){
            System.out.println(e.getMessage());
            input.nextLine(); //clean the buffer
        }



//      7 - Java program to check whether the given number is even or odd
//      Enter a number: 33
//      The number is Odd
//      Enter a number: 24
//      The number is Even
        System.out.println("\n-------------------");
        System.out.println("EXERCISE #7");
        System.out.println("-------------------");

        System.out.print("Enter a number: " );
        try{
            int number = input.nextInt();
            System.out.println("The number is " + ((number % 2 == 0) ? "Even" : "Odd"));
        }catch (InputMismatchException e){
            System.out.println("Invalid input.");
            input.nextLine(); //clean the buffer
        }catch (Exception e){
            System.out.println("Unexpected error: " + e.getMessage());
            input.nextLine(); //clean the buffer
        }



//      8 - Java program to convert the temperature in Centigrade to Fahrenheit
//      Enter temperature in Centigrade: 43
//      Temperature in Fahrenheit is: 109.4
        System.out.println("\n-------------------");
        System.out.println("EXERCISE #8");
        System.out.println("-------------------");

        System.out.print("Enter temperature in Centigrade: " );
        try {
            int tempInC = input.nextInt();
            double tempInF = (double) tempInC * 9 / 5 + 32;

            System.out.println("Temperature in Fahrenheit is: " + tempInF);
            input.nextLine(); //clean the buffer
        }catch (InputMismatchException e){
            System.out.println("Invalid input.");
            input.nextLine(); //clean the buffer
        }catch (Exception e){
            System.out.println("Unexpected error: " + e.getMessage());
            input.nextLine(); //clean the buffer
        }



//      9.Write a Java program that takes a string and a number from the user,then prints the
//      character in the given index.
//              Test Data:
//      Input a string: Java Bootcamp
//      Input a number: 1
//      Expected Output: a
        System.out.println("\n-------------------");
        System.out.println("EXERCISE #9");
        System.out.println("-------------------");

        System.out.print("Input a string: " );
        String userString = input.nextLine();
        System.out.print("Input a number: " );
        try{
            int index = input.nextInt();
            System.out.println("Character at index " + index + " is: " + userString.charAt(index));
        }catch (InputMismatchException e){
            System.out.println("Invalid input.");
            input.nextLine(); //clean the buffer
        }catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
            input.nextLine(); //clean the buffer
        }catch (Exception e){
            System.out.println("Unexpected error: " + e.getMessage());
            input.nextLine(); //clean the buffer
        }



//      10. Write a Java program to print the area and perimeter of a rectangle.
//              Test Data:
//      Width = 5.6 Height = 8.5
//      Expected Output
//      Area is 5.6 * 8.5 = 47.60
//      Perimeter is 2 * (5.6 + 8.5) = 28.20
        System.out.println("\n-------------------");
        System.out.println("EXERCISE #10");
        System.out.println("-------------------");

        try {
            System.out.print("Width: ");
            double width = input.nextDouble();
            System.out.print("Height: ");
            double height = input.nextDouble();

            validateDimensions(height, width);//method validateDimensions() throws excepting

            double rectangleArea = calculateRectangleArea(height, width);
            double rectanglePerimeter = calculateRectanglePerimeter(height, width);

            System.out.println("Area is " + width + " * " + height + " = " + String.format("%.2f", rectangleArea));
            System.out.println("Perimeter is 2 * (" + width + " + " + height + ") = " + String.format("%.2f", rectanglePerimeter));
        }catch (InputMismatchException e){
            System.out.println("Invalid input.");
            input.nextLine(); //clean the buffer
        }catch (Exception e){
            System.out.println(e.getMessage());
            input.nextLine(); //clean the buffer
        }



//      11. Write a Java program to compare two numbers.
//      Input Data:
//      Input first integer: 25
//      Input second integer: 39
//      Expected Output
//      25 != 39
//      25 < 39
//      25 <= 39
        System.out.println("\n-------------------");
        System.out.println("EXERCISE #11");
        System.out.println("-------------------");

        try {
            System.out.print("Input first integer: ");
            int firstNum = input.nextInt();
            System.out.print("Input second integer: ");
            int secondNum = input.nextInt();

            compareNumbers(firstNum, secondNum);

        }catch (InputMismatchException e){
            System.out.println("Invalid input.");
            input.nextLine(); //clean the buffer
        }catch (Exception e){
            System.out.println(e.getMessage());
            input.nextLine(); //clean the buffer
        }



//      12. Write a Java program to convert seconds to hours, minutes and seconds.
//      Sample Output:
//      Input seconds: 86399
//      23:59:59
        System.out.println("\n-------------------");
        System.out.println("EXERCISE #12");
        System.out.println("-------------------");

        try {
            System.out.print("Input seconds: " );
            int seconds = input.nextInt();

            convertToHours(seconds); //method convertToHours() throws exception

        }catch (InputMismatchException e){
            System.out.println("Invalid input.");
            input.nextLine(); //clean the buffer
        }catch (Exception e){
            System.out.println(e.getMessage());
            input.nextLine(); //clean the buffer
        }



//      13. Write a Java program that accepts four integers from the user and prints equal if all
//      four are equal, and not equal otherwise.
//              Sample Output:
//      Input first number: 25
//      Input second number: 37
//      Input third number: 45
//      Input fourth number: 23
//      Numbers are not equal!
        System.out.println("\n-------------------");
        System.out.println("EXERCISE #13");
        System.out.println("-------------------");

        try {
            System.out.print("Input first number: ");
            int number_1 = input.nextInt();
            System.out.print("Input second number: ");
            int number_2 = input.nextInt();
            System.out.print("Input third number: ");
            int number_3 = input.nextInt();
            System.out.print("Input fourth number: ");
            int number_4 = input.nextInt();

            if(number_1 == number_2 && number_2 == number_3 && number_3 == number_4){
                System.out.println("Numbers are equal.");
            } else {
                System.out.println("Numbers are NOT equal."); //this is a valid situations no need to throw exception
            }
        }catch (InputMismatchException e){
            System.out.println("Invalid input.");
            input.nextLine(); //clean the buffer
        }catch (Exception e){
            System.out.println(e.getMessage());
            input.nextLine(); //clean the buffer
        }



//      14. Write a Java program that reads an integer and check whether it is negative, zero, or positive.
//              Test Data
//      Input a number: 7 Expected Output :
//      Number is positive
        System.out.println("\n-------------------");
        System.out.println("EXERCISE #14");
        System.out.println("-------------------");

        try{
            System.out.print("Input a number: ");
            int numb = input.nextInt();
            if(numb == 0){
                System.out.println("Number is zero");
            } else if (numb > 0) {
                System.out.println("Number is positive");
            } else {
                System.out.println("Number is negative");
            }
        }catch (InputMismatchException e){
            System.out.println("Invalid input.");
            input.nextLine(); //clean the buffer
        }catch (Exception e){
            System.out.println(e.getMessage());
            input.nextLine(); //clean the buffer
        }



//      15.Write a program to enter the numbers till the user wants and at the end it
//      should display the count of positive, negative and zeros entered (End loop use -1 ,Don’t count -1).
//              Test data
//      1
//      3
//      0
//      -2
//      -4
//      -1
//      2 positives
//      1 zero
//      2 negatives
        System.out.println("\n-------------------");
        System.out.println("EXERCISE #15");
        System.out.println("-------------------");

        int userNum = 1;
        int totalPositives = 0;
        int totalNegatives = 0;
        int totalZeros = 0;

        do{
            System.out.print("Input a number or -1 to stop: " );
            try {
                userNum = input.nextInt();
                if (userNum == 0)
                    totalZeros++;
                else if (userNum > 0)
                    totalPositives++;
                else if (userNum != -1)
                    totalNegatives++;
            }catch (InputMismatchException e){
                System.out.println("Invalid input.");
                input.nextLine(); //clean the buffer
            }catch (Exception e){
                System.out.println(e.getMessage());
                input.nextLine(); //clean the buffer
            }
        } while (userNum != -1);

        System.out.println(totalPositives + " Positives");
        System.out.println(totalZeros + " Zero");
        System.out.println(totalNegatives + " Negatives");



//      16 - Write a program that prompts the user to input an integer and then outputs the
//      number with the digits reversed.
//      For example, if the input is 12345, the output should be 54321.
        System.out.println("\n-------------------");
        System.out.println("EXERCISE #16");
        System.out.println("-------------------");

        System.out.print("Input a number: " );
        input.nextLine();
        String numString = input.nextLine();
        String reversedStr = "";

        for(int i = numString.length()-1; i >= 0; i--){
            reversedStr += numString.charAt(i);
        }

        System.out.println("Reversed number: " + reversedStr);


//      17 - Write a program to enter the numbers till the user wants and at the end the
//      program should display the largest and smallest numbers entered.
//      enter the number : 4
//      enter the number : 5
//      enter the number : -1
//      enter the number : 9
//      the large number : 9
//      the small number : -1
        System.out.println("\n-------------------");
        System.out.println("EXERCISE #17");
        System.out.println("-------------------");

        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;

        while (true) {
            System.out.print("Enter a number or -999 to stop: ");
            try{
                int n = input.nextInt();
                if (n == -999) {
                    break;
                }
                if (n > largest) {
                    largest = n;
                }
                if (n < smallest) {
                    smallest = n;
                }
            }catch (InputMismatchException e){
                System.out.println("Invalid input.");
                input.nextLine(); //clean the buffer
            }catch (Exception e){
                System.out.println(e.getMessage());
                input.nextLine(); //clean the buffer
            }
        }

        if (largest == Integer.MIN_VALUE) {
            System.out.println("No numbers were entered.");
        } else{
            System.out.println("The large number: " + largest);
            System.out.println("The small number: " + smallest);
        }



//      18 - Determine and print the number of times the character ‘a’ appears in the input
//      entered by the user.
//      Enter String:
//      Java bootcamp
//      Output: Number of a's: 3
        System.out.println("\n-------------------");
        System.out.println("EXERCISE #18");
        System.out.println("-------------------");

        input.nextLine();
        System.out.print("Enter string: ");
        String str = input.nextLine();

        try {
            if (str.trim().isEmpty())
                throw new Exception("Please enter a valid string.");
            int aCount = 0;
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) == 'a')
                    aCount++;
            }

            System.out.println("Number of a's: " + aCount);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }

    }

    //EXERCISE #1
    static void calculate(int num1, int num2){
        System.out.println(num1 + " + " + num2 + " = " + (num1+num2));
        System.out.println(num1 + " - " + num2 + " = " + (num1-num2));
        System.out.println(num1 + " x " + num2 + " = " + (num1*num2));
        try {
            System.out.println(num1 + " / " + num2 + " = " + (num1/num2));
            System.out.println(num1 + " mod " + num2 + " = " + (num1 % num2));
        }catch(ArithmeticException e){
            System.out.println("Arithmetic Exception occurs: " + e.getMessage());
            input.nextLine(); //clean the buffer
        }catch (Exception e){
            System.out.println(e.getMessage());
            input.nextLine(); //clean the buffer
        }
    }

    //EXERCISE #2
    static void printMultiplicationTable(int num){
        for(int i = 1; i <= 10; i++){
            System.out.println(num + " x " + i + " = " + (num*i));
        }
    }

    //EXERCISE #3
    static double calculateCircleArea(double radius)throws Exception{
        if(radius < 0)
            throw new Exception("radius must be positive number.");
        return Math.PI * (radius*radius);
    }

    static double calculateCirclePerimeter(double radius)throws Exception{
        if(radius < 0)
            throw new Exception("radius must be positive number.");
        return 2 * Math.PI * radius;
    }

    //EXERCISE #4
    static int acceptNumbers(int count){
        int totalSum = 0;

        for(int i = 0; i < count; i++){
            System.out.print("Enter an integer: ");
            try{
                totalSum += input.nextInt();
            }catch (InputMismatchException e){
                System.out.println("Invalid input.");
                input.nextLine(); //clean the buffer
                i--; //don't count this iteration
            }catch (Exception e){
                System.out.println("Unexpected error: " + e.getMessage());
                input.nextLine(); //clean the buffer
                i--; //don't count this iteration
            }

        }
        return totalSum;
    }

    //EXERCISE #6
    static String reverseWord(String word)throws Exception{
        if(word.trim().isEmpty())
            throw new Exception("Please enter valid word.");

        String reversedWord = "";
        for(int i = word.length()-1; i >= 0; i--){
            reversedWord += word.charAt(i);
        }
        return reversedWord;
    }

    //EXERCISE #10
    static double calculateRectangleArea(double height, double width){
        return height * width;
    }

    static double calculateRectanglePerimeter(double height, double width){
        return 2 * (height + width);
    }

    static void validateDimensions(double height, double width) throws Exception {
        if (height <= 0 || width <= 0)
            throw new Exception("Height and width must be greater than zero.");
    }

    //EXERCISE #11
     static void compareNumbers(int firstNum, int secondNum){
        if (firstNum == secondNum)
            System.out.println(firstNum + " == " + secondNum);
        else
            System.out.println(firstNum + " != " + secondNum);
        if (firstNum < secondNum)
            System.out.println(firstNum + " < " + secondNum);
        if (firstNum > secondNum)
            System.out.println(firstNum + " > " + secondNum);
        if (firstNum <= secondNum)
            System.out.println(firstNum + " <= " + secondNum);
        if (firstNum >= secondNum)
            System.out.println(firstNum + " >= " + secondNum);
    }

    //EXERCISE #12
    static void convertToHours(int seconds)throws Exception{
        if(seconds < 0)
            throw new Exception("Seconds must be positive.");

        int hours  = seconds / 3600; // 1h = 3600s
        seconds %= 3600;
        int minutes = seconds / 60; // 1m = 60s
        seconds %= 60;

        System.out.printf("%d:%02d:%02d\n", hours, minutes, seconds);
    }
}
