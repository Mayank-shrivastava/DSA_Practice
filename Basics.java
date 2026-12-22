public class Basics {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        // Generate random number of the particular range
        int randomNum = (int) (Math.random() * 10000); // This will generate a random number between 0 and 9999
        System.out.println("Random Number: " + randomNum);

        System.out.println("Random Number between 1 and 10: " + getRandomNumber(1, 10));
    }

    public static int getRandomNumber(int min, int max) {
        return (int) (Math.random() * (max - min + 1) + min);
    }
}

class ArraysBasics {

}

class TimeComplexityBasics {
    // Time Complexity of O(n) -> Linear Time Complexity
    public static void ONTimeComplexity(int n) {
        for (int i = 0; i < n; i++) {
            System.out.println(i);
        }
    }

    // Time Complexity of O(n^2) -> Quadratic Time Complexity
    public static void ON2TimeComplexity(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.println(i + " " + j);
            }
        }
    }

    // Time Complexity of O(log n) -> Logarithmic Time Complexity
    public static void OLogNTimeComplexity(int n) {
        while (n > 1) {
            System.out.println(n);
            n = n / 2;
        }
    }

    public static void specialCases(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                System.out.println(i + " " + j);
            }
        }

        // this function gives TC: O(N^2)
        // Reason: 1+2+3+4 ....+N => N*(N+1)/2 => O(N^2)
    }

}

// Complexity Analysis ->
// Time vs Space Complexity
// Time Complexity != Time Taken
// Code runs faster on my machine can run slower on another machine
// Time Complexity is the number of steps taken by the algorithm to complete the
// task
// Based on the input size, the number of steps taken by the algorithm can be
// calculated and also grown as the input size grows

// Big O Notation is used to represent the time complexity of an algorithm
// Space Complexity is the amount of memory used by the algorithm to complete
// the task
