package com.javabasics;

import java.util.Scanner;

public class StudentResultSystemCase {

	public static void main(String[] args) {
		

		        Scanner sc = new Scanner(System.in);
                String yn="";
		   do {     
		   
		        System.out.println("CHOOSE THE EXAM TYPE: Theory or Practical");
		        String ExamType = sc.nextLine().trim().toLowerCase();
		        
		        if (!ExamType.equals("theory") && !ExamType.equals("practical")) {
		            System.out.println("Invalid exam type");
		        }
		    
		        System.out.println("SELECT THE SUBJECT:");
		        System.out.println("Theory: java or sql or html");
		        System.out.println("Practical: java pro or mysql que or html des");
		        String subject = sc.nextLine().trim().toLowerCase();

		        String SubjectName = "";
		        double marks = 0;
		        String result = "";
		        double viva = 0;
		        double total_prc_marks = 0;

		        switch (ExamType) {
             
		            case "theory" -> {

		                System.out.println("You Choose Theory exam results");

		                switch (subject) {

		                    case "java" -> {
		                        SubjectName = "Java";
		                        marks = 79;
		                        result = "Pass";
		                    }

		                    case "sql" -> {
		                        SubjectName = "MYSQL";
		                        marks = 90;
		                        result = "Pass";
		                    }

		                    case "html" -> {
		                        SubjectName = "HTML";
		                        marks = 96;
		                        result = "Pass";
		                    }

		                    default -> System.out.println("Invalid subject");
		                }
		            }

		            case "practical" -> {

		                System.out.println("You Choose Practical exam results");

		                switch (subject) {

		                    case "java pro" -> {
		                        SubjectName = "Java Programming";
		                        marks = 50;
		                        viva = 5;
		                        total_prc_marks = marks + viva;
		                        result = "Pass";
		                    }

		                    case "mysql que" -> {
		                        SubjectName = "MYSQL Queries";
		                        marks = 80;
		                        viva = 7;
		                        total_prc_marks = marks + viva;
		                        result = "Pass";
		                    }

		                    case "html des" -> {
		                        SubjectName = "HTML Design";
		                        marks = 90;
		                        viva = 9;
		                        total_prc_marks = marks + viva;
		                        result = "Pass";
		                    }

		                    default -> System.out.println("Invalid subject");
		                }
		            }

		            default -> System.out.println("Invalid exam type");
		        }
                 
		        if (!SubjectName.isEmpty()) {
		        	System.out.println("==========Results===========");
		            System.out.println("Subject Name: " + SubjectName);
		            System.out.println("Exam Type: " + ExamType);

		            if (ExamType.equals("theory")) {
		                System.out.println("Marks: " + marks);
		            } else {
		            	
		                System.out.println("Practical Marks: " + marks);
		                System.out.println("Viva Marks: " + viva);
		                System.out.println("Total Practical Marks: " + total_prc_marks);
		            }

		            System.out.println("Result: " + result);
		           
			        
		        }
		        System.out.println("==========Results ended ===========");
		        
		        System.out.println("Do you want to see other exam results? Enter y for Yes or n for No");
		        yn = sc.nextLine().trim();
		     }while(yn.equalsIgnoreCase("y"));
		        System.out.println("completed"); 
		        

		        sc.close();
		    
		
		
	}

	}
