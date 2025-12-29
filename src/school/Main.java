package school;

import school.model.*;
import school.utils.*;
import java.util.ArrayList;
import java.util.List;

public class Main{
    public static void main(String[] args){
        System.out.println("1. Base Classes\n");
        Student student1 = new Student(1,"ivan  petrOV", "10A");
        Student student2 = new Student(2,"masHA SMIrn","11B");
        
        System.out.println("Students:");
        System.out.println(student1);
        System.out.println(student2);

        Grade grade1 = new Grade(1,1, "Math", 5, "2025-10-10");
        Grade grade2 = new Grade(2,2, "Math", 45, "2025-10-10");

        System.out.println("Do: " + student1.getFullName());
        student1.setFullName("IVAN  pivas");
        System.out.println("Posle: " + student1.getFullName());

        System.out.println(NameUtils.formatFullName(student2.getFullName()));
        System.out.println(NameUtils.getShortName(student2.getFullName()));
        
        System.out.println(GradeUtils.getGradeDescription(grade1.getValue()));
        System.out.println(GradeUtils.isValidGradeValue(grade2.getValue()));
        /*List<Person> people = new ArrayList<>();
        people.add(student1);
        people.add(student2);
        for(Person person : people){
            System.out.println(person);
        }*/
    }
}