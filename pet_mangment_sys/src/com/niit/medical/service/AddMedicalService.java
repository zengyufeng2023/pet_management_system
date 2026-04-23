package com.niit.medical.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import com.niit.common.util.StrUtil;
import com.niit.login.action.outerframe.AdministratorMainFrame;
import com.niit.login.dao.AdministratorImplDao;
import com.niit.login.pojo.AdministratorPojo;
import com.niit.login.pojo.IndividualPojo;
import com.niit.login.pojo.WorkerPojo;
import com.niit.medical.action.AdministratorMedicalInterFrame;
import com.niit.medical.dao.AddMedicalDao;
import com.niit.medical.dao.UserNameDao;
import com.niit.medical.pojo.MedicalPojo;
import com.niit.petmanagement.dao.PetDao;
import com.niit.petmanagement.pojo.PetVOPojo;

public class AddMedicalService {

	public List<MedicalPojo> add(String petId, String clinicTime, String symptom, String prescribe, String defrayment,
			String userName) {
		AdministratorMedicalInterFrame administratorMedicalFrame = new AdministratorMedicalInterFrame();
		if (StrUtil.isEmpty(petId)) {
			administratorMedicalFrame.judgmentPetId();
			return null;
		}
		if (StrUtil.isEmpty(symptom)) {
			administratorMedicalFrame.judgmentSymptom();
			return null;
		}
		if (StrUtil.isEmpty(prescribe)) {
			administratorMedicalFrame.judgmentPrescribe();
			return null;
		}
		if (StrUtil.isEmpty(defrayment)) {
			administratorMedicalFrame.judgmentDefrayment();
			return null;
		}
		if (StrUtil.isEmpty(userName)) {
			administratorMedicalFrame.judgmentUserId();
			return null;
		}
//		判断宠物id是否存在
		PetDao petDao = new PetDao();
		List<PetVOPojo> listPet = petDao.listPet(petId);
		boolean pet = listPet.isEmpty();
//		判断用户名是否存在
		UserNameDao userNameDao = new UserNameDao();
		List<AdministratorPojo> adminLook = userNameDao.adminLook(userName);
		boolean admin = adminLook.isEmpty();
		List<WorkerPojo> workerLook = userNameDao.workerLook(userName);
		boolean worker = workerLook.isEmpty();
		List<IndividualPojo> individualLook = userNameDao.individualLook(userName);
		boolean individual = individualLook.isEmpty();
		if (pet || (admin && worker && individual)) {
			if (pet == true) {
				administratorMedicalFrame.petIdExist();
			}
			if (admin == true || worker == true || individual == true) {
				administratorMedicalFrame.userNameExist();
			}
			return null;
		} else {
			try {
				AddMedicalDao addDao = new AddMedicalDao();
				boolean add = addDao.add(new MedicalPojo(petId, clinicTime, symptom, prescribe, defrayment, userName));
				if (add) {
					administratorMedicalFrame.addSuccesss();
				} else {
					administratorMedicalFrame.addFail();
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
		}
		return null;
	}

}
