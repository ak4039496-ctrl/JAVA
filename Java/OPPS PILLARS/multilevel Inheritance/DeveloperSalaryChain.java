public class DeveloperSalaryChain {
    static class Employee { int salary() { return 30000; } }
    static class Developer extends Employee { int salary() { return super.salary() + 20000; } }
    static class SeniorDeveloper extends Developer { int salary() { return super.salary() + 30000; } }

    public static void main(String[] args) {
        System.out.println(new Employee().salary());           // 30000
        System.out.println(new Developer().salary());          // 50000
        System.out.println(new SeniorDeveloper().salary());    // 80000
    }
}
