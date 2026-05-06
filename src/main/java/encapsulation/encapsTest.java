package encapsulation;

public class encapsTest {
    public static void main(String[] args) {
        encapsulationDemo obj=new encapsulationDemo();
        obj.setEmpName("Maria");
        obj.setEmpAge(32);
        obj.setEmpSSN(32145);
        System.out.println("Employee name : "+obj.getEmpName());
        System.out.println("Emplyee age : "+obj.getempAge());
        System.out.println("Employee ssn :"+obj.getEmpssn());
    }
}
