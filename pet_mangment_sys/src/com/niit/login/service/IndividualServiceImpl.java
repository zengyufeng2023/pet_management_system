package com.niit.login.service;

import java.util.List;
import java.util.Scanner;

import com.niit.login.action.RegistFrame;
import com.niit.login.action.interframe.IndividualInterFrm;
import com.niit.login.action.interframe.UserAddInterFrm;
import com.niit.login.dao.IndividualImplDao;
import com.niit.login.pojo.IndividualPojo;
/**
 * 登录/注册
 * 
 * @author DELL
 *
 */
public class IndividualServiceImpl {
	/**
	 * 
	 * @param username
	 * @param pwd
	 */

	public void regist(String name, String psw, String type) {
		IndividualImplDao impl = new IndividualImplDao();
		IndividualPojo individual = impl.search(name, psw, type);
		if (individual == null) {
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
			IndividualPojo individual1 = new IndividualPojo(id, password, name1, phone, adress, email, time, type1,petid);
			int result = impl.insert(individual1);
			if (result == 1) {
				System.out.println("注册成功");
			} else {
				System.out.println("注册失败");
			}
		} else {
			System.out.println("该用户已存在");
		}
	}

	public void add(IndividualPojo individual) {
		IndividualImplDao impl = new IndividualImplDao();
		UserAddInterFrm userAddInterFrm = new UserAddInterFrm();
		IndividualPojo individual1 = impl.search(individual.getUserId());
		if (individual1 == null) {
			int result = impl.insert(individual);
			if (result == 1) {
//				System.out.println("增加成功");
				userAddInterFrm.add();
			} else {
//				System.out.println("增加失败");
				userAddInterFrm.addFail();
			}
		} else {
//			System.out.println("该用户已存在");
			userAddInterFrm.addExist();
		}
	}
	
	public void add1(IndividualPojo individual) {
		IndividualImplDao impl = new IndividualImplDao();
		RegistFrame registFrame = new RegistFrame();
		IndividualPojo individual1 = impl.search(individual.getUserId());
		if (individual1 == null) {
			int result = impl.insert(individual);
			if (result == 1) {
//				System.out.println("增加成功");
				registFrame.userRegistAdd();
			} else {
//				System.out.println("增加失败");
				registFrame.userRegistFail();
			}
		} else {
//			System.out.println("该用户已存在");
			registFrame.userRegistExist();
		}
	}

	public void revise(IndividualPojo individual) {
		IndividualImplDao impl = new IndividualImplDao();
		IndividualInterFrm userSearchInterFrm = new IndividualInterFrm();
		IndividualPojo individual1 = impl.search(individual.getUserId());
		if (!(individual1 == null)) {
			int result = impl.update(individual);
			if (result == 1) {
//				System.out.println("修改成功");
				userSearchInterFrm.userUpdate();
			} else {
//				System.out.println("修改失败");
				userSearchInterFrm.userUpdateFail();
			}
		} else {
//			System.out.println("该用户不存在");
		}
	}
	
	public void revise1(IndividualPojo individual) {
		IndividualImplDao impl = new IndividualImplDao();
		IndividualPojo individual1 = impl.search(individual.getUserId());
		if (!(individual1 == null)) {
			int result = impl.update1(individual);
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
		IndividualImplDao impl = new IndividualImplDao();
		IndividualPojo individual1 = impl.search(id);
		IndividualInterFrm userSearchInterFrm = new IndividualInterFrm();
		if (!(individual1 == null)) {
			int result = impl.delete(id);
			if (result == 1) {
//				System.out.println("删除成功");
				userSearchInterFrm.userDele();
			} else {
//				System.out.println("删除失败");
				userSearchInterFrm.userDeleFail();
			}
		} else {
//			System.out.println("该用户不存在");
			userSearchInterFrm.userDeleNot();
		}
	}

	public void search(String id) {
		IndividualImplDao impl = new IndividualImplDao();
		IndividualPojo individual = impl.search(id);
		if (individual != null) {
			System.out.println(individual);
		} else {
			System.out.println("未找到该用户！");
		}
	}

	public void searchAll() {
		IndividualImplDao impl = new IndividualImplDao();
		List<IndividualPojo> individuallist = impl.searchAll();
		for (IndividualPojo individual : individuallist) {
			System.out.println(individual);
		}
	}
}
