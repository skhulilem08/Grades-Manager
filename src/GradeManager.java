// -- IMPORTS
    // --- java.utils.*;
import java.util.ArrayList;
import java.util.Scanner;

public class GradeManager {

    static ArrayList<Student> students = new ArrayList<>(); 
        

// --- ADD STUDENTS TO THE SYSTEM
    public void addStudent() {
        boolean moreStudents = true;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of students you want to add to the system, or press ENTER to skip");
        String numOfStudents = input.nextLine();

        int num = 0;
        int studentCount = 0;
        if (numOfStudents != "") {
            num += Integer.parseInt(numOfStudents);
            
        }

        System.out.println("ENTER STUDENT DATA.");

        while (moreStudents) {
            System.out.print("\nStudent Name: ");
            String fullNames = input.nextLine();
            System.out.print("\nStudent Number: ");
            String id = input.nextLine();
            
            Student student = new Student(fullNames, id, null);// ensure student is null safe
            students.add(student);
            
            if (num > 0) {
                studentCount++;
                if (studentCount == num) {
                    moreStudents = false;
                }
            } else {
                System.out.print("Are there any more students? (YES / NO): ");
                String anyMore = input.nextLine().toLowerCase().trim();
                System.out.println();
                if (anyMore == "no" || anyMore.equals("no")) {
                    moreStudents = false;
                }
            }
        }
    }


// ---  SEARCH STUDENT BY ID/STUDENT NUMBER
    public Student searchStudentById(String id) {
        Student mappedStudent = null;

        for (Student s : students) {
            if (id == s.getId() || id.equals(s.getId())) {
                mappedStudent = s;
                break;
            }
        }
        return mappedStudent;
    }

// --- ADD STUDENT's MODULES
    public void addModuleToStudent(String id) {
        Scanner input = new Scanner(System.in);

        System.out.println("To capture all modules for "
            + searchStudentById(id).getFullNames() + ", please enter the number of modules registered.");
        System.out.print("Number of modules: ");
        int numOfModules = input.nextInt();
        System.out.println();

        searchStudentById(id).addModule(numOfModules);
    }

// --- DISPLAY ALL STUDENTS
    public void displayAllStudents() {
        for (Student s : students) {
            s.displayDetails();
        }
    }

// -- FIND TOP STUDENT
    public void displayTopStudent() {
        Student topStudent =  students.get(0);
        int topMark = 0;
        
        for (Student s : students) {
            int totalModules = s.getModules().size();
            int totalMarks = 0;
            int avarageMark = 0;

            for (Module m : s.getModules()){
                totalMarks += m.getMark();
            }
            
            avarageMark = totalMarks / totalModules;
            if (avarageMark > topMark) {
                topMark = avarageMark;
                topStudent = s;
            }
        }

        System.out.println("TOP STUDENT:");
        topStudent.displayDetails();
    }
}