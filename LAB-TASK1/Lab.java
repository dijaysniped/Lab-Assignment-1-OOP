public class Lab {

    private static int counter = 0;
    private static final String ID_PREFIX = "LAB ";

    private String id;
    private String universityName;
    private String departmentName;
    private String sectionName;
    private String labName;
    private int totalComputers;
    private int bookedComputers;
    private Date labDate;




    private String generateID() {
        counter++;
        return ID_PREFIX + counter;
    }

//def
    public Lab() {
        this("Unknown University","Unknown Dept","A",
             "Default Lab",30,0,new Date(1,1,2025));
    }

    public Lab(String universityName, String departmentName) {
        this(universityName, departmentName, "A",
             "General Lab",30,0,new Date(1,1,2025));
    }

    public Lab(String universityName, String departmentName, String sectionName) {
        this(universityName, departmentName, sectionName,
             "General Lab",30,0,new Date(1,1,2025));
    }

//constructor pura
    public Lab(String universityName, String departmentName, String sectionName,
               String labName, int totalComputers, int bookedComputers, Date labDate) {

        this.id = generateID();
        this.universityName = universityName;
        this.departmentName = departmentName;
        this.sectionName = sectionName;
        this.labName = labName;
        this.totalComputers = totalComputers;
        this.bookedComputers = bookedComputers;
        this.labDate = new Date(labDate); // composition copy
    }

//copy constructor
    public Lab(Lab l) {
        this(l.universityName, l.departmentName, l.sectionName,
             l.labName, l.totalComputers, l.bookedComputers, l.labDate);
    }

    public static int getTotalLabs() {
        return counter;
    }





// Getters and Setters

    public String getId() {
        return id;
    }

    public String getUniversityName() {
        return universityName;
    }

    public void setUniversityName(String universityName) {
        this.universityName = universityName;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getSectionName() {
        return sectionName;
    }

    public void setSectionName(String sectionName) {
        this.sectionName = sectionName;
    }

    public String getLabName() {
        return labName;
    }

    public void setLabName(String labName) {
        this.labName = labName;
    }

    public int getTotalComputers() {
        return totalComputers;
    }

    public void setTotalComputers(int totalComputers) {
        if(totalComputers > 0)
            this.totalComputers = totalComputers;
    }

    public int getBookedComputers() {
        return bookedComputers;
    }

    public Date getLabDate() {
        return labDate;
    }

    public void setLabDate(Date labDate) {
        this.labDate = labDate;
    }

   





    public void bookComputers(int count) {
        if(bookedComputers + count <= totalComputers) {
            bookedComputers += count;
            System.out.println(count + " computers booked.");
        } else {
            System.out.println("Not enough computers available.");
        }
    }

    public void cancelBooking(int count) {
        if(count <= bookedComputers) {
            bookedComputers -= count;
            System.out.println(count + " booking cancelled.");
        }
    }

    public int availableComputers() {
        return totalComputers - bookedComputers;
    }

    public boolean equals(Lab l) {
        return this.id.equals(l.id);
    }

    public String toString() {
        return "Lab ID: " + id + "\nUniversity: " + universityName + "\nDepartment: " + departmentName +
               "\nSection: " + sectionName + "\nLab Name: " + labName + "\nTotal Computers: " + totalComputers +
               "\nBooked Computers: " + bookedComputers + "\nAvailable Computers: " + availableComputers() + "\nLab Date: " + labDate +"\n";
    }
}