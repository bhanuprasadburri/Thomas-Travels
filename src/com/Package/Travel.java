package com.Package;

import java.util.ArrayList;

public class Travel {
	
	public boolean isCarDriver(Driver driver) {
		System.out.println(driver.getDriverName()+" is Car Driver?");
		return driver.getCategory().equalsIgnoreCase("car");
	}
	
	public String retrivebyDriverId(ArrayList<Driver> driver,int driverId) {
		for(Driver driverList:driver) {
			if(driverId==driverList.getDriverId()) {
				System.out.println("Driver with Id "+driverId+" is present in the list.");
				return "Driver name is "+driverList.getDriverName()
				+" Belonging to the category "+driverList.getCategory()
				+" traveled "+driverList.getTotalDistance()+ "KM so far.";
			}
		}
		return "No Driver Found";
	}
	
	public int RetriveCountOfDriver(ArrayList<Driver> driver, String Category) {
		int driversCount=0;
		for(Driver driverList:driver) {
			if(Category.equalsIgnoreCase(driverList.getCategory())) {
				driversCount++;
			}
		}
		System.out.println("Total drivers in the "+Category+" category.");
		return driversCount;
	}
	
	public ArrayList<Driver> retriveDriver(ArrayList<Driver> driver, String Category){
		ArrayList<Driver> driverNames=new ArrayList<Driver>();
		for(Driver driverList:driver) {
			if(Category.equalsIgnoreCase(driverList.getCategory())) {
				driverNames.add(driverList);
			}
		}
		System.out.println("List of drivers in "+Category+" category.");
		return driverNames;
	}
	
	public Driver RetriveMaximumDistanceTravelledDriver(ArrayList<Driver> driver) {
		Driver maxDistanceDriver=driver.get(0);
		for(Driver driverList:driver) {
			if(maxDistanceDriver.getTotalDistance()<driverList.getTotalDistance()) {
				maxDistanceDriver=driverList;
			}
		}
		System.out.print("The maximum distance was travelled by: ");
		return maxDistanceDriver;
	}
}
