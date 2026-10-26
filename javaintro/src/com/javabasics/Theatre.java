package com.javabasics;


public class Theatre {
	
	static String theatreName;
	static String location;
	
	String movieName;
	int movieBudget;
	String ReleseDate;
	
	
	
	
	 void display() {
		 
		 System.out.println(" **********************Theatre details***********");
			
		 
		 System.out.println("THEATRE NAME : "+theatreName);
			System.out.println("THEATRE LOCATION : "+location );
			
	
		System.out.println(" **********************movie details***********");
			
		System.out.println("MOVIE NAME: "+movieName);
		System.out.println("MOVIE BUDGET: "+movieBudget);
		System.out.println("MOVIE RELESE DATE : "+ReleseDate);
		

		
	}

	public static void main(String[] args) {
		System.out.println("welcome to Theatre");
		
		theatreName= "Arjun Theatre";
		location = "KPHB";
		
		Theatre movie= new Theatre();
		
		 movie.movieName= "IRUMUDI";
		 movie.movieBudget= 4000000;
		 movie.ReleseDate= "20-08-2026";
		 
		
		movie.display();
		
		theatreName= "multiplex Theatre";
		location = " JNTU";
		
		 movie.movieName= "TOXIC";
		 movie.movieBudget= 50000000;
		 movie.ReleseDate= "27-08-2026";
		 
		
		movie.display();
		
		 movie.movieName= "BAHUBALI";
		 movie.movieBudget= 50000000;
		 movie.ReleseDate= "27-08-2019";
		 
		
		movie.display();
		
		movie.movieName= "og";
		movie.movieBudget= 10000000;
		movie.ReleseDate= "27-09-2025";
		
		movie.display();
	
		
		
		
		
		


      
	}

}
