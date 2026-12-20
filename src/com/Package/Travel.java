package com.Package;

import java.util.ArrayList;

public class Travel {
	
	public boolean isCarDriver(ArrayList<Driver> driverList, Driver driver) {
		for(Driver d:driverList) {
			if(d.getDriverName().equalsIgnoreCase(driver.getDriverName())) {
				System.out.println("Is "+driver.getDriverName()+" Car Driver?");
				return "car".equalsIgnoreCase(d.getCategory());
			}
		}
		return false;
	}
	
	public String retrivebyDriverId(ArrayList<Driver> driverList,int driverId) {
		for(Driver d:driverList) {
			if(driverId==d.getDriverId()) {
				System.out.println("Driver with Id "+driverId+" is present in the list.");
				return "Driver name is "+d.getDriverName()
				+" Belonging to the category "+d.getCategory()
				+" traveled "+d.getTotalDistance()+ "KM so far.";
			}
		}
		return "No Driver Found";
	}
	
	public int RetriveCountOfDriver(ArrayList<Driver> driverList, String Category) {
		int driversCount=0;
		for(Driver d:driverList) {
			if(Category.equalsIgnoreCase(d.getCategory())) {
				driversCount++;
			}
		}
		System.out.println("Total drivers in the "+Category+" category.");
		return driversCount;
	}
	
	public ArrayList<Driver> retriveDriver(ArrayList<Driver> driverList, String Category){
		ArrayList<Driver> driverNames=new ArrayList<Driver>();
		for(Driver d:driverList) {
			if(Category.equalsIgnoreCase(d.getCategory())) {
				driverNames.add(d);
			}
		}
		System.out.println("List of drivers in "+Category+" category.");
		return driverNames;
	}
	
	public Driver RetriveMaximumDistanceTravelledDriver(ArrayList<Driver> driverList) {
		Driver maxDistanceDriver=driverList.get(0);
		for(Driver d:driverList) {
			if(maxDistanceDriver.getTotalDistance()<d.getTotalDistance()) {
				maxDistanceDriver=d;
			}
		}
		System.out.print("The maximum distance was travelled by: ");
		return maxDistanceDriver;
	}
}
