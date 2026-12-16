
// Duplicate Enrollment Finding
class Main {
    public static void main(String[] args) {
        String[] students = {
            "madan", "jany", "taman", "haris", "jany"
        };
        boolean found = false;
        System.out.println("Duplicate Enrollments:");
        for (int i = 0; i < students.length; i++) {
            for (int j = i + 1; j < students.length; j++) {
                if (students[i].equalsIgnoreCase(students[j])) {
                    System.out.println(students[i]);
                    found = true;
                    break;
                }
            }
        }
        if (!found) {
            System.out.println("No Duplicates Found!");
        }
    }
}
