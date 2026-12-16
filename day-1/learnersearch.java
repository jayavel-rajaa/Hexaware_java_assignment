// Learner Search
class learnersearch {
    public static void main(String[] args) {
        String[] students = {
            "arun", "banu", "john", "reka"
        };
        String searchName = "Jayavel";
        boolean found = false;
            for (int i = 0; i < students.length; i++) {
            if (students[i].equalsIgnoreCase(searchName)) {
            System.out.println("Learner Found!");
                System.out.println("Name: " + students[i]);
                System.out.println("Position: " + i);
                found = true;
                break;
           } }
        if (!found) {
            System.out.println("Learner Not Found!");
        }
    } }

