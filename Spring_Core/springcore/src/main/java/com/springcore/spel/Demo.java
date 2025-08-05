package com.springcore.spel;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

//Spring container la sangitle ki ya class cha object banav automatic, me Runtime to object get karel. whenever I want..
@Component
public class Demo {
	
	@Value("#{11+22}")
	private int x;
	
	@Value("#{1+2+3+4+5}")
	private int y;
	
	//static method
	@Value("#{ T(java.lang.Math).sqrt(144)}")
	private double z;
	
	//static variable
	@Value("#{ T(java.lang.Math).PI}")
	private double PI;
	
	//how to create objects?
	@Value("#{new java.lang.String('Aniket Phand')}")
	private String name;
	
	//Boolean type 
	@Value("#{5>2}")
	private boolean isActive;
	
	public double getZ() {
		return z;
	}
	public void setZ(double z) {
		this.z = z;
	}
	public int getX() {
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y = y;
	}
	public double getPI() {
		return PI;
	}
	public void setPI(double pI) {
		PI = pI;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	@Override
	public String toString() {
		return "Demo [x=" + x + ", y=" + y + ", z=" + z + ", PI=" + PI + ", name=" + name + ", isActive=" + isActive
				+ "]";
	}
}
