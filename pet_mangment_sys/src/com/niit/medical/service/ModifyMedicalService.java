package com.niit.medical.service;

import java.sql.SQLException;
import java.util.List;

import com.niit.common.util.StrUtil;
import com.niit.login.pojo.AdministratorPojo;
import com.niit.login.pojo.IndividualPojo;
import com.niit.login.pojo.WorkerPojo;
import com.niit.medical.action.AdministratorMedicalInterFrame;
import com.niit.medical.dao.ModifyMedicalDao;
import com.niit.medical.dao.UserNameDao;
import com.niit.medical.pojo.MedicalPojo;

public class ModifyMedicalService {

	private boolean modify = false;
	private AdministratorMedicalInterFrame administratorMedicalFrame = new AdministratorMedicalInterFrame();

	
	public List<MedicalPojo> modify(String petId, String symptom,String prescribe, String defrayment,String userName) {
		if (StrUtil.isEmpty(petId)) {
			administratorMedicalFrame.judgmentPetId();
			return null;
		}
		if (StrUtil.isEmpty(symptom)) {
			administratorMedicalFrame.judgmentSymptom();
			return null;
		}
		UserNameDao userNameDao = new UserNameDao();
		List<AdministratorPojo> adminLook = userNameDao.adminLook(userName);
		boolean admin = adminLook.isEmpty();
		List<WorkerPojo> workerLook = userNameDao.workerLook(userName);
		boolean worker = workerLook.isEmpty();
		List<IndividualPojo> individualLook = userNameDao.individualLook(userName);
		boolean individual = individualLook.isEmpty();
		if (admin == true && worker == true && individual == true) {
			administratorMedicalFrame.userNameExist();
			return null;
		}
		try {
			ModifyMedicalDao modifyMedical = new ModifyMedicalDao();
			modify = modifyMedical.modify(new MedicalPojo(petId, null, symptom, prescribe, defrayment, userName));
			if (modify) {
				administratorMedicalFrame.modifySuccesss();
			} else {
				administratorMedicalFrame.modifyFail();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		return null;
	}
	
	
	
}
