// Code-1
// Simple Java program by a student
// To check if I can go for a movie or not
// Now taking input from user

// import java.util.Scanner;

// public class MovieDecision {
//     public static void main(String[] args) {
        
//         Scanner sc = new Scanner(System.in);
        
//         // taking inputs from user
//         System.out.print("Enter the temperature in °C: ");
//         int temperature = sc.nextInt();
//         sc.nextLine(); // consume newline left by nextInt
        
//         System.out.print("Enter the movie genre: ");
//         String genre = sc.nextLine();
        
//         System.out.print("Is your partner ready? (true/false): ");
//         boolean partnerReady = sc.nextBoolean();
//         sc.nextLine(); // consume newline left by nextBoolean
        
//         System.out.print("Enter the director name: ");
//         String director = sc.nextLine();
        
//         // checking conditions one by one
//         if (temperature > 25) {
//             System.out.println("Yes, I can go for the movie because temperature is fine.");
//         } 
//         else if (genre.equalsIgnoreCase("thriller")) {
//             System.out.println("Yes, I can go for the movie because genre is thriller.");
//         } 
//         else if (partnerReady) {
//             System.out.println("Yes, I can go for the movie because my partner is ready.");
//         } 
//         else if (director.equalsIgnoreCase("Nolan")) {
//             System.out.println("Yes, I can go for the movie because director is Nolan.");
//         } 
//         else {
//             System.out.println("No, I cannot go for the movie.");
//         }
        
//         sc.close();
//     }
// }




// Code-2
// Simple Java program by a student
// To print ID card details

// public class IDCard {
//     public static void main(String[] args) {
        
//         // storing details in variables
//         String name = "Namandeep";
//         int sapid = 5900126;
//         int batch = 27;
//         String collegeName = "UPES";
//         String course = "CSE";
//         String year = "2024-2028";
        
//         // printing details like an ID card
//         System.out.println("********** Student ID Card **********");
//         System.out.println("Name        : " + name);
//         System.out.println("SAP ID      : " + sapid);
//         System.out.println("Batch       : " + batch);
//         System.out.println("College     : " + collegeName);
//         System.out.println("Course      : " + course);
//         System.out.println("Year        : " + year);
//         System.out.println("*************************************");
//     }
// }



// Code-3
// class Student{
//     int id;
//     String name;
//     int age;
// 	 Student(){
// 	this(20, "Namandeep", 21);
        
// 	System.out.println("Inside 0 args constructor");
//     }
//     Student(int i){
//         id=i;
//         name="NULL";
//         age=0;
//     }
//     Student(int i,String n) {
//         this(20);
// System.out.println("Inside 2 args constructor");
//     }
//     Student(int i,String n,int a) {
        
// System.out.println("Inside 3 args constructor");

//     }

//     void display() {
//         System.out.println("ID:"+id+", Name: "+name +", Age: "+age);
//     }
//     public static void main(String[] args){
//         Student s1=new Student();                
//       /*  Student s2=new Student(102, "Rahul");       
//         Student s3=new Student(103, "Aman", 20);    
//         s1.display();
//         s2.display();
//         s3.display();
// */
//     }
// }



// Code-4
// import java.util.Scanner;

// public class Calculator {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter first number: ");
//         double a = sc.nextDouble();

//         System.out.print("Enter operator (+, -, *, /): ");
//         char op = sc.next().charAt(0);

//         System.out.print("Enter second number: ");
//         double b = sc.nextDouble();

//         double r = 0;

//         switch (op) {
//             case '+':
//                 r = a + b;
//                 break;
//             case '-':
//                 r = a - b;
//                 break;
//             case '*':
//                 r = a * b;
//                 break;
//             case '/':
//                 if (b != 0) {
//                     r = a / b;
//                 } else {
//                     System.out.println("Error: Division by zero!");
//                     sc.close();
//                     return;
//                 }
//                 break;
//             default:
//                 System.out.println("Invalid operator");
//                 sc.close();
//                 return;
//         }

//         System.out.println("Result: " + r);
//         sc.close();
//     }

// }
