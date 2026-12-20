package com.Package;

import java.util.*;

public class TestDriver {

	public static void main(String[] args) {
		
		Driver driver1=new Driver(100, "Car", "Bhanu", 599.0);
		Driver driver2=new Driver(101, "Lorry", "Jafeer", 699.99);
		Driver driver3=new Driver(102, "Car", "SaiNadh", 899.0);
		Driver driver4=new Driver(103, "Auto", "Santosh", 999.99);
		Driver driver5=new Driver(104, "Lorry", "Pavan", 799.0);
		
		//
		ArrayList<Driver> driver=new ArrayList<>();
		driver.add(driver1);
		driver.add(driver2);
		driver.add(driver3);
		driver.add(driver4);
		driver.add(driver5);
		
		Travel travel=new Travel();
		Scanner sc=new Scanner(System.in);
		//check whether the driver is related to the category car or not.
		Driver carDriverCheck=new Driver();
		System.out.println(travel.isCarDriver(driver,carDriverCheck));
		
		System.out.println("\n--------------------\n");
		
		//retrive the driver by driverId.
		System.out.println("Enter Driver Id : ");
		int driverIdCheck=sc.nextInt();
		sc.nextLine();
		System.out.println(travel.retrivebyDriverId(driver, driverIdCheck));
		
		System.out.println("\n--------------------\n");
		
		//retriving the count of drivers present in a particular category.
		System.out.println("Enter category of Driver : ");
		String CategoryOfDriver=sc.nextLine();
		System.out.println(travel.RetriveCountOfDriver(driver, CategoryOfDriver));
		
		System.out.println("\n--------------------\n");
		
		//retriving the drivers present in a particular category.
		System.out.println(travel.retriveDriver(driver, CategoryOfDriver));
		
		System.out.println("\n--------------------\n");
		
		//retriving the driver, who travelled maximum distance. 
		System.out.println(travel.RetriveMaximumDistanceTravelledDriver(driver));
		
		sc.close();
	}

}
