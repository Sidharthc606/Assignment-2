import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class HDFCTrainingApp {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        String name=sc.nextLine();

        System.out.print("Enter Employee ID: ");
        int id=sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department: ");
        String department=sc.nextLine();

        TrainingModule trainingModule = new TrainingModule("Basics of java",8);
        Employee employee = new Employee(id,name,department,trainingModule);

        employee.showDetails();

        System.out.print("Original : ");
        String original=sc.nextLine();
        System.out.println("Reversed : "+StringAnalyzer.reverseString(original));
        StringAnalyzer.demonstrateStringMutability();
        StringAnalyzer.compareStrings("Hello","Hello");
        StringAnalyzer.performStringOperations("Hello World");

        System.out.print("Enter the no. of scores: ");
        int n=sc.nextInt();

        int[] scores = new int[n];

        for(int i=0; i<n; i++){
            scores[i]=sc.nextInt();
        }

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int total =0;
        System.out.println("Scores: ");
        for(int i=0; i<n; i++){
            if(scores[i]>=max){
                max=scores[i];
            }
            if(scores[i]<=min){
                min=scores[i];
            }
            total=total+scores[i];
            System.out.print(scores[i] + " ");
        }

        double average = (double) total / n;

        System.out.println("\nAverage: " + average);
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);

        sc.close();

        System.out.println("Multiplication Table:");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print(i * j + "\t");
            }
            System.out.println();
        }

        if (args.length == 3) {
            int sumFromArgs = 0;
            for (String arg : args) {
                sumFromArgs += Integer.parseInt(arg);
            }
            System.out.println("Sum from args: " + sumFromArgs);
        } else {
            System.out.println("Please provide 3 integers as command-line arguments.");
        }
    }
}