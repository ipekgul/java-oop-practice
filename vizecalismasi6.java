
import java.util.ArrayList;

public class Course {
    private String code;

    public Course(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}

public class University {

    ArrayList<Course>courses;

    public University(){
    this.courses = new ArrayList<>();
    }

    void addCourse(Course c) {
        courses.add(c);
    }
    void printCourses(){
        for(int i=0;i<courses.size();i++) {
            System.out.println(courses.get(i).getCode);
        }
    }

    public booelan findCourse(String code){
        for(int i=0;i<course.size();i++) {
            if(course.getsize(i).getCode.equalsIgnoreCase(code)){
                return true;
            }
          
        }
        return false;
    }


}