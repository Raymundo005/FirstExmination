package raymundo_firstexamination;

public class studentList {
   private String name;
   private String address;
   private String grade;
   private String gender;
   private int GWA;
    
    public studentList(String name, String address, String grade, String gender, 
            int GWA ){
        this.name = name;
        this.address = address; 
        this.gender = gender;
        this.grade = grade;
        this.GWA = GWA;
        
    }
    
    //Setters and Getters
    public String getname() 
    {
      return name;
    }
        public String getaddress()
        {
            return address;
        }
            public String getgrade()
            {
                return grade;
            }
                public String getgender()
                {
                    return gender;
                }
                    public int getGWA()
                    {
                        return GWA;
                    }
                    
   public void setName(String name)
   {
       this.name = name;
   }
        public void setAddress(String address)
        {
            this.address = address;
        }
            public void setGrade(String grade)
            {
                this.grade = grade;
            }
                public void setGender(String gender)
                {
                    this.gender = gender;
                }
                    public void setGWA(int GWA)
                    {
                        this.GWA = GWA;
                    }

   public String getResult(){
    return (GWA > 75) ? "Passed" : "Failed";
}
   
@Override
   public String toString(){
       return "name: " + name 
               + "\naddress: " + address 
               + "\ngrade: " + grade 
               + "\ngender: " + gender 
               + "\nGWA: " + GWA
               + "\nRemarks: " + getResult();
   }
}
