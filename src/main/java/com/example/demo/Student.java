package com.example.demo;
// creating the base class to user it later 
public class Student {
	private String sid;
	private String sname;
	private String sAddress;
	private String sphno;
	public Student(String sid, String sname, String sAddress, String sphno) {
		this.sid = sid;
		this.sname = sname;
		this.sAddress = sAddress;
		this.sphno = sphno;
	}
	
	public Student() {
		
		
		
		
	}

	public String getSid() {
		return sid;
	}
	public void setSid(String sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getsAddress() {
		return sAddress;
	}
	public void setsAddress(String sAddress) {
		this.sAddress = sAddress;
	}
	public String getSphno() {
		return sphno;
	}
	public void setSphno(String sphno) {
		this.sphno = sphno;
	}
	
	

	
}