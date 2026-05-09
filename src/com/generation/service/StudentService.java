package com.generation.service;

import com.generation.model.Course;
import com.generation.model.Student;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentService
{
    private final Map<String, Student> students = new HashMap<>();

    public StudentService(){
        subscribeStudent(new Student("001", "John", "johndoe@gmail.com", new Date("01/01/2000")));
        subscribeStudent(new Student("002", "Sally", "sallylim@gmail.com", new Date("01/01/2005")));
        subscribeStudent(new Student("003", "Jane", "janesmith@yahoo.com", new Date("01/01/2006")));
    }

    public void subscribeStudent( Student student )
    {
        students.put( student.getId(), student );
    }

    public Student findStudent( String studentId )
    {
        if ( students.containsKey( studentId ) )
        {
            return students.get( studentId );
        }
        return null;
    }

    public boolean isSubscribed( String studentId )
    {
        //TODO implement this method
        // Returns true if the studentId exists in the students HasMap
        // Returns false if the student is not subscribed
        return students.containsKey(studentId);

    }

    public void showSummary()
    {
        //TODO (DONE) implement
        //1. Show student information
        //2. Along with the Course(s) that each student is taking

        System.out.println("===== STUDENTS INFORMATION =====");
        students.forEach((studentId, student) -> {

            System.out.println(student);

            List<Course> studentCourses = student.getApprovedCourses();

            if(studentCourses.size() > 0) {
                System.out.printf("Course(s) taken by studentId: %s%n", studentId);
                for (Course course : studentCourses){
                    System.out.println(course);
                }
                System.out.printf("%n");
            }
            else {
                System.out.printf("No courses taken by studentId: %s%n%n", studentId);
            }

        });


    }

    public void enrollToCourse( String studentId, Course course )
    {
        if ( students.containsKey( studentId ) )
        {
            students.get( studentId ).enrollToCourse( course );
        }
    }

    public void showPassedCourses(Student student){


        List<Course> passedCourses = student.findPassedCourses();

        if (passedCourses.size() > 0){
            System.out.println("Courses that the student passed");
            passedCourses.forEach(course -> {
                System.out.println(course);
            });

        }else {
            System.out.println("The student did not pass any course(S).");
        }

    }

}

/*
    1. 001 passed INTRO-CS-1: 5
    2. 001 passed INTRO-CS-2: 5
    3. 001 failed INTRO-CS-3: 4

    1. 002 passed INTRO-CS-1: 1
    2. 002 passed INTRO-CS-2: 2
    3. 002 failed INTRO-CS-3: 3

    1. 003 did not take any course at all

 */