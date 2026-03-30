public class Date {

    private int day;
    private int month;
    private int year;



    // GETTERS

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }





    // SETTERS

    public void setDay(int day) {
        if (day >= 1 && day <= 31)
            this.day = day;
        }

    public void setMonth(int month) {
        if (month >= 1 && month <= 12)
            this.month = month;
        }

    public void setYear(int year) {
        if (year >= 1)
            this.year = year;
        }

  
    public Date(int day) {
        setDay(day);
	}

    public Date(int day, int month) {
        setDay(day);
        setMonth(month);
	}

    public Date(int day, int month, int year) {
        setDay(day);
        setMonth(month);
        setYear(year);
        }
	public Date() {
    		day = 1;
    		month = 1;
    		year = 2000;
	}
   
    public Date(Date other) {
        this.day = other.getDay();
        this.month = other.getMonth();
        this.year = other.getYear();
        }
 
   
    public String toString() {
        return String.format("%03d-%03d-%04d", day, month, year);
        }
}






