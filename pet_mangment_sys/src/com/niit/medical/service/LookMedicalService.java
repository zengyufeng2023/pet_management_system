package com.niit.medical.service;

import java.util.List;

import com.niit.medical.dao.LookMedicalDao;
import com.niit.medical.pojo.MedicalPojo;

public class LookMedicalService {

	/**
	 * 管理员，工作人员使用petid进行查看
	 *
	 * @param petId
	 * @return
	 */
	public List<MedicalPojo> petIdLook(String petId) {
		LookMedicalDao lookMedical = new LookMedicalDao();
//          进行匹配
		List<MedicalPojo> look = lookMedical.petIdLook(petId);
		return look;
	}

	/**
	 * 管理员，工作人员使用序号进行查看
	 *
	 * @param symptom
	 * @return
	 */
	public List<MedicalPojo> medicalIdLook(String medicalId) {
		LookMedicalDao lookMedical = new LookMedicalDao();
		List<MedicalPojo> look = lookMedical.medicalIdLook(medicalId);
		return look;
	}

	/**
	 * 管理员，工作人员使用创建时间进行查看
	 *
	 * @param clinicTime
	 * @return
	 */
	public List<MedicalPojo> clinicTimeLook(String clinicTime) {
		LookMedicalDao lookMedical = new LookMedicalDao();
		List<MedicalPojo> look = lookMedical.clinicTimeLook(clinicTime);
		return look;
	}

	/**
	 * 个人用户使用petId进行查看
	 *
	 * @param petId
	 * @param userId
	 * @param type
	 * @return
	 */
	public List<MedicalPojo> petIdLook1(String petId, String userId, String type) {
		LookMedicalDao lookMedical = new LookMedicalDao();
		List<MedicalPojo> look = lookMedical.petIdLook1(petId, userId);
		return look;
	}

	/**
	 * 个人用户使用症状进行查看
	 *
	 * @param symptom
	 * @param userId
	 * @param type
	 * @return
	 */
	public List<MedicalPojo> symptomLook1(String symptom, String userId, String type) {
		LookMedicalDao lookMedical = new LookMedicalDao();
		List<MedicalPojo> look = lookMedical.symptomLook1(symptom, userId);
		return look;
	}

	/**
	 * 个人用户使用创建时间进行查看
	 *
	 * @param clinicTime
	 * @param userId
	 * @param type
	 * @return
	 */
	public List<MedicalPojo> clinicTimeLook1(String clinicTime, String userId, String type) {
		LookMedicalDao lookMedical = new LookMedicalDao();
		List<MedicalPojo> look = lookMedical.clinicTimeLook1(clinicTime, userId);
		return look;
	}
}
