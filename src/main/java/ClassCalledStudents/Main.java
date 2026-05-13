package ClassCalledStudents;

public class Main extends Method  {
    public static void main(String[] args){
        Method method1 = new Method("jhon",101, 85.2F);
        Method method2 = new Method("Alice", 102,90.0f);

        System.out.println("Student name: " + method1.name + "\n"+ "Roll Number: "+ method1.rollnumber +"\n"+ "Marks: " + method1.marks );
        System.out.println("\n"+"Student name: " + method2.name + "\n"+ "Roll Number: "+ method2.rollnumber +"\n"+ "Marks: " + method2.marks );
        method1.print();
    }
}
