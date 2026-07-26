import java.util.Scanner;

public class marksGrade{

    public static void main(String[] args) {

        int studentCount, chemistryMarks, mathematicsMarks, physicsMarks, studentID;
        int subjectsTotal = 0, chemistryTotal = 0, mathematicsTotal = 0, physicsTotal = 0;
        int threeSubject = 0, userChoice = 0;
        float averageMarks = 0, chemistryAverage = 0, mathematicsAverage = 0, physicsAverage = 0;
        int[][] studentMarks;
        char[][] studentGrade;
        boolean loop = true;
        char score;

        Scanner input = new Scanner(System.in);

        System.out.print("How many students in the class: ");
        studentCount = input.nextInt();

        studentMarks = new int[studentCount][4];
        studentGrade = new char[studentCount][4];

        // Input student details
        for (int i = 0; i < studentCount; i++) {

            System.out.print("\nEnter Student ID: ");
            studentID = input.nextInt();

            System.out.print("Enter Chemistry Marks: ");
            chemistryMarks = input.nextInt();

            System.out.print("Enter Physics Marks: ");
            physicsMarks = input.nextInt();

            System.out.print("Enter Mathematics Marks: ");
            mathematicsMarks = input.nextInt();

            studentMarks[i][0] = studentID;
            studentMarks[i][1] = chemistryMarks;
            studentMarks[i][2] = physicsMarks;
            studentMarks[i][3] = mathematicsMarks;
        }

        // Display student marks
        System.out.println("\nStudent Marks");
        System.out.printf("%-10s %-12s %-10s %-12s%n",
                "ID", "Chemistry", "Physics", "Maths");

        for (int i = 0; i < studentCount; i++) {
            System.out.printf("%-10d %-12d %-10d %-12d%n",
                    studentMarks[i][0],
                    studentMarks[i][1],
                    studentMarks[i][2],
                    studentMarks[i][3]);
        }

        while (loop) {

            System.out.println("\n1. Average marks of all students");
            System.out.println("2. Average marks of each subject");
            System.out.println("3. Total marks of a student");
            System.out.println("4. Display Grades");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            userChoice = input.nextInt();

            switch (userChoice) {

                case 1:

                    subjectsTotal = 0;

                    for (int i = 0; i < studentCount; i++) {
                        for (int j = 1; j < 4; j++) {
                            subjectsTotal += studentMarks[i][j];
                        }
                    }

                    averageMarks = (float) subjectsTotal / (studentCount * 3);

                    System.out.printf("Average Marks = %.2f%n", averageMarks);
                    break;

                case 2:

                    chemistryTotal = 0;
                    physicsTotal = 0;
                    mathematicsTotal = 0;

                    for (int i = 0; i < studentCount; i++) {

                        chemistryTotal += studentMarks[i][1];
                        physicsTotal += studentMarks[i][2];
                        mathematicsTotal += studentMarks[i][3];
                    }

                    chemistryAverage = (float) chemistryTotal / studentCount;
                    physicsAverage = (float) physicsTotal / studentCount;
                    mathematicsAverage = (float) mathematicsTotal / studentCount;

                    System.out.printf("Chemistry Average : %.2f%n", chemistryAverage);
                    System.out.printf("Physics Average   : %.2f%n", physicsAverage);
                    System.out.printf("Maths Average     : %.2f%n", mathematicsAverage);

                    break;

                case 3:

                    threeSubject = 0;
                    boolean found = false;

                    System.out.print("Enter Student ID: ");
                    studentID = input.nextInt();

                    for (int i = 0; i < studentCount; i++) {

                        if (studentMarks[i][0] == studentID) {

                            found = true;

                            for (int j = 1; j < 4; j++) {
                                threeSubject += studentMarks[i][j];
                            }

                            System.out.println("Total Marks = " + threeSubject);
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student ID not found.");
                    }

                    break;

                case 4:

                    // Calculate grades
                    for (int i = 0; i < studentCount; i++) {

                        for (int j = 1; j < 4; j++) {

                            if (studentMarks[i][j] >= 90)
                                score = 'A';
                            else if (studentMarks[i][j] >= 80)
                                score = 'B';
                            else if (studentMarks[i][j] >= 70)
                                score = 'C';
                            else if (studentMarks[i][j] >= 60)
                                score = 'D';
                            else
                                score = 'F';

                            studentGrade[i][j] = score;
                        }
                    }

                    System.out.println("\nStudent Grades");
                    System.out.printf("%-10s %-12s %-10s %-12s%n",
                            "ID", "Chemistry", "Physics", "Maths");

                    for (int i = 0; i < studentCount; i++) {

                        System.out.printf("%-10d %-12c %-10c %-12c%n",
                                studentMarks[i][0],
                                studentGrade[i][1],
                                studentGrade[i][2],
                                studentGrade[i][3]);
                    }

                    break;

                case 5:

                    loop = false;
                    System.out.println("Exiting...");
                    break;

                default:

                    System.out.println("Invalid choice!");
            }
        }

        input.close();
    }
}