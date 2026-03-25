package BinarySearchTree;

public class Student implements Comparable<Student> {
    private int id;
    private String name;
    private float gpa;

    //Constructor
    public Student(){}

    public Student(int id, String name, float gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }
    public String getRank(){
        if(gpa>-1 && gpa<5.0) return " Fail";
        if(gpa>=5.0 && gpa<6.5) return " Medium";
        if(gpa>=6.5 && gpa<7.5) return " Good";
        if(gpa>=7.5 && gpa<9.0) return " Very Good";
        if(gpa>=9.0 && gpa<=10.0) return " Excellent";
        else return "Poor";
    }
    public float getGpa() {
        return gpa;
    }
    public String getName() {
        return name;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setGpa(float gpa) {
        this.gpa = gpa;
    }
    public void setName(String name) {
        this.name = name;
    }
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
//                ", age=" + age +
                ", gpa=" + gpa +
                ", Rank=" + getRank() +
                '}';
    }

    @Override
    public int compareTo(Student o) {
        return Integer.compare(this.id, o.id);
    }
}
