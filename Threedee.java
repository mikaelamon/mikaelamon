import java.util.Scanner;
public class Threedee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][][] grades = new int[1][3][3]; // this stores the grades for 1 sections and 3 students and 3 subjects
        String[] subjects = {"Java", "Database", "Networking"}; // the names of the subjects
        
        int sum = 0;

        //loop through each section student and subject

        for (int a = 0; a < 1; a++) {
            for (int b = 0; b < 3; b++) {
                for (int c = 0; c < 3; c++) {
                    System.out.println("Section " + (a + 1) + "Student " + (b + 1) + "Enter grade for subject " + (c + 1) + " (Java, Database, Networking): ");
                    grades[a][b][c] = sc.nextInt(); // this saves the entered grade in the array
                               

                }
            }
        }

        //for this one, it will display and calculate the grades

        for (int a = 0; a < 1; a++) {
            double secTotal = 0;
            System.out.println("SECTION " + (a + 1));
            System.out.println("=================================");

            for (int b = 0; b < 3; b++) {
                double stuTotal = 0;
                System.out.println("STUDENT " + (b + 1));

                for (int c = 0; c < 3; c++) {
                    int grade = grades[a][b][c]; // this will get the students grade
                    stuTotal += grade; //this will add the grade to the total of students
                    System.out.printf("%-12s %d%n", subjects[c] + ":", grade); // this will display the subjects and grades
                
                }

                secTotal += stuTotal; // this will add the students total to the total of the section

                //this will calculate the students average
                double studentAve = stuTotal / 3;
                System.out.printf("Student Average: %.2f%n", studentAve);

                //if else to see if the student has passed of failed

                if (studentAve >= 75) {
                    System.out.println("Student: Passed");

                } else {
                    System.out.println("Student: Failed");
                }

            }

            //this will display the sections average

            System.out.println("==================================");
            System.out.printf("Section Average: %.2f%n", secTotal / 9);
        }


    }
}
