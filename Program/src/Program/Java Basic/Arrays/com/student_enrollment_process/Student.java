package com.student_enrollment_process;

public record Student(String name, EducationInstitute institute)
{
    public void viewCoursesAndFess()
    {
        Course []courses = institute().courses();
        System.out.println("Courses and Fees : ");
        for(Course course : courses)
        {
            System.out.println(course.id()+" : "+course.name()+" : "+course.fee());
        }
    }
    public void viewOffers()
    {
        Offer []offers = institute.offers();
        System.out.println("Available Offers : ");
        for(Offer offer : offers){
            System.out.println(offer.offerText());
        }
    }
    public void enrollIncourse(int courseId)
    {
        institute.enrollStudentInCourse(courseId,name);
    }

}
