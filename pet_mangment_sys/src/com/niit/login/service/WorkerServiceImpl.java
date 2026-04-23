package com.niit.login.service;

import java.util.List;
import java.util.Scanner;

import com.niit.login.action.RegistFrame;
import com.niit.login.action.interframe.UserAddInterFrm;
import com.niit.login.action.interframe.WorkerInterFrm;
import com.niit.login.dao.WorkerImplDao;
import com.niit.login.pojo.WorkerPojo;

/**
 * 登录/注册
 * 
 * @author DELL
 *
 */
public class WorkerServiceImpl {
	/**
	 * 
	 * @param username
	 * @param pwd
	 */

	public void regist(String name, String psw, String type) {
		WorkerImplDao wimpl = new WorkerImplDao();
		WorkerPojo worker = wimpl.search(name, psw, type);
		if (worker == null) {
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
			WorkerPojo worker1 = new WorkerPojo(id, password, name1, phone, adress, email, time, type1,petid);
			int result = wimpl.insert(worker1);
			if (result == 1) {
				System.out.println("注册成功");
			} else {
				System.out.println("注册失败");
			}
		} else {
			System.out.println("该用户已存在");
		}
	}

	public void add(WorkerPojo worker) {
		WorkerImplDao wimpl = new WorkerImplDao();
		UserAddInterFrm userAddInterFrm = new UserAddInterFrm();
		WorkerPojo Worker1 = wimpl.search(worker.getUserId());
		if (Worker1 == null) {
			int result = wimpl.insert(worker);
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
	
	public void add1(WorkerPojo worker) {
		WorkerImplDao wimpl = new WorkerImplDao();
		RegistFrame registFrame = new RegistFrame();
		WorkerPojo Worker1 = wimpl.search(worker.getUserId());
		if (Worker1 == null) {
			int result = wimpl.insert(worker);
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

	public void revise(WorkerPojo worker) {
		WorkerImplDao wimpl = new WorkerImplDao();
		WorkerInterFrm workerInterFrm = new WorkerInterFrm();
		WorkerPojo worker1 = wimpl.search(worker.getUserId());
		if (!(worker1 == null)) {
			int result = wimpl.update(worker);
			if (result == 1) {
				workerInterFrm.workerUpdate();
//				System.out.println("修改成功");
			} else {
				workerInterFrm.workerUpdateFail();
//				System.out.println("修改失败");
			}
		} else {
//			System.out.println("该用户不存在");
		}
	}
	
	public void revise1(WorkerPojo worker) {
		WorkerImplDao wimpl = new WorkerImplDao();
		WorkerPojo worker1 = wimpl.search(worker.getUserId());
		if (!(worker1 == null)) {
			int result = wimpl.update1(worker);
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
		WorkerImplDao wimpl = new WorkerImplDao();
		WorkerInterFrm workerInterFrm = new WorkerInterFrm();
		WorkerPojo worker1 = wimpl.search(id);
		if (!(worker1 == null)) {
			int result = wimpl.delete(id);
			if (result == 1) {
//				System.out.println("删除成功");
				workerInterFrm.workerDele();
			} else {
//				System.out.println("删除失败");
				workerInterFrm.workerDeleFail();
			}
		} else {
//			System.out.println("该用户不存在");
			workerInterFrm.workerDeleNot();
		}
	}

	public void search(String id) {
		WorkerImplDao wimpl = new WorkerImplDao();
		WorkerPojo worker = wimpl.search(id);
		if (worker != null) {
			System.out.println(worker);
		} else {
//			System.out.println("未找到该用户！");
		}
	}

	public void searchAll() {
		WorkerImplDao wimpl = new WorkerImplDao();
		List<WorkerPojo> workerlist = wimpl.searchAll();
		for (WorkerPojo worker : workerlist) {
			System.out.println(worker);
		}
	}
}
