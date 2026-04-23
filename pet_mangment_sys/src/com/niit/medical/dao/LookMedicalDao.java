package com.niit.medical.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.niit.common.util.JDBCUtils;
import com.niit.medical.pojo.MedicalPojo;


public class LookMedicalDao {
    private Connection conn = JDBCUtils.getConn();
    private ArrayList<MedicalPojo> list = new ArrayList<>();
    private PreparedStatement ps = null;

    /**
     * 管理员，工作人员使用petid进行查找
     *
     * @param petId
     * @return
     */
    public List<MedicalPojo> petIdLook(String petId) {
        try {
            ps = conn.prepareStatement("select * from medical where petId like ?");
            ps.setString(1, "%" + petId + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new MedicalPojo(rs.getInt("medicalId"),
                        rs.getString("petId"),
                        rs.getString("clinicTime"),
                        rs.getString("symptom"),
                        rs.getString("prescribe"),
                        rs.getString("defrayment"),
                        rs.getString("userName")));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            JDBCUtils.close(conn, ps, null);
        }
        return list;
    }

    /**
     * 管理员，工作人员使用症状进行查找
     *
     * @param symptom
     * @return
     */
    public List<MedicalPojo> medicalIdLook(String medicalId) {
        try {
            ps = conn.prepareStatement("select * from medical where medicalId like ?");
            ps.setString(1, "%" + medicalId + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new MedicalPojo(rs.getInt("medicalId"),
                        rs.getString("petId"),
                        rs.getString("clinicTime"),
                        rs.getString("symptom"),
                        rs.getString("prescribe"),
                        rs.getString("defrayment"),
                        rs.getString("userName")));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            JDBCUtils.close(conn, ps, null);
        }
        return list;
    }

    /**
     * 管理员，工作人员使用创建时间进行查找
     *
     * @param clinicTime
     * @return
     */
    public List<MedicalPojo> clinicTimeLook(String clinicTime) {
        try {
            ps = conn.prepareStatement("select * from medical where clinicTime like ?");
            ps.setString(1, "%" + clinicTime + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new MedicalPojo(rs.getInt("medicalId"),
                        rs.getString("petId"),
                        rs.getString("clinicTime"),
                        rs.getString("symptom"),
                        rs.getString("prescribe"),
                        rs.getString("defrayment"),
                        rs.getString("userName")));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            JDBCUtils.close(conn, ps, null);
        }
        return list;
    }

    /**
     * 个人用户使用petId进行查找
     *
     * @param petId
     * @param userId
     * @return
     */
    public List<MedicalPojo> petIdLook1(String petId, String userName) {
        try {
            ps = conn.prepareStatement("select * from medical where petId like ? and userName = ?");
            ps.setString(1, "%" + petId + "%");
            ps.setString(2, userName);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new MedicalPojo(rs.getInt("medicalId"),
                        rs.getString("petId"),
                        rs.getString("clinicTime"),
                        rs.getString("symptom"),
                        rs.getString("prescribe"),
                        rs.getString("defrayment"),
                        rs.getString("userName")));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            JDBCUtils.close(conn, ps, null);
        }
        return list;
    }

    /**
     * 个人用户使用症状进行查找
     *
     * @param symptom
     * @param userId
     * @return
     */
    public List<MedicalPojo> symptomLook1(String symptom, String userName) {
        try {
            ps = conn.prepareStatement("select * from medical where symptom like ? and userName = ?");
            ps.setString(1, "%" + symptom + "%");
            ps.setString(2, userName);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new MedicalPojo(rs.getInt("medicalId"),
                        rs.getString("petId"),
                        rs.getString("clinicTime"),
                        rs.getString("symptom"),
                        rs.getString("prescribe"),
                        rs.getString("defrayment"),
                        rs.getString("userName")));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            JDBCUtils.close(conn, ps, null);
        }
        return list;
    }

    /**
     * 个人用户使用创建时间进行查找
     *
     * @param clinicTime
     * @param userId
     * @return
     */
    public List<MedicalPojo> clinicTimeLook1(String clinicTime, String userName) {
        try {
            ps = conn.prepareStatement("select * from medical where clinicTime like ? and userName = ?");
            ps.setString(1, "%" + clinicTime + "%");
            ps.setString(2, userName);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new MedicalPojo(rs.getInt("medicalId"),
                        rs.getString("petId"),
                        rs.getString("clinicTime"),
                        rs.getString("symptom"),
                        rs.getString("prescribe"),
                        rs.getString("defrayment"),
                        rs.getString("userName")));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            JDBCUtils.close(conn, ps, null);
        }
        return list;
    }

}
