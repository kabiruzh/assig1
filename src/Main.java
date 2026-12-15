public class Main {
    //находим студента с высоким гпа
    public static Student topStudent(Student[] kam){
        Student top=kam[0];
        for (int i=1;i<kam.length;i++){
            if(kam[i].getGpa()>top.getGpa()){
                top=kam[i];
            }
        }
        return top;
    }
    //сколько студентов 3,5 и больше
    public static int countHonors(Student[] kam){
        int count=0;
        for (int i=0;i<kam.length;i++){
            if(kam[i].isHonors()){
                count=count+1;
            }
        }
        return count;
    }
    //количество кредитов всех студентов
    public static int allCredits(Student[] kam) {
        int all = 0;
        for (int i = 0; i < kam.length; i++) {
            all = all + kam[i].getCredits();
        }
        return all;
    }
    public static void main(String[] args){
        Student s1=new Student("Aruzhan","A001","Data Analytics");
        Student s2=new Student("Taimas","A002","Computer Science");
        Student s3=new Student("Zhalgas","A003","Software Engineering");
        Student s4=new Student("Aidyn","A004","Information System");
        Student s5=new Student("Dilnaz","A005","Data Analytics");
        s1.updateGPA(3.8);
        s1.addCredits(60);
        s2.updateGPA(3.2);
        s2.addCredits(45);
        s3.updateGPA(3.6);
        s3.addCredits(75);
        s4.updateGPA(2.9);
        s4.addCredits(30);
        s5.updateGPA(3.9);
        s5.addCredits(66);

        System.out.println("=== Students ===");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);

        Course course = new Course("Java Programming", "Dr. Ivanov", 5);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s4, 3);
        course.addStudent(s5, 4);
        course.addStudent(s1, 10);

        System.out.println();
        System.out.println("=== Course ===");
        System.out.println(course);
        System.out.println("Highest credits: " + course.highestCreditStudent());
        System.out.printf("Average GPA: %.2f\n", course.courseAverageGPA());

        Student[] students = new Student[5];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;
        students[3] = s4;
        students[4] = s5;

        System.out.println();
        System.out.println("=== Array Processing ===");
        System.out.println("Top student: " + topStudent(students));
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + allCredits(students));
    }
}


