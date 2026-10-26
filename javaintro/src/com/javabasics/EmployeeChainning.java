package com.javabasics;



class Person {

    String name;
    int age;

    Person(String name, int age) {
    	
        this.name = name;
        this.age = age;

        System.out.println("Person constructor");
    }
}

class Employees extends Person {

    int employeeId;
    double salary;

    Employees(String name, int age, int employeeId, double salary) {

        super(name, age);
      

        this.employeeId = employeeId;
        this.salary = salary;

        System.out.println("Employee constructor");
    }
}

public class EmployeeChainning  extends Employees {

    String programmingLanguage;

    EmployeeChainning(String name, int age, int employeeId,
              double salary, String programmingLanguage) {

        super(name, age, employeeId, salary);

        this.programmingLanguage = programmingLanguage;

        System.out.println("Developer constructor");
    }

    void displayDetails() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
        System.out.println("Language: " + programmingLanguage);
    }

    public static void main(String[] args) {

    	
    	
    	EmployeeChainning e = new EmployeeChainning(
            "Ravi",
            23,
            1001,
            55000,
            "Java"
        );
    	EmployeeChainning e1 = new EmployeeChainning(
                "pavan",
                23,
                1002,
                56000,
                 "Anaconda"
            );
   // 	EmployeeChainning e2 = new EmployeeChainning( "swamy",  26);
    	
    	
    	
        e.displayDetails();
        
        System.out.println("employee deatils 2");
        
        e1.displayDetails();
    }
}

