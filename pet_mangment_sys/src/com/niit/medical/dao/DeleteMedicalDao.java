package com.niit.medical.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.niit.common.util.JDBCUtils;
import com.niit.medical.pojo.MedicalPojo;

public class DeleteMedicalDao {
    private Connection conn = JDBCUtils.getConn();
    private String sql = null;
    private int update = 0;

    /**
     * 使用宠物id进行删除
     *
     * @param medicalPojo
     * @return
     * @throws SQLException
     */
    public boolean petIdDelete(MedicalPojo medicalPojo) throws SQLException {
        Statement statement = conn.createStatement();
        sql = "delete from medical where petId = '" + medicalPojo.getPetId() + "'";
        update = statement.executeUpdate(sql);
        JDBCUtils.close(conn, statement, null);
        return update > 0 ? true : false;
    }

    /**
     * 使用序号进行删除
     *
     * @param medicalPojo
     * @return
     * @throws SQLException
     */
    public boolean symptomDelete(MedicalPojo medicalPojo) throws SQLException {
        Statement statement = conn.createStatement();
        sql = "delete from medical where medicalId = '" + medicalPojo.getMedicalId() + "'";
        update = statement.executeUpdate(sql);
        JDBCUtils.close(conn, statement, null);
        return update > 0 ? true : false;
    }

    /**
     * 使用创建时间进行删除
     *
     * @param medicalPojo
     * @return
     * @throws SQLException
     */
    public boolean clinicTimeDelete(MedicalPojo medicalPojo) throws SQLException {
        Statement statement = conn.createStatement();
        sql = "delete from medical where clinicTime = '" + medicalPojo.getClinicTime() + "'";
        update = statement.executeUpdate(sql);
        JDBCUtils.close(conn, statement, null);
        return update > 0 ? true : false;
    }
}
