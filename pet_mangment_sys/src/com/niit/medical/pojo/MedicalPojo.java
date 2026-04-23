package com.niit.medical.pojo;

public class MedicalPojo {
    private int medicalId;
    private String petId;
    private String clinicTime;
    private String symptom;
    private String prescribe;
    private String defrayment;
    private String userName;
    private String judgment;
    


    public MedicalPojo() {

    }

    public MedicalPojo(String judgment) {
		super();
		this.judgment = judgment;
	}

	public String getJudgment() {
		return judgment;
	}

	public void setJudgment(String judgment) {
		this.judgment = judgment;
	}

	//  不需要改动表中的数据
    public MedicalPojo(int medicalId, String petId, String clinicTime, String symptom, String prescribe,
                       String defrayment, String userName) {
        this.medicalId = medicalId;
        this.petId = petId;
        this.clinicTime = clinicTime;
        this.symptom = symptom;
        this.prescribe = prescribe;
        this.defrayment = defrayment;
        this.userName = userName;
    }

    //  需要改动表中的数据
    public MedicalPojo(String petId, String clinicTime, String symptom, String prescribe, String defrayment, String userName) {
        this.petId = petId;
        this.clinicTime = clinicTime;
        this.symptom = symptom;
        this.prescribe = prescribe;
        this.defrayment = defrayment;
        this.userName = userName;
    }

    public int getMedicalId() {
        return medicalId;
    }

    public void setMedicalId(int medicalId) {
        this.medicalId = medicalId;
    }

    public String getPetId() {
        return petId;
    }

    public void setPetId(String petId) {
        this.petId = petId;
    }


    public String getClinicTime() {
        return clinicTime;
    }

    public void setClinicTime(String clinicTime) {
        this.clinicTime = clinicTime;
    }

    public String getSymptom() {
        return symptom;
    }

    public void setSymptom(String symptom) {
        this.symptom = symptom;
    }

    public String getPrescribe() {
        return prescribe;
    }

    public void setPrescribe(String prescribe) {
        this.prescribe = prescribe;
    }

    public String getDefrayment() {
        return defrayment;
    }

    public void setDefrayment(String defrayment) {
        this.defrayment = defrayment;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }


}
