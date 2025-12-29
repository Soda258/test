package school.service;

public class GradeBook{
    private List<Student> students = new ArrayList<>();
    private List<Teacher> teachers = new ArrayList<>();
    private List<Grade> grades = new ArrayList<>();

    public void addStudent(Student student){students.add(student);}
    public void addTeacher(Teacher teacher){teachers.add(teacher);}
    public void addGrade(Grade grade){grades.add(grade);}

    public Student getStudent(int id){
        for(Student s : students){
            if(s.getId()==id){return s;}
        }
    }
}