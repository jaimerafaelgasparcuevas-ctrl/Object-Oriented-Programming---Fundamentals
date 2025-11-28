public class Main {
    public static void main(String[] args) {

        // 1) Crear algunos estudiantes usando tus constructores
        Student s1 = new Student("Rafa", "Gaspar", 1001, 95, 1);
        Student s2 = new Student("Daniel", "Díaz", 1002, 72, 1);
        Student s3 = new Student("Kate", "Gómez", 1003, 58, 1);
        Student s4 = new Student("Santiago", "López"); // usa el constructor corto

        // 2) Probar métodos de Student
        System.out.println("=== Testing Student methods ===");
        s1.printFullName();
        System.out.println("s1 approved? " + s1.isApproved());
        System.out.println("s3 approved? " + s3.isApproved());

        System.out.println("s1 year before: " + s1.year);
        s1.changeYearIfApproved();
        System.out.println("s1 year after: " + s1.year);
        System.out.println();

        // 3) Crear un curso
        Course pro = new Course("Programacion", "Prof. Antonio", 1);

        // 4) Inscribir estudiantes uno por uno
        pro.enroll(s1);
        pro.enroll(s2);
        pro.enroll(s3);

        // 5) Inscribir varios estudiantes con el método sobrecargado
        Student[] extraStudents = { s4 };
        pro.enroll(extraStudents);

        // 6) Probar countStudents y bestGrade
        System.out.println("=== Testing Course methods ===");
        System.out.println("Course name: " + pro.courseName);
        System.out.println("Professor: " + pro.professorName);
        System.out.println("Year: " + pro.year);

        System.out.println("Total students: " + pro.countStudents());
        System.out.println("Best grade in course: " + pro.bestGrade());

        // 7) Probar unEnroll
        System.out.println("\nUnenrolling student: " + s3.firstName);
        pro.unEnroll(s3);
        System.out.println("Total students after unenroll: " + pro.countStudents());
    }
}
