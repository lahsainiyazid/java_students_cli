import java.util.ArrayList;
import java.util.Scanner;
public class Student{
 private String  name;
 private String last_name;
 private String city;
 private int age;
 private double grade;
 static ArrayList<Student> students=new ArrayList<Student>();
 static Scanner sc=new Scanner(System.in);
 Student(String name,String last_name,String city,int age,double grade){
  this.name=name;
  this.last_name=last_name;
  this.city=city;
  this.age=age;
  this.grade=grade;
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
  students.add(s);
  return s;
 }
public static void main (String[] args) {
Student s=create_student();
System.out.println("Successfuly created student!");
}
};
