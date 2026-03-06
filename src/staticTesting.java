class Student{
    static String college = "IIT";
    String name;

    String getCollege(){
        return college;
    }
}

public class staticTesting {
    public static void main(String[] args){
        Student s1 = new Student();
        Student s2 = new Student();

        s1.college = "NIT";

        System.out.println("Student1 " + s1.getCollege());
        System.out.println("Student2 " + s2.getCollege());
    }
}
