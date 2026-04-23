package com.niit.login.service;


public class LoginService {
	public boolean login(String username,String pwd,String type) {
		boolean flage = false;
	if(username.equals("")|| pwd.equals("") || type.equals("")) {
		System.out.println("输入无效，请重新输入");
		flage = false;
	}else {
		if(type.equals("个人")) {
			IndividualServiceImpl impl = new IndividualServiceImpl();
			impl.regist(username, pwd, type);
			flage = true;
		}
		
		if(type.equals("工作人员")) {
			WorkerServiceImpl wimpl = new WorkerServiceImpl();
			wimpl.regist(username, pwd, type);
			flage = true;
		}
		
		if (type.equals("管理员")) {
			AdministratorServiceImpI aimpl = new AdministratorServiceImpI();
			aimpl.regist(username, pwd, type);
			flage = true;
		}
		
	}
	return flage;
}
}


		


