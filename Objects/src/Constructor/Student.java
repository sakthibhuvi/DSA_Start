package Constructor;

public class Student {

    String name;
    int age;
    int salary;



    Student(String name,int age){
        this.name=name;
        this.age=age;

    }
    int say(int salary,int benefits){
        this.salary = salary;

        return this.salary+benefits;
    }


}
