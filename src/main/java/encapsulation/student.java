package encapsulation;

public class student {
    private int rollNo; //class variable
    private String Name;

    public int getRollNo() {
        return rollNo;
    }
    public String getName(){
        return Name;
    }
    public void setRollNo(int rollNo){
        this.rollNo=rollNo; //shows its pointing to rollnumber instance variable of the class

    }
    public void setName(String newValue2){
        Name=newValue2;
    }
}
