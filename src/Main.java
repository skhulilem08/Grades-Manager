import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       
        Scanner input = new Scanner(System.in);
        GradeManager manageData = new GradeManager();


        while (true) {
            System.out.println("""
                MENU OPTIONS
                --------------------------
                1. Add Student
                2. Add Module(s) & Marks
                3. Display All Students
                4. Show Top Student
                5. Exit
            """);

            String userInput = input.nextLine().trim();
            if (userInput.equals("1")) {
                manageData.addStudent();

            } else if (userInput.equals("2")) {
                System.out.print("Student Number?: ");
                String id = input.nextLine().trim();
                System.out.println();
                manageData.addModuleToStudent(id);

            } else if (userInput.equals("3")) {
                manageData.displayAllStudents();

            } else if (userInput.equals("4")) {
                manageData.displayTopStudent();

            } else if (userInput.equals("5")) {
                System.out.println("PROGRAM ENDED");
                break;

            } else {
                System.out.println("INVALID OPTION. PLEASE TRY AGAIN!");
                continue;
            }

            System.out.println("\n\n");
        }
    }
}