package com.niit.login.model;

public enum TypeLogin {
	ADMIN("管理员",0),
	USER("个人",1),
	WORDER("工作人员",2);
	
	private String name;
	private int index;
	
	private TypeLogin(String name, int index) {
		this.name = name;
		this.index = index;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getIndex() {
		return index;
	}

	public void setIndex(int index) {
		this.index = index;
	}
	
	public String toString() {
		return name;
	}
	
	
}
