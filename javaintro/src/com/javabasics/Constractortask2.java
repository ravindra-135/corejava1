package com.javabasics;

public class Constractortask2 {
	String MobileModel;
	int Quantity;
	double Price ;
	double DeliveryCharge;
	double MobileCost;
	double FinalBill;
	
	Constractortask2 (){
		this("IQOO Z6 PRO",2);  
	}
	
	Constractortask2 (String MobileModel,int Quantity){
		this(MobileModel,Quantity ,40000,75);
	}
	
	
	Constractortask2 (String MobileModel,int Quantity,double Price ,double DeliveryCharge ){
		this.MobileModel=MobileModel;
		this.Quantity=Quantity;
		this.Price=Price ;
		this.DeliveryCharge=DeliveryCharge;
		
		 MobileCost = Price * Quantity;
		FinalBill = MobileCost + DeliveryCharge;
		
	}
	
	
	
	
	
	
	public static void main(String[] args) {
		Constractortask2 c1= new Constractortask2();
		
		c1.phoneDetails();

	}
	
	void phoneDetails() {
		System.out.println("MODEL OF THE MOBILE  : "+ MobileModel);
		System.out.println("QUANTITYOF THE MOBILE : "+ Quantity);
		System.out.println("PRICE OF THE MOBILE : "+Price);
		System.out.println("DELIVERY CHARGES: "+  DeliveryCharge);
		System.out.println("COST OF THE MOBIlE: "+ MobileCost );
		System.out.println("FINAL BILL OF THE  MOBILE: "+ FinalBill);
		
		
	}

}
