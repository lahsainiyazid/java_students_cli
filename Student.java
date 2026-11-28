import java.util.HashMap;
import java.util.Scanner;
public class Student{
 static int number=0;
 private String  name;
 private String last_name;
 private String city;
 private int age;
 private double grade;
 static HashMap<Integer,Student> students=new HashMap<>();
 static Scanner sc=new Scanner(System.in);
 Student(String name,String last_name,String city,int age,double grade){
  this.name=name;
  this.last_name=last_name;
  this.city=city;
  this.age=age;
  this.grade=grade;
  number++;
 }
 static Student create_student(){
  System.out.println("Enter Student name");
  String name=sc.nextLine();
  System.out.println("Enter Student Last name");
  String last_name=sc.nextLine();
  System.out.println("Enter the city your student is from :");
  String city=sc.nextLine();
  System.out.println("Enter the student's age");
  int age=sc.nextInt();
  System.out.println("Enter the student's grade");
  double grade=sc.nextDouble();
  Student s=new Student(name,last_name,city,age,grade);
  students.put(number,s);
  return s;
 }
 static void show_students(){
  for (var entry:students.entrySet()){
   int id=entry.getKey();
   Student s=entry.getValue();
   System.out.println("Student number:"+id);
   System.out.println("Name:"+s.name);
   System.out.println("Age:"+s.age);
   System.out.println("City:"+s.city);
   System.out.println("Age:"+s.age);
  System.out.println("Grade:"+s.grade);}
 }

public static void main (String[] args) {
  int input=-1;
 while (input != 3) {
  System.out.println("1->Create Student");
  System.out.println("2->Show students");
  System.out.println("3->Quit");
  System.out.println("Enter your choice!");
   input = sc.nextInt();
   sc.nextLine();
  switch (input) {
   case (1):
    create_student();
    break;
   case (2):
    show_students();
    break;

   case (3):
    System.out.println("Goodbye!");
    break;

   default:
    System.out.println("Enter a valid number!");
    break;
  }
 }
}
};
