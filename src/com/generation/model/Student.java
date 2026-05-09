package com.generation.model;

import com.generation.service.CourseService;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Student
    extends Person
    implements Evaluation
{
    private double average;

    private final List<Course> courses = new ArrayList<>();

    private final Map<String, Course> approvedCourses = new HashMap<>();

    // Create a separate HashMap to store the model and credit
    // <courseId, credits>
    private final Map<String, Double> courseGrade = new HashMap<>();

    public Student( String id, String name, String email, Date birthDate )
    {
        super( id, name, email, birthDate );
    }

    public void enrollToCourse( Course course )
    {
        //TODO (DONE) implement this method
        if (!courses.contains(course))
        {
            courses.add(course);
            registerApprovedCourse(course);

        }
    }

    public void registerApprovedCourse( Course course )
    {
        approvedCourses.put( course.getCode(), course );
    }

    public boolean isCourseApproved(String courseCode)
    {
        //TODO (DONE) implement this method
        // Returns true if the courseCode exists in the HasMap
        return approvedCourses.containsKey(courseCode);

    }

    /*
        Refactor the above method public boolean isCourseApproved(String courseCode){} to
        return either course detail (if courseCode exist in courseService) or return an error message
        (if not), instead of a boolean.

        public String isCourseApproved(String courseCode)
        {
            if (approvedCourses.containsKey(courseCode))
            {
                Course course = approvedCourses.get(courseCode);
                return String.format("Course Approved: Code = %s, Name = %s", course.getCode(), course.getName());
            }
            return "Invalid course code";
            }
         }
    */

    // CHALLENGE IMPLEMENTATION: Read README.md to find instructions on how to solve. 
    public String setGrade(String courseId, double score){

        if(approvedCourses.containsKey(courseId)){

            if(!courseGrade.containsKey(courseId)){
                courseGrade.put(courseId, score);
                return String.format("Score for course ID %s is recorded successfully", courseId);
            }else{
                return String.format("Duplicate entry. Cannot enter Score for course ID %s is already recorded", courseId);
            }

        }
        return String.format("Student did not take the course ID %s.", courseId);
    }

    public List<Course> findPassedCourses()
    {
        //TODO (DONE) implement this method
        List<Course> passedCourses = new ArrayList<>();

        courseGrade.forEach((courseId, score) -> {

            if(approvedCourses.containsKey(courseId)){
                Course course = approvedCourses.get(courseId);

                if(score > (double) course.getCredits()/2){
                    passedCourses.add(course);
                }
            }

        });

        return passedCourses;

    }

    public boolean isAttendingCourse( String courseCode )
    {
        //TODO (DONE) implement this method
        // use approvedCOurses (key, value)
        return approvedCourses.containsKey(courseCode);
    }

    @Override
    public double getAverage()
    {
        return average;
    }

    @Override
    public List<Course> getApprovedCourses()
    {
        //TODO (DONE) implement this method
        //return courses that the student is taking
        //return true/false if approvedCourses contains the parameter of the CourseCode passed to the method
        List<Course> listCourses = new ArrayList<>();

        if(!approvedCourses.isEmpty()){
            approvedCourses.forEach((courseId, course) ->{
                listCourses.add(course);
            });
        }
        return listCourses;
    }

    @Override
    public String toString()
    {
        return "Student {" + super.toString() + "}";
    }
}
