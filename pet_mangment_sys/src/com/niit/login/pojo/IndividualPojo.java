package com.niit.login.pojo;

/**
 * 个人
 * 
 * @author haimin
 *
 */
public class IndividualPojo {
	private String userId;
	private String userPassword;
	private String userName;
	private String userPhone;
	private String userAddress;
	private String userEmail;
	private String creationTime;
	private String type;
	private String petId;

	public IndividualPojo() {
		super();
	}

	
	public IndividualPojo(String userId, String userPassword, String userName, String userPhone, String userAddress,
			String userEmail, String petId) {
		super();
		this.userId = userId;
		this.userPassword = userPassword;
		this.userName = userName;
		this.userPhone = userPhone;
		this.userAddress = userAddress;
		this.userEmail = userEmail;
		this.petId = petId;
	}


	public IndividualPojo(String userId, String userPassword, String userName, String userPhone, String userAddress,
			String userEmail, String creationTime, String type, String petId) {
		super();
		this.userId = userId;
		this.userPassword = userPassword;
		this.userName = userName;
		this.userPhone = userPhone;
		this.userAddress = userAddress;
		this.userEmail = userEmail;
		this.creationTime = creationTime;
		this.type = type;
		this.petId = petId;
	}

	

	public IndividualPojo(String userId) {
		super();
		this.userId = userId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUserPassword() {
		return userPassword;
	}

	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserPhone() {
		return userPhone;
	}

	public void setUserPhone(String userPhone) {
		this.userPhone = userPhone;
	}

	public String getUserAddress() {
		return userAddress;
	}

	public void setUserAddress(String userAddress) {
		this.userAddress = userAddress;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	public String getCreationTime() {
		return creationTime;
	}

	public void setCreationTime(String creationTime) {
		this.creationTime = creationTime;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getPetId() {
		return petId;
	}

	public void setPetId(String petId) {
		this.petId = petId;
	}

	@Override
	public String toString() {
		return "个人 [ID=" + userId + ", 密码=" + userPassword + ", 用户姓名=" + userName
				+ ", 手机号=" + userPhone + ", 用户住址=" + userAddress + ", 邮箱=" + userEmail
				+ ", 创建时间=" + creationTime + ", 类型=" + type + ", 宠物ID=" + petId + "]";
	}

}
