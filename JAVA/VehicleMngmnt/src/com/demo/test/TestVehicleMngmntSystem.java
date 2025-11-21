package com.demo.test;

import java.util.Date;

import com.demo.beans.Vehicle;

public class TestVehicleMngmntSystem {

	public static void main(String[] args) {
		Vehicle v1 = new Vehicle(1, "gaurav", "2wheeler", new Date());// Date() gives the current date and time
		System.out.println(v1);
		Vehicle v2 = new Vehicle(2, "om", "3wheeler", new Date());
		System.out.println(v2);
	}
	
}
