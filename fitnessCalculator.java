import java.util.Scanner;

public class fitnessCalculator {

// Methods //
   public static double calculateBMI(double weight, double height) {
       return (weight * 703.0) / (height * height);
   }

   public static int maxHeartRate(int age) {
       return 220 - age;
   }

   public static double caloriesBurned(double minutes, double weight) {
       return minutes * weight * 0.063;
   }

   public static double dailyWaterIntake(double weight) {
       return weight * 0.5;
   }

   public static double runningPace(double distance, double minutes) {
       return minutes / distance;
   }

   public static double lbsToKg(double pounds) {
       return pounds * 0.4536;
   }

            //Skeleton //

   public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       int choice = 0;

       while (choice != 7) {
           System.out.println("\n===== Fitness Calculator =====");
           System.out.println("1. Calculate BMI");
           System.out.println("2. Maximum Heart Rate");
           System.out.println("3. Calories Burned (Running)");
           System.out.println("4. Daily Water Intake (oz)");
           System.out.println("5. Running Pace (min/mile)");
           System.out.println("6. Convert Pounds to Kilograms");
           System.out.println("7. Exit");
           System.out.print("Enter your choice (1-7): ");
           choice = scanner.nextInt();

           switch (choice) {
               case 1:
                   System.out.print("Enter weight (lbs): ");
                   double w1 = scanner.nextDouble();
                   System.out.print("Enter height (inches): ");
                   double h1 = scanner.nextDouble();
                   System.out.printf("BMI = %.2f\n", calculateBMI(w1, h1));
                   break;

               case 2:
                   System.out.print("Enter your age: ");
                   int age = scanner.nextInt();
                   System.out.printf("Max Heart Rate = %d bpm\n", maxHeartRate(age));
                   break;

               case 3:
                   System.out.print("Enter minutes of running: ");
                   double min3 = scanner.nextDouble();
                   System.out.print("Enter your weight (lbs): ");
                   double w3 = scanner.nextDouble();
                   System.out.printf("Calories Burned = %.2f\n", caloriesBurned(min3, w3));
                   break;

               case 4:
                   System.out.print("Enter your weight (lbs): ");
                   double w4 = scanner.nextDouble();
                   System.out.printf("Water Intake = %.2f oz\n", dailyWaterIntake(w4));
                   break;

               case 5:
                   System.out.print("Enter distance (miles): ");
                   double d5 = scanner.nextDouble();
                   System.out.print("Enter total minutes: ");
                   double min5 = scanner.nextDouble();
                   System.out.printf("Pace = %.2f min/mile\n", runningPace(d5, min5));
                   break;

               case 6:
                   System.out.print("Enter weight (lbs): ");
                   double lbs6 = scanner.nextDouble();
                   System.out.printf("Weight = %.2f kg\n", lbsToKg(lbs6));
                   break;

               case 7:
                   System.out.println("Stay healthy! Goodbye!");
                   break;

               default:
                   System.out.println("Invalid choice. Please try again.");
           }
       }

       scanner.close();
   }
}