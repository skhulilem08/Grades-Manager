public class Module {
    private String moduleName;
    private int mark;

    public Module(String moduleName, int mark) {
        this.moduleName = moduleName;
        this.mark = mark;
    }

    public String getModule() {
        return this.moduleName;
    }

    public int getMark() {
        return this.mark;
    }

    public void setModule(String moduleName, int mark) {
        this.moduleName = moduleName;
        this.mark = mark;
    }

    
// --- DISPLAY A SUBJECT* DETIALS i.e not for subjects*
    public void displayModule() {
        System.out.println("MODULE: " + getModule() + "\nMARK: " + getMark());
    }
}