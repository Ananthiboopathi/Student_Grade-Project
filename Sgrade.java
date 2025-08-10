import java.util.Scanner;

public class Sgrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int subjects;
        int total = 0;

        System.out.print(" Enter number of subjects: ");
        subjects = sc.nextInt();

        int marks[] = new int[subjects];

        for (int i = 0; i < subjects; i++)
        {
            System.out.print("Enter marks for Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            total += marks[i];
        }

        double average = total / (double) subjects;
        String grade;

        if (average >= 90)
        {
            grade = "A";
        }
        else if (average >= 80)
        {
            grade = "B";
        } else if (average >= 70)
        {
            grade = "C";
        }
        else if (average >= 60)
        {
            grade = "D";
        } else if (average>=50)
        {
            grade = "e";
        }
        else
        {
            grade = "f";
        }


        System.out.println("\n Result Summary:");
        System.out.println("Total Marks = " + total);
        System.out.println("Average Percentage = " + average + "%");
        System.out.println("Grade = " + grade);

      
    }
}



// import java.util.Scanner;

// public class Sgrade 
// {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner (System.in);
//         int Subjects;
//         int Total = 0;
//         System.out.println("Enter number of Subjects");
//         Subjects = sc.nextInt();
//         int[] marks= new  int[Subjects];    //array declaration

//         for (int a =0; a < Subjects; a++){
//             System.out.println("Enter marks for subjects " + (a + 1) + ":");
//             marks [a] = sc.nextInt();
//             Total += marks[a];
//         }

//         double Average = Total /(double) Subjects;
//         String grade;

//         if (Average >= 90) {
//             Grade = "A";
//         }
//         else if (Average >= 80){
//             Grade = "B";
//         }
//         else if (Average >= 70){
//             Grade = "c";
//         }
//         else if (Average >= 60){
//             Grade = "D";
//         }
//         else if (Average >= 50){
//             Grade ="E";
//         }
//         else {
//             System.out.println("Invalid");
//         }

//         System.out.println("Result Summary:");
//         System.out.println("Total marks = " + Total);
//         System.out.println("Average percentage = " + Average + "%");
//         System.out.println("Grade = " + Grade);
        
        



//     }
// }



