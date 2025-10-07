package raymundo_firstexamination;

import java.util.ArrayList;

public class manageStudent {
    private ArrayList<studentList> studentArray;
    
    public manageStudent(){
        studentArray = new ArrayList<>();
    }
    
    public void addStudent(studentList student){
        studentArray.add(student);
        System.out.println(student.getname() + " added successfully\n");
    }
    
    public void display(){
        if (studentArray.isEmpty()){
            System.out.println("No Student Found");
            return;
        }
      
        System.out.println("\n ------List of Student------\n");
        for(studentList s : studentArray){
            System.out.println(s);
        }
    }
    
    public boolean delStudent(String name){
        for (studentList s: studentArray){
            if (s.getname().equalsIgnoreCase(name)){
                studentArray.remove(s);
                System.out.println("\n" + name + " is Deleted Succesfully ");
                return true;
            }
        }
        System.out.println("No Recorded Student with name of " + name 
                + " found ");
        return false;
    }
    
    public int getTotalStudent(){
        return studentArray.size();
    }
}


