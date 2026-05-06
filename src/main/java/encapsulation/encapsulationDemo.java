package encapsulation;

public class encapsulationDemo {
    private int ssn;
    private String empName;
    private int empAge;

    //getter and setter methods
    public int getEmpssn(){
        return ssn;
    }
    public String getEmpName(){
        return empName;
    }
    public int getempAge(){
        return empAge;
    }
    public void setEmpAge(int newValue1){
        empAge=newValue1;
    }
    public void setEmpName(String newValue2){
        empName=newValue2;
    }
    public void setEmpSSN(int newValue3){
        ssn=newValue3;
    }
}
