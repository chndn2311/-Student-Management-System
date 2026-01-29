public class Main {
    public static void main(String[] args) {

        StudentManager manager = new StudentManager();

        manager.addStudent(new Student(101, "Amit", 85));
        manager.addStudent(new Student(102, "Riya", 92));
        manager.addStudent(new Student(103, "Raj", 76));
        manager.addStudent(new Student(101, "Amit", 85)); // duplicate

        System.out.println("Before Removing Duplicates:");
        manager.printAllStudents();

        manager.removeDuplicates();

        System.out.println("\nAfter Removing Duplicates:");
        manager.printAllStudents();

        manager.sortByMarks();

        System.out.println("\nAfter Sorting by Marks:");
        manager.printAllStudents();

        System.out.println("\nSearching Student ID 102:");
        System.out.println(manager.findStudent(102));

        manager.printReport();
    }
}
