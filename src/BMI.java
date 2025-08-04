import java.util.Scanner;

public class BMI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào cân nặng (Kg)");
        double weight = sc.nextDouble();
        System.out.println("Nhập vào chiều cao (m)");
        double height = sc.nextDouble();
        double bmi = weight / Math.pow(height, 2);
        System.out.printf("%-20s%s", "bmi", "Interpretation\n");
        if(bmi < 18.5){
            System.out.printf("%-20.2f%s",bmi,"underweight");
        }else if(bmi >=18.5 && bmi < 25){
            System.out.printf("%-20.2f%s",bmi,"Normal");
        }else if(bmi >= 25 && bmi < 30){
            System.out.printf("%-20.2f%s",bmi,"Overweight");
        }else if(bmi >= 30){
            System.out.printf("%-20.2f%s",bmi,"Obese");
        }
    }
}
