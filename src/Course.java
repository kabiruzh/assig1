public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;
    public Course(String newCourseName, String newInstructor, int size) {
        courseName = newCourseName;
        instructor = newInstructor;
        students = new Student[size];
    }
    public String getCourseName(){
        return courseName;
    }
    public String getInstructor(){
        return instructor;
    }
    //на место index добавляем студента
    public void addStudent(Student s, int index){
        if (s==null) {
            System.out.println("Error:student is null");
        } else if (index < 0 || index >= students.length) {
            System.out.println("Error:wrong index " + index);
        } else {
            students[index] = s;
        }
    }
    public double courseAverageGPA(){
        double sum = 0;
        int count = 0;
        for (int i=0;i<students.length; i++){
            if (students[i] != null) {
                sum = sum + students[i].getGpa();
                count++;
            }
        }
        if (count==0) {
            return 0;
        }
        return sum/count;
    }
    //студент с макс кредитом
    public Student highestCreditStudent(){
        Student best=null;
        for (int i=0;i<students.length; i++) {
            if (students[i] != null) {
                if (best == null || students[i].getCredits() > best.getCredits()) {
                    best = students[i];
                }
            }
        }
        return best;
    }
    public String toString(){
        int count = 0;
        for (int i=0; i<students.length; i++){
            if (students[i]!=null) {
                count++;
            }
        }
        return "Course: " + courseName + ", Instructor: " + instructor
                + ", Students: " + count + "/" + students.length;
    }
}
