   public class Student {
       String firstName;
       String lastName;
       int registration;
       int grade;
       int year;
       
public Student(String firstName, String lastName, int registration,int grade,int year){
	this.firstName = firstName;
    this.lastName = lastName;
    this.registration = registration;
    this.grade = grade;
    this.year = year;
}       
       
public Student(String firstName, String lastName, int registration) {
	this(firstName, lastName, registration, 0, 1);
}

public Student(String firstName, String lastName) {
	this(firstName, lastName, 0, 0, 1);
}


public void printFullName(){
	System.out.println(firstName + " " + lastName);
}

public boolean isApproved() {
	return grade >= 60;
}

	   public int changeYearIfApproved(){
		   if (isApproved()) {
			   year = year + 1;
			   System.out.println("Congratulations you are approved");
		   }
		   
	       //TODO implement: the student should advance to the next year if he/she grade is >= 60
	       // Make year = year + 1, and print "Congragulations" if the student has been approved
	       return year;
	   }
	       @Override
	       public String toString() {
	           return "Student{" +
	                   "firstName='" + firstName + '\'' +
	                   ", lastName='" + lastName + '\'' +
	                   ", registration=" + registration +
	                   ", grade=" + grade +
	                   ", year=" + year +
	                   '}';
	   }
   }