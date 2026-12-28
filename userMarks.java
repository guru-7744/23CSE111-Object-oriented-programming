import java.util.Scanner; // 1. Import the Scanner class

public class inputFromuser{
    public static void main(String[] args) {
        // 2. Create a Scanner object
        Scanner scanner = new Scanner(System.in);

        // 3. Read different types of input
        System.out.print("Enter your name: ");
        String name = scanner.nextLine(); // Reads a full line of text

        System.out.print("Enter your age: ");
        int age = scanner.nextInt(); // Reads an integer

        System.out.print("Enter your GPA: ");
        double gpa = scanner.nextDouble(); // Reads a decimal number

        // Output the results
        System.out.println("Hello " + name + ", age " + age + ", GPA: " + gpa);

        // 4. Close the scanner when finished
        scanner.close();
    }
}
