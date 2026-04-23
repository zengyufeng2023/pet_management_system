package com.niit.medical;

import com.niit.medical.action.AdministratorMedicalInterFrame;
import com.niit.medical.action.IndividualMedicalInterFrame;

public class UserTypeSrevice {
    public void userType(String userId,String type){
        if (type.equals("个人用户")) {
        	IndividualMedicalInterFrame lookMedicalFrame1 = new IndividualMedicalInterFrame(userId, type);
        	lookMedicalFrame1.setVisible(true);
        } else {
        	AdministratorMedicalInterFrame administratorMedicalFrame = new AdministratorMedicalInterFrame();
//        	medicalFrame.setVisible(true);
        }
    }
}
