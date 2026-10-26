package com.javabasics;

import java.util.Scanner;
public class Methodprac4 {
/*
 * Q1. Hotel Booking Bill

Take:

Customer name
Room price per day
Number of days
Food bill
Laundry bill
Discount %
GST %
 */
	static Scanner sc= new Scanner(System.in);
	
	String CustomerName(String f,String l) {
		
		return f +" "+ l;
	}
	
    double RoomPricePerDay(double rp ) {
    	return rp;
    }
    
    short numberOFDays(short d) {
    	return d;
    	
    }
    double TotalRoomPrice(double rp,double d) {
    	double trp= rp * d;
    	return trp;
    }
    
    
    double FoodBill(double fb) {
    	return fb;
    	
    }
    double Laundrybill(double lb) {
    	return lb;
    	
    }
    double TotalBill(double trp,double fb,double lb) {
    
    	double tbill= trp+fb+lb;
    	
    	return tbill;
    }
    double GetDiscount(double dcon,double totalamount) {
    	double  dicAmt= dcon * totalamount/100;
    	@SuppressWarnings("unused")
		double Afteramt= totalamount-dicAmt;
    	return  dicAmt ;
    }
    
    
    double Afterdiscountamount(double totalamount,double dicAmt) {
    	
     double	Afteramt= totalamount-dicAmt;
    	return  Afteramt;
    }
    
    
    double GetGst(double g ,double dicAmt) {
    	double gst = dicAmt * g/100;
    	
    	return gst;
    }
    
    
	 void main() {
	  System.out.println("Hotel Booking Bill");
	
	   System.out.println("ENTER YOUR FIRST NAME: ");
       String  fn= sc.nextLine();
       System.out.println("ENTER YOUR LAST NAME: ");
       String  ln= sc.nextLine();
       String fuln=CustomerName(fn,ln);
      
       
      
       System.out.println("ENTER THE  ROOM PRICE : ");
       double  rp= sc.nextDouble();
       double price=RoomPricePerDay(rp);
       
       
       
       System.out.println("ENTER THE HOW MANY DAYS YOU  WANT TO STAY: ");
       short d= sc.nextShort();
      short days=numberOFDays(d);
       
       
       double tp=TotalRoomPrice(rp,d);//total price
      
       
  
       System.out.println("ENTER THE  FOOD BILL : ");
       double  fb= sc.nextDouble();
       double fbill=FoodBill(fb);
      
       
       System.out.println("ENTER THE  LUNDARY BILL: ");
       double  lb= sc.nextDouble();
       double lbill=Laundrybill(lb);
       
       
       double  Totalamount= TotalBill(tp,fbill,lbill);
       
       
       
       
       System.out.println("ENTER THE  DISCOUNT %: ");
       double  dcon= sc.nextDouble();
       
       double dis=GetDiscount(dcon,Totalamount);
       
       
      double after= Afterdiscountamount(Totalamount,dis);

       System.out.println("ENTER THE  GST: ");
       double  gs= sc.nextDouble();
       
       double gst=GetGst(gs,dis);
      
       
       double aftergst=getAfterGst(gst,after);
       
       
       System.out.println("CUSTOMER FULL NAME: "+fuln);
       System.out.println("PER DAY FOR ROOM PRICE IS :"+price );
       System.out.println("THIS NUMBER OF DAYS YOU STAYED HERE: "+days );
       System.out.println("THE TOTAL ROOM PRICE : "+tp);
       System.out.println("YOUR FOOD BILL IS  : "+fbill );
       System.out.println("YOUR lundary BILL IS  :"+lbill );
       System.out.println("TOTAL AMOUNT : "+Totalamount);
       System.out.println("YOUR TOTAL DISCOUNT Is : "+dis );
       System.out.println("AFTER THE  DISCOUNT AMOUNT  Is : "+after );
       System.out.println("YOUR TOTAL GST IS   :"+gst );
      System.out.println("FINAL  AMOUNT IS   :"+aftergst );
       
      
      
	}
	
  	 
   
     

	 double getAfterGst(double gst, double after) {
		return after-gst;
	 }

	

}
