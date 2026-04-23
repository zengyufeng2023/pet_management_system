package com.niit.medical.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.niit.common.util.JDBCUtils;
import com.niit.medical.pojo.MedicalPojo;

public class AddMedicalDao {
    private Connection conn = JDBCUtils.getConn();
    private String sql = null;
    private int update = 0;

    /**
     * 添加所需信息
     *
     * @param medicalPojo
     * @return
     * @throws SQLException
     */
    public boolean add(MedicalPojo medicalPojo) throws SQLException {
        Statement statement = conn.createStatement();
        sql = "insert into medical(petId,clinicTime,symptom,prescribe,defrayment,userName) values" +
                "('" + medicalPojo.getPetId() + "','" + medicalPojo.getClinicTime() + "','" + medicalPojo.getSymptom() +
                "','" + medicalPojo.getPrescribe() + "','" + medicalPojo.getDefrayment() + "','" + medicalPojo.getUserName() + "')";
        update = statement.executeUpdate(sql);
        JDBCUtils.close(conn, statement, null);
        return update > 0 ? true : false;
    }

}
