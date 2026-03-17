// --- IMPORTS
    // --- java.util.*;
import java.util.ArrayList;
import java.util.Scanner;

// --- STUDENT CLASS (SUBCLASS OF  PERSON)
public class Student extends Person {
    private ArrayList<Module> MODULES;

    public Student(String fullNames, String id, ArrayList<Module> MODULES) {
        super(fullNames, id);
        this.MODULES = MODULES;
    }

// --- CAPTURE MODULES AND MARKS
    Scanner input = new Scanner(System.in); 
    
    public void addModule(int numOfModules) {    

        int moduleCount = 0;
        if (this.MODULES == null || moduleCount == 0) {
            this.MODULES = new ArrayList<>();
           
        }

        while (true) {
            System.out.print("\nModule name: ");
            String moduleName = input.nextLine();
            System.out.print("\nMarks obtained (%): ");
            int mark = input.nextInt();

            this.MODULES.add(new Module(moduleName, mark));
            moduleCount++;

            if (moduleCount == numOfModules) {
                break;
            }       
        }        
    }

    public ArrayList<Module> getModules() {
        return this.MODULES;
    }

// --- DISPLAY STUDENT DETAILS
    @Override
    public void displayDetails() {
        super.displayDetails();

        int totalMarks = 0;     
        if (this.MODULES == null) {
            this.MODULES = new ArrayList<>();
            System.out.println("NO MODULES FOUND!\n\n");
            return;
        }

        System.out.println("LIST OF MODULES & GRADING:");
        for (Module m : this.MODULES) {
            System.out.println(m.getMark() + "%  -  " + m.getModule());
            totalMarks += m.getMark();
        };

        System.out.println("AVERAGE MARK: " + totalMarks / MODULES.size()  + "%\n\n");
    }

}