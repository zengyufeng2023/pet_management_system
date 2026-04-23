package com.niit.petmanagement.pojo;

public class PetVOPojo {

	private String id;
	private String name;
	private String age;
	private String gender;
	private String petType;
	private String petState;
	private String birthday;
	private String admissionTime;
	private String userId;
	
	
	public PetVOPojo(String id, String name, String age, String gender, String petType, String petState, String birthday,
			String admissionTime, String userId) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.petType = petType;
		this.petState = petState;
		this.birthday = birthday;
		this.admissionTime = admissionTime;
		this.userId = userId;
	}
	
	public PetVOPojo(String id) {
		super();
		this.id = id;
	}

	public PetVOPojo() {
		super();
	}
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getPetType() {
		return petType;
	}
	public void setPetType(String petType) {
		this.petType = petType;
	}
	public String getPetState() {
		return petState;
	}
	public void setPetState(String petState) {
		this.petState = petState;
	}
	public String getBirthday() {
		return birthday;
	}
	public void setBirthday(String birthday) {
		this.birthday = birthday;
	}
	public String getAdmissionTime() {
		return admissionTime;
	}
	public void setAdmissionTime(String admissionTime) {
		this.admissionTime = admissionTime;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	@Override
	public String toString() {
		return "petVO [宠物ID=" + id + ", name=" + name + ", age=" + age + ", gender=" + gender + ", petType=" + petType
				+ ", petState=" + petState + ", birthday=" + birthday + ", admissionTime=" + admissionTime + ", userId="
				+ userId + "]";
	}
	
	
}
	
	
	
	