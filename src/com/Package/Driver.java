package com.Package;

import java.util.Scanner;

public class Driver {
	private int driverId;
	private String category;
	private String driverName;
	private double totalDistance;
	Scanner sc=new Scanner(System.in);
	public Driver() {
		System.out.println("Enter Driver name to check that he is car driver or not : ");
		String DriverName=sc.nextLine();
		this.driverName = DriverName;
	}

	public Driver(int driverId, String category, String driverName, double totalDistance) {
		this.driverId = driverId;
		this.category = category;
		this.driverName = driverName;
		this.totalDistance = totalDistance;
	}

	public int getDriverId() {
		return driverId;
	}

	public void setDriverId(int driverId) {
		this.driverId = driverId;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getDriverName() {
		return driverName;
	}

	public void setDriverName(String driverName) {
		this.driverName = driverName;
	}

	public double getTotalDistance() {
		return totalDistance;
	}

	public void setTotalDistance(double totalDistance) {
		this.totalDistance = totalDistance;
	}

}
