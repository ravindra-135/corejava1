package com.javabasics;

public class Bugtracker {
	
	
	int bugId;
	String ApplicationName;
	String BugTittle;
	String Severity;// small or lagre issues
	String Priority;
	String Status;// completed or pending
	String AssinedDeveloper;
  
	
	 void main(String[] args) {
		System.out.println("main method");
		 Bugtracker b = new  Bugtracker();
		 b.bugId=001;
		 b.ApplicationName= "Amazon" ;
		 b.BugTittle="Login button not working";
		 b.Severity = "High → Issue has significant impact";// small or lagre issues
		 b.Priority= "High → Should be fixed quickly";
	     b.Status= " Pending → Not fixed yet";// completed or pending
		 b.AssinedDeveloper ="Ravindra";
	// bug details
		 b.displayBugSummary();
	// assign developer and update the details 
	 b.assignToDeveloper(001,"pavan");
   // bug updat
		 b.displayBugSummary();
		 
		 
		
		 
	}
	 
//************************Metgod Creating****************************************
	
	int  getBugId() {
		
		return bugId;
		
		
	}
	
	String getApplicationName() {
		
	return ApplicationName;
		
	}

	String getBugTittle() {
		return BugTittle;
	}
	
	String getSeverity() {
		
	return Severity;
	}
	
	String getPriority() {
		return Priority;
	}
	
	String getStatus() {
		return Status;
	}
	
	String getAssinedDeveloper() {
		return AssinedDeveloper;
	}
	
	void updateStatus(String newStatus) {
	    Status = newStatus;
	}
	
	void assignToDeveloper(int bugId, String developerName) {

        AssinedDeveloper = developerName;
       // this.bugId=bugId;
        updateStatus("In Development");
    }
	
	
	void displayBugSummary() {

        System.out.println("Bug ID: " + getBugId());
        System.out.println("Application Name: " + getApplicationName());
        System.out.println("Bug Title: " + getBugTittle());
        System.out.println("Severity: " + getSeverity());
        System.out.println("Priority: " + getPriority());
        System.out.println("Status: " + getStatus());
        System.out.println("Assigned Developer: " + getAssinedDeveloper());
	}

	
}
 




