package encapsulation;

public class studentMain {
    public static void main(String[] args) {
        student std=new student();
        std.setName("Maria");
        std.setRollNo(12);
        System.out.println("Student name : "+std.getName());
        System.out.println("Studnet roll number : "+std.getRollNo());
    }
}
