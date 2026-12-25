public class OverridingToString {
    static class Student {
        String name = "Ravi";
        int age = 20;

        @Override
        public String toString() { // overrides Object.toString()
            return "Student[" + name + ", " + age + "]";
        }
    }

    public static void main(String[] args) {
        Student s = new Student();
        System.out.println(s); // calls toString() automatically
    }
}
