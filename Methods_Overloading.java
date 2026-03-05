/*   Method overloading refers to a concept in Java where a class can have multiple methods with the same 
  name but different parameters. */

  // Create two addition methods with different parameters
  

public class Methods_Overloading {
    // Method 1: Adds two integers
    static int add(int a, int b) {
        return a + b;
    }
    // Method 2: Adds two doubles
    static double add(double a, double b) {
        return a + b;
    }
    // Main method to test the overloaded methods
    public static void main(String[] args) {
        System.out.println(add(5, 10)); // Calls the first method
        System.out.println(add(5.5, 10.5)); // Calls the second method
    }
}
  
