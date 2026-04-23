package com.niit.petmanagement.service;

import java.sql.SQLException;
import java.util.List;

import com.niit.petmanagement.dao.PetDao;
import com.niit.petmanagement.pojo.PetVOPojo;

public class PetService {

	private static PetDao pd = new PetDao();
	private static PetVOPojo petVO = new PetVOPojo();

	public void addPet(PetVOPojo vo) {
		PetDao dao = new PetDao();
//		System.out.println("添加宠物成功！");
		try {
			dao.addpet(vo);
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public void modifyPet(PetVOPojo vo) {
		int result = pd.modifyPet(vo);
		if (result == 1) {
//			System.out.println("修改宠物成功！");
		} else {
//			System.out.println("修改宠物失败！");
		}

	}

	public void listPet(String id) {
		PetDao dao = new PetDao();
		List<PetVOPojo> list = dao.listPet(id);
		if (list.isEmpty()) {
//			System.out.println("查询宠物失败！");
		} else {
//			System.out.println("查询宠物成功！");
		}
	}
	

	public void deletePet(String id) {
		int result = pd.deletePet(id);
		if (result == 1) {
//			System.out.println("删除宠物成功！");
		} else {
//			System.out.println("删除宠物失败！");
		}
	}

	public void listpet1() {
		PetDao dao = new PetDao();
		List<PetVOPojo> list = dao.listPet1();

	}
}
