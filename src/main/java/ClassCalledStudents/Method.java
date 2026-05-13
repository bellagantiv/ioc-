package ClassCalledStudents;

public class Method extends Variable {



    public  Method(String name, int rollnumber, float marks){
        this.name = name;
        this.rollnumber = rollnumber;
        this.marks = marks;
    }
    public Method(){

    }
    public void print(){
        System.out.println(marks+name+rollnumber );
    }


}
