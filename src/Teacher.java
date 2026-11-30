public class Teacher {

    private String designation = "Teacher";
    private String collegeNmae = "Beginnersbook";
    public String getDesignation(){
        return designation;

    }

    protected void setDesignation(String designation){
        this.designation = designation;

    }

    protected String getCollegeNmae()
    {
        return collegeNmae;
    }

    protected void
    setCollegeNmae(String collegeNmae)
    {
        this.collegeNmae=collegeNmae;
    }
        void does(){
            System.out.println("Teaching");
        }



}
