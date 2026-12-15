public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String newName, String newId, String newMajor) {
        name = newName;
        id = newId;
        major = newMajor;
        gpa = 0.0;
        credits = 0;
    }
    //геттеры
    public String getName() {
        return name;
    }
    public String getId(){
        return id;
    }
    public String getMajor(){
        return major;
    }
    public double getGpa(){
        return gpa;
    }
    public int getCredits(){
        return credits;
    }
    //сеттеры
    public void setName(String newName){
        name=newName;
    }
    public void setId(String newId){
        id=newId;
    }
    public void setMajor(String newMajor){
        major=newMajor;
    }
    public void setGpa(double newGpa){
        if (newGpa>=0.0 && newGpa<=4.0){
            gpa=newGpa;
        }
        else{
            System.out.println("ERROR");
        }
    }
    public void setCredits(int newCredits){
        if (newCredits>=0){
            credits=newCredits;
        }
        else{
            System.out.println("ERROR");
        }
    }
    //добавление кредитов
    public void addCredits(int c){
        if (c>0){
            credits=credits+c;
        }
        else{
            System.out.println("ERROR");
        }
    }
    //обнов гпа
    public void updateGPA(double newGPA){
        setGpa(newGPA);
    }
    public boolean isHonors(){
        return gpa>=3.5;
    }
    public String toString(){
        return "Student:"+name+", ID:"+id+", Major:"+major+", GPA:"+gpa+", Credits:"+credits;
    }
}
