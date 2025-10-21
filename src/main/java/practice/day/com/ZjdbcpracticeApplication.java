package practice.day.com;








import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import practice.day.com.service.StudentService;
import practice.day.com.service.StudentServiceShow;
import practice.day.com.service.StudentServicegetById;

@SpringBootApplication
public class ZjdbcpracticeApplication {

	public static void main(String[] args) {
		SpringApplication.run(ZjdbcpracticeApplication.class, args);
		 try (Scanner scanner = new Scanner(System.in)) {
			while (true) {
	            System.out.println("\n===== Student Management Menu =====");
	            System.out.println("1. Add Student");
	            System.out.println("2. Show All Students");
	            System.out.println("3. Get Student by ID");
	            System.out.println("4. Exit");
	            System.out.print("Choose an option: ");
	            String input = scanner.nextLine(); // use nextLine only

	            int choice;
	            try {
	                choice = Integer.parseInt(input);
	            } catch (NumberFormatException e) {
	                System.out.println("Invalid input. Please enter a number.");
	                continue;
	            }



	            switch (choice) {
	            case 1: {
	                System.out.println("Add Student!");

	                System.out.print("Enter Name: ");
	                String name = scanner.nextLine();

	                System.out.print("Enter Email: ");
	                String email = scanner.nextLine();

	                System.out.print("Enter Age: ");
	                String ageInput = scanner.nextLine();
	                int age;

	                try {
	                    age = Integer.parseInt(ageInput);
	                } catch (NumberFormatException e) {
	                    System.out.println("Invalid age. Please enter a number.");
	                    break;
	                }

	                StudentService.servAdd(name, email, age);
	                System.out.println("Student added successfully!");
	                break;
	            }

	                case 2:{
	                    StudentServiceShow.servShow();
	                    
	                    break;

	                }case 3:{
	                    System.out.print("Enter Student ID: ");
	                    int id = scanner.nextInt();
	                    scanner.nextLine();
	                    StudentServicegetById.getIdStudent(id);
	                    break;

	            }case 4:{
	                    System.out.println("Exiting program...");
	                  return;
	            }
	                default:{
	                    System.out.println("Invalid choice. Please try again.");
	                }
	            }
	        }
		}

	        
	    }
	}

