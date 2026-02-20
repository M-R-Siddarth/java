class Student{
    //field or instance variable
    int id;
    String name;

    //creating main method inside the Student class
    public static <reference> void main(String args[]){
//creating an object of Student
        Student s1=new Student();
//Printing values of the object
        System.out.println(s1.id); //accessing member through
        reference variable;
        System.out.println(s1.name);
    }
}