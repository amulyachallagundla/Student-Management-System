import java.util.ArrayList;
import java.util.List;

public class StudentRepository {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student){
        students.add(student);
    }
    public List<Student>getAllStudent(){
        return students;
    }
    public Student searchStudentById(int id){
        for(Student s : students){
            if(s.getId() == id){
                return s;
            }
        }
        return null;
    }
    public boolean updateStudent(Student updatedStudent){
        for(int i=0; i<students.size(); i++){
            if(students.get(i).getId() == updatedStudent.getId()){
                students.set(i, updatedStudent);
                return true;
            }
        }
        return false;
    }
    public boolean deleteStudent(int id){
        for (int i=0; i<students.size();i++){
            if(students.get(i).getId() == id){
                students.remove(i);
                return true;
            }
        }
        return false;
    }
}
