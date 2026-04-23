package com.niit.login.service;

import java.util.List;
import java.util.Scanner;

import com.niit.login.action.RegistFrame;
import com.niit.login.action.interframe.AdministratorInterFrm;
import com.niit.login.dao.AdministratorImplDao;
import com.niit.login.pojo.AdministratorPojo;

public class AdministratorServiceImpI {
	public void regist(String name, String psw, String type) {
		AdministratorImplDao aimpl = new AdministratorImplDao();
		AdministratorPojo administrator = aimpl.search(name, psw, type);
		if (administrator == null) {
			Scanner scanner = new Scanner(System.in);
			System.out.println("请输入");
			System.out.println("用户ID");
			String id = scanner.nextLine();
			System.out.println("用户密码");
			String password = scanner.nextLine();
			System.out.println("用户姓名");
			String name1 = scanner.nextLine();
			System.out.println("用户手机号");
			String phone = scanner.nextLine();
			System.out.println("用户地址");
			String adress = scanner.nextLine();
			System.out.println("用户邮箱");
			String email = scanner.nextLine();
			System.out.println("用户访问时间");
			String time = scanner.nextLine();
			System.out.println("用户类型");
			String type1 = scanner.nextLine();
			System.out.println("宠物ID");
			String petid = scanner.nextLine();
			AdministratorPojo administrator1 = new AdministratorPojo(id, password, name1, phone, adress, email, time, type1,petid);
			int result = aimpl.insert(administrator1);
			if (result == 1) {
				System.out.println("注册成功");
			} else {
				System.out.println("注册失败");
			}
		} else {
			System.out.println("该用户已存在");
		}
	}

	public void add(AdministratorPojo administrator) {
		AdministratorImplDao aimpl = new AdministratorImplDao();
		RegistFrame registFrame = new RegistFrame();
		AdministratorPojo administrator1 = aimpl.search(administrator.getUserId());
		if (administrator1 == null) {
			int result = aimpl.insert(administrator);
			if (result == 1) {
//				System.out.println("增加成功");
				registFrame.userRegistAdd();
			} else {
//				System.out.println("增加失败");
				registFrame.userRegistFail();
			}
		} else {
			registFrame.userRegistExist();
//			System.out.println("该用户已存在");
		}
	}

	public void revise(AdministratorPojo administrator) {
		AdministratorImplDao aimpl = new AdministratorImplDao();
		AdministratorInterFrm administratorInterFrm = new AdministratorInterFrm();
		AdministratorPojo administrator1 = aimpl.search(administrator.getUserId());
		if (!(administrator1 == null)) {
			int result = aimpl.update(administrator);
			if (result == 1) {
//				System.out.println("修改成功");
				administratorInterFrm.administratorUpdate();
			} else {
//				System.out.println("修改失败");
				administratorInterFrm.administratorUpdateFail();
			}
		} else {
//			System.out.println("该用户不存在");
		}
	}
	
	public void revise1(AdministratorPojo administrator) {
		AdministratorImplDao aimpl = new AdministratorImplDao();
		AdministratorPojo administrator1 = aimpl.search(administrator.getUserId());
		if (!(administrator1 == null)) {
			int result = aimpl.update1(administrator);
			if (result == 1) {
//				System.out.println("修改成功");
			} else {
//				System.out.println("修改失败");
			}
		} else {
//			System.out.println("该用户不存在");
		}
	}

	public void delete(String id) {
		AdministratorImplDao aimpl = new AdministratorImplDao();
		AdministratorInterFrm administratorInterFrm = new AdministratorInterFrm();
		AdministratorPojo administrator1 = aimpl.search(id);
		if (!(administrator1 == null)) {
			int result = aimpl.delete(id);
			if (result == 1) {
//				System.out.println("删除成功");
				administratorInterFrm.administratorDele();
			} else {
//				System.out.println("删除失败");
				administratorInterFrm.administratorDeleFail();
			}
		} else {
//			System.out.println("该用户不存在");
			administratorInterFrm.administratorDeleNot();
		}
	}

	public void search(String id) {
		AdministratorImplDao aimpl = new AdministratorImplDao();
		AdministratorPojo administrator = aimpl.search(id);
		if (administrator != null) {
			System.out.println(administrator);
		} else {
			System.out.println("未找到该用户！");
		}
	}

	public void searchAll() {
		AdministratorImplDao aimpl = new AdministratorImplDao();
		List<AdministratorPojo> administratorlist = aimpl.searchAll();
		for (AdministratorPojo administrator : administratorlist) {
			System.out.println(administrator);
		}
	}
}
