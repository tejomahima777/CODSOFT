import java.util.Scanner;
public class StudentGradeCalculator {
    public static void main(String[] args) throws InterruptedException{
        Scanner sc = new Scanner(System.in);
        System.out.println("=======================================================================");
        System.out.println("                        STUDENT GRADE CALCULATOR                       ");
        System.out.println("=======================================================================");

        System.out.print("Enter Student Name: ");
        String studentname = sc.nextLine();
        System.out.print("Enter number of Subjects: " );
        int subcount = sc.nextInt();
        int totalmarks = 0;

        for(int i=1;i<=subcount;i++)
        {
            System.out.print("Enter marks for Subject " + i + " (out of 100): ");
            int marks = sc.nextInt();
            if(marks < 0 || marks > 100)
            {
                System.out.println("Invalid marks! Please enter marks from 0 to 100.");
                i--;
                continue;
            }

            totalmarks = totalmarks + marks;
        }

        double percentage = (double) totalmarks / subcount;

        char grade;
        if(percentage>=90)
        {
            grade = 'A';
        }
        else if(percentage>=80)
        {
            grade = 'B';
        }
        else if(percentage>=70)
        {
            grade = 'C';
        }
        else if(percentage>=60)
        {
            grade = 'D';
        }
        else
        {
            grade = 'F';
        }
        System.out.println("\nCalculating result...");
        Thread.sleep(3000);
        System.out.println("=====================================");
        System.out.println("             RESULT CARD             ");
        System.out.println("=====================================");
        System.out.println("Student Name : " + studentname);
        System.out.println("Total Marks  : " + totalmarks);
        System.out.printf("Percentage   : %.1f %%", percentage);
        System.out.println("\nGrade        : " + grade);
         System.out.println("=====================================");
         sc.close();
        }
        
}
