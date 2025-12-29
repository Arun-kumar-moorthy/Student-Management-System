package student_mangement;

import java.util.Scanner;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.*;

class Student {
	private int id;
	private String name;
	private int age;
private	int marks;

	
	
	public Student(int id , String name , int age , int marks){
		this.id=id;
		this.name=name;
		this.age=age;
		this.marks=marks;
	}
	public void setname(String name) {
		this.name=name;
	}
	public void setage (int age) {
		this.age=age;
	}
	
	public void setmarks(int marks) {
		this.marks=marks;
	}
	
	public int getID() {
		return id ;
	}
	public String getname() {
		return name ;
	}
	public int getage () {
		return age ;
	}
	
	public int getmarks () {
		return marks ;
	}
	
	
	public void display() {
		System.out.println(id +" | "+name+" | "+age+" | "+marks);
	}

	
}

public class Studentlog {
	static Scanner sc=new Scanner (System.in);
	
	static ArrayList<Student>StList=new ArrayList<>();
	
	static void saveToFile(Student s) {
		try {
		BufferedWriter bw=new BufferedWriter(new FileWriter("Std.txt" ,true));
		
		bw.write(s.getID()+","+
				s.getname()+","+s.getage()+","+s.getmarks());
		
		bw.newLine();
		bw.close();
		
		}
	catch(Exception e) {
		System.out.println("File ERROR");
	}
	}
	
	static void fileToOutpt() {
		try {
		BufferedReader br= new BufferedReader(new FileReader ("std.txt"));
		String Output;
		while((Output=br.readLine())!=null) {
			String[] data=Output.split(",");
			

            int id = Integer.parseInt(data[0]);
            String name = data[1];
            int age = Integer.parseInt(data[2]);
            int marks = Integer.parseInt(data[3]);

            StList.add(new Student(id, name, age, marks));
		}
		}
		catch(Exception e) {
			System.out.println("Values are not found!!" + e.getStackTrace());
		}
	}
	

	public static void main(String[] args) {
		
		fileToOutpt();
		while(true) {
			System.out.println("<<< Student Management System >>>");
			System.out.println("1. ADD Student");
			System.out.println("2. view All Students");
			System.out.println("3. Update Students");
			System.out.println("4. Search Student");
			System.out.println("5. Delete Student");
			System.out.println("6. EXIT");
			try {
			
			
			System.out.println("Enter a Choise :");
			int choise=sc.nextInt();
			
			switch(choise) {
			case 1: AddStudent();
			break;
			case 2 : ViewStudents();
			break;
			case 3 : UpdateStudent();
			break;
			case 4 : SeachStudent();
			break;
			case 5 : DeleteStudent();
			break;
			case 6 : System.out.println("Thank you . WELCOME");
			return;
			
			default :
				System.out.println("Invalid Option!!");
			}
			}
			catch(Exception e) {
				System.out.println("Invalid Exception!!");
				sc.nextLine();
			}
			
			
		}

	}



	

	 

	 static void AddStudent() {
		 try {
		 System.out.println("Enter ID :");
		 int id=sc.nextInt();
		 sc.nextLine();
		 
		 System.out.println("Enter Name :");
		 String name=sc.nextLine();
		 
		 System.out.println("Enter AGE :");
		 int age=sc.nextInt();
		 
		 System.out.println("Enter Marks :");
		 int mark=sc.nextInt();
		 
		Student S=new Student(id,name,age,mark);
		 StList.add(S);
		 
		 
		 saveToFile(S);
		 System.out.println("Students ADDED Sucessfully");
		 }
		 catch(Exception e) {
			 e.getStackTrace();
			 sc.nextLine();
		 }
		 
		
		
	}
	 static void ViewStudents() {
		 if(StList.isEmpty()) {
			 System.out.println("Students are not Found");
			 return;
		 }
		 System.out.println("ID | NAME | AGE | MARKS ");
		 
		 for(Student S:StList) {
			 S.display();
			 
		 }
			
			
	 }
	 static void UpdateStudent() {
		 try {
		 System.out.println("Enter Student ID");
		 int us=sc.nextInt();
		 
		 for(Student s:StList) {
			 if(s.getID()==us) {
				  System.out.println("Enter new Name");
				  s.setname(sc.next());
				 
				 
				 
				 System.out.println("Enter new Age");
				 s.setage(sc.nextInt());
				 
			
				 
				 System.out.println("Enter new Marks");
				 s.setmarks(sc.nextInt());
				 
				 saveToFile(null);
				 
				 System.out.println("The Student Details Updated^");
				 return;
				 
			 }
			 
		 }
		 System.out.println("This ID Not Found!");}
		 catch(Exception e) {
			 System.out.println("Input Invalid ");
			 sc.nextLine();
		 }
			
		}
		
	 static void SeachStudent() {
		 System.out.println("Enter Seaching ID");
		 int sh=sc.nextInt();
		 
		 System.out.println("ID | NAME | AGE | MARKS ");
		 
		 for(Student s: StList) {
			 if(s.getID()==sh) {
				 s.display();
				 return;
			 }
		 }
		
		System.out.println("The Student ID Not Found");
	}

	 static void DeleteStudent() {
		 try {
		 System.out.println("Enter Seaching ID");
		 int ds=sc.nextInt();
		 Iterator <Student>it=StList.iterator();
		 while(it.hasNext()) {
			 Student s =it.next();
			 if(s.getID()== ds) {
				 it.remove();
				 saveToFile(s);
				 System.out.println("The Student ID is DELETED Sucessfully");
				 return;
			 }
			
		}
		 System.out.println("Student are not available ");}
		 catch(Exception e) {
			 e.getStackTrace();
			 sc.nextLine();
		 }

	 }
	// sc.close();
}
