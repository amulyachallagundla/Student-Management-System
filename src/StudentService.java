public class StudentService {
    private StudentRepository sr = new StudentRepository();

    public void addStudent(String name, int id, int age, String grade) {
        Student student = new Student(name,id,age, grade);
        sr.addStudent(student);
        System.out.println("Student added successfully");
    }
        public void viewStudents() {
            if(sr.getAllStudent().isEmpty()) {
                System.out.println("No students found!");
            } else {
                for (Student s : sr.getAllStudent()) {
                    System.out.println(s);
                }
            }
        }
        public void updateStudent(int id, String name, int age, String grade) {
        Student s = sr.searchStudentById(id);
        if (s != null) {
            s.setName(name);
            s.setAge(age);
            s.setGrade(grade);
            System.out.println("Student Updated Successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }
    public void deleteStudent(int id) {
        boolean deleted = sr.deleteStudent(id);
        if (deleted) {
            System.out.println("Student Deleted Successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }
}

    

