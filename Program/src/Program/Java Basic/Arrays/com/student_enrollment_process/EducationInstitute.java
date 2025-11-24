package com.student_enrollment_process;

public record EducationInstitute(Course []courses , Offer []offers)
{
    public void enrollStudentInCourse(int courseId, String studentName)
    {
        boolean isFound = true;

            for(Course cou : courses)
            {
                if(courseId == cou.id())
                {
                    System.out.println(studentName + " enrolled in : " + cou.id() + " course name : " + cou.name() + " Price : " + cou.fee());
                    isFound = false;
                }
            }
            if(isFound)
            {
                System.out.println("Sorry id is not found");
            }

    }
}
