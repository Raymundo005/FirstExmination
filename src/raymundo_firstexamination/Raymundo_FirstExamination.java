package raymundo_firstexamination;

import java.util.Scanner;


public class Raymundo_FirstExamination {

  
    public static void main(String[] args) {
      Scanner scr = new Scanner(System.in);
      manageStudent manage = new manageStudent();
      
      while(true){
      
        System.out.println("\n-----Student Record System-----\n");
        System.out.println("""
                           [1] Add Student
                           [2] Delete Student
                           [3] View Student
                           [4] exit""");
        
        System.out.print("\n Choice: ");
        
        int choice;
        try 
        {
            choice = Integer.parseInt(scr.nextLine());
        } 
        catch (NumberFormatException e)
        {
            System.out.println("Enter a Valid Number. ");   
           continue;
        }
        
        switch(choice){
            case 1: 
                System.out.print("Name: ");
                String name = scr.nextLine();
                
                System.out.print("Address: ");
                String address = scr.nextLine();
                
                System.out.print("Gender: ");
                String gender = scr.nextLine();
                
                System.out.print("Grade Level: ");
                String grade = scr.nextLine();
                
                int GWA;
                while(true){
                    System.out.print("GWA: ");
                    try
                    {
                        GWA = Integer.parseInt(scr.nextLine());
                        if (GWA >= 1 && GWA <= 100) break;
                        System.out.println("Enter a Number Between 1-100");
                    }
                    catch (NumberFormatException e)
                    {
                        System.out.println("Enter a Valid Number");
                    }
                }
                
                studentList s = new studentList(name, address, grade, gender,
                        GWA);
                manage.addStudent(s);
            break;
            
            case 2: 
                System.out.println("Enter Student name to Remove: ");
                name = scr.nextLine();
                manage.delStudent(name);
                break;
                
            case 3:
                manage.display();
                break;
                
            case 4:
                System.out.println("Exiting Program...>>>>>>>>");
                scr.close();
                return;
                
            default:
                System.out.println("Error, Please Input Valid choice. ");
                
        }
        
      }   
    }
    
}
