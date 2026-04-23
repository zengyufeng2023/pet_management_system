package com.niit.medical.service;

import java.sql.SQLException;
import java.util.List;

import javax.swing.JOptionPane;

import com.niit.common.util.StrUtil;
import com.niit.medical.action.AdministratorMedicalInterFrame;
import com.niit.medical.dao.DeleteMedicalDao;
import com.niit.medical.pojo.MedicalPojo;

public class DeleteMedicalService {
	private boolean delete = false;
	private AdministratorMedicalInterFrame administratorMedicalFrame = new AdministratorMedicalInterFrame();

	/**
	 * 使用petid进行删除
	 *
	 * @param petId
	 * @return
	 */
	public List<MedicalPojo> petIdDelete(String petId) {
		if (StrUtil.isEmpty(petId)) {
			administratorMedicalFrame.judgmentPetId();
			return null;
		}
		try {
			DeleteMedicalDao medicalDelete = new DeleteMedicalDao();
			delete = medicalDelete.petIdDelete(new MedicalPojo(petId, null, null, null, null, null));
			if (delete) {
				administratorMedicalFrame.deleteSuccesss();
			} else {
				administratorMedicalFrame.deleteFail();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		return null;
	}

	/**
	 * 使用序号进行删除
	 *
	 * @param symptom
	 * @return
	 */
	public List<MedicalPojo> medicalIdDelete(int medicalId) {
		if (StrUtil.isEmpty(String.valueOf(medicalId))) {
			administratorMedicalFrame.judgmentMedicalId();
			return null;
		}
		try {
			DeleteMedicalDao medicalDelete = new DeleteMedicalDao();
			delete = medicalDelete.symptomDelete(new MedicalPojo(medicalId, null, null, null, null, null,null));
			if (delete) {
				administratorMedicalFrame.deleteSuccesss();
			} else {
				administratorMedicalFrame.deleteFail();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		return null;
	}

	/**
	 * 使用创建时间进行删除
	 *
	 * @param clinicTime
	 * @return
	 */
	public List<MedicalPojo> clinicTimeDelete(String clinicTime) {
		if (StrUtil.isEmpty(clinicTime)) {
			administratorMedicalFrame.judgmentClinicTime();
			return null;
		}
		try {
			DeleteMedicalDao medicalDelete = new DeleteMedicalDao();
			delete = medicalDelete.clinicTimeDelete(new MedicalPojo(null, clinicTime, null, null, null, null));
			if (delete) {
				administratorMedicalFrame.deleteSuccesss();
			} else {
				administratorMedicalFrame.deleteFail();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		return null;
	}
}
