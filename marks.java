import java.util.Scanner;
//import java.util.Arrays;

public class marks{
  public static void main(String[] args){
    int studentCount,chemistyMarks,mathemathicsMarks,physicsMarks,studentID,subjectsTotal=0,chemistyTotal=0,mathemathicsTotal=0,physicsTotal=0,threeSubject=0,userChoice=0;
    float averageMarks=0,chemistyAverage=0,mathemathicsAvarage=0,physicsAvarage=0;
    int[][] studentMarks;
    boolean loop = true;

    Scanner input = new Scanner(System.in);

    System.out.print("How many studens in the class: ");
    studentCount = input.nextInt();
    studentMarks = new int[studentCount][4];

    for(int i=0; i<studentCount; i++){
        System.out.print("Enter student ID: ");
        studentID = input.nextInt();

        System.out.print("Enter Chemistry Marks: ");
        chemistyMarks = input.nextInt();

        System.out.print("Enter physics Marks: ");
        physicsMarks = input.nextInt();

        System.out.print("Enter Mathemathics Marks: ");
        mathemathicsMarks = input.nextInt(); 
        
        System.out.println();
      
        //assign a subjech in to the 2d array
          studentMarks[i][0] = studentID;
          studentMarks[i][1] = chemistyMarks;
          studentMarks[i][2] = physicsMarks;
          studentMarks[i][3] = mathemathicsMarks;
    }

    //ptint the title 
    System.out.printf("%-10s %-12s %-10s %-12s%n","ID", "Chemistry", "Physics", "Maths");

    //print the values
    for (int i = 0; i < studentCount; i++) {
      System.out.printf("%-10d %-12d %-10d %-12d%n",studentMarks[i][0],studentMarks[i][1],studentMarks[i][2],studentMarks[i][3]);
    }
        



    while(loop){
      System.out.print("\n1:Average mark a student \n2:Average mark each subject \n3:Total Mark of a student for all 3 subjects \n4:Exit ");
      System.out.print("\nEnter Your choice(1/2/3/4): ");
      userChoice = input.nextInt();
      
      switch(userChoice){
        case 1:    //get the avarage mark of the student 
          for(int i=0; i<studentCount; i++){
            for(int j=1; j<4; j++){
              subjectsTotal += studentMarks[i][j];
            }
          }
          averageMarks = (float)subjectsTotal/(studentCount * 3);
          
          System.out.println();
          System.out.println("Average marks of the Student: " + String.format("%.2f", averageMarks));
          continue;
        
        case 2:    //find a average marks of the each subject
          for(int i=0;i<studentCount; i++){
            for(int j=1; j<4; j++){
              if(j==1){
                chemistyTotal += studentMarks[i][j];
              }else if(j==2){
                physicsTotal += studentMarks[i][j];
              }else{
                mathemathicsTotal += studentMarks[i][j];
              }
            }
          }

          chemistyAverage = (float)chemistyTotal/studentCount;
          physicsAvarage = (float)physicsTotal/studentCount;
          mathemathicsAvarage = (float)mathemathicsTotal/studentCount;
          
          System.out.println();
          System.out.println("Chemistry average: " + String.format("%.2f", chemistyAverage));
          System.out.println("Physics average: " + String.format("%.2f", physicsAvarage));
          System.out.println("Mathematics average: " + String.format("%.2f", mathemathicsAvarage));
          continue;

        case 3: //find a total marks 
          System.out.print("Enter student id: ");
          studentID = input.nextInt();
          for(int i=0;i<studentCount; i++){
              if(studentMarks[i][0] == studentID){
                for(int j=1; j<4; j++){
                  threeSubject += studentMarks[i][j];
                }
              }
            }
          System.out.println("\nTatal of the student: ID " + studentID + " -> "+ threeSubject);
          continue;

        case 4: //exite the programe
          loop = false;
          System.out.print("Exiting...");
          break;
        
        default:
          System.out.println("Invalid choice!\n");
      }
    }


    input.close(); 
  }
}