package com.springcore.collections;

import java.util.List;
import java.util.Set;
import java.util.Map;
import java.util.Properties;

public class Employee {
	
	private String name;
	private List<String> phones;
	private Set<String> Addresses;
	private Map<String,String> cources;
	
	private Properties prop;
	
	public Properties getProp() {
		return prop;
	}
	public void setProp(Properties prop) {
		this.prop = prop;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<String> getPhones() {
		return phones;
	}
	public void setPhones(List<String> phones) {
		this.phones = phones;
	}
	public Set<String> getAddresses() {
		return Addresses;
	}
	public void setAddresses(Set<String> addresses) {
		Addresses = addresses;
	}
	public Map<String, String> getCources() {
		return cources;
	}
	public void setCources(Map<String, String> cources) {
		this.cources = cources;
	}
	
	
	public Employee(String name, List<String> phones, Set<String> addresses, Map<String, String> cources, Properties prop) {
		super();
		this.name = name;
		this.phones = phones;
		Addresses = addresses;
		this.cources = cources;
		this.prop = prop;
	}
	
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
}
