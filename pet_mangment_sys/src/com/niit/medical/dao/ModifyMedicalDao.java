package com.niit.medical.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.niit.common.util.JDBCUtils;
import com.niit.medical.pojo.MedicalPojo;

public class ModifyMedicalDao {
	private Connection conn = JDBCUtils.getConn();
	private String sql = null;
	private int update = 0;

	public boolean modify(MedicalPojo medicalPojo) throws SQLException {
		Statement statement = conn.createStatement();
		sql = "update medical set symptom = '" + medicalPojo.getSymptom() + "',prescribe ='"
				+ medicalPojo.getPrescribe() + "',defrayment='" + medicalPojo.getDefrayment() + "',userName='"
				+ medicalPojo.getUserName() + "'  where petId = '" + medicalPojo.getPetId() + "' ";
		update = statement.executeUpdate(sql);
		JDBCUtils.close(conn, statement, null);
		return update > 0 ? true : false;
	}

	/**
	 * 对症状进行修改
	 *
	 * @param medicalPojo
	 * @return
	 * @throws SQLException
	 */
	public boolean symptomModify(MedicalPojo medicalPojo) throws SQLException {
		Statement statement = conn.createStatement();
		sql = "update medical set symptom = '" + medicalPojo.getSymptom() + "'  where petId = '"
				+ medicalPojo.getPetId() + "' ";
		update = statement.executeUpdate(sql);
		JDBCUtils.close(conn, statement, null);
		return update > 0 ? true : false;
	}

	/**
	 * 对处方进行修改
	 *
	 * @param medicalPojo
	 * @return
	 * @throws SQLException
	 */
	public boolean prescribeModify(MedicalPojo medicalPojo) throws SQLException {
		Statement statement = conn.createStatement();
		sql = "update medical set prescribe = '" + medicalPojo.getPrescribe() + "'  where petId = '"
				+ medicalPojo.getPetId() + "' ";
		update = statement.executeUpdate(sql);
		JDBCUtils.close(conn, statement, null);
		return update > 0 ? true : false;
	}

	/**
	 * 对付钱进行修改
	 *
	 * @param medicalPojo
	 * @return
	 * @throws SQLException
	 */
	public boolean defraymentModify(MedicalPojo medicalPojo) throws SQLException {
		Statement statement = conn.createStatement();
		sql = "update medical set defrayment = '" + medicalPojo.getDefrayment() + "'  where petId = '"
				+ medicalPojo.getPetId() + "' ";
		update = statement.executeUpdate(sql);
		JDBCUtils.close(conn, statement, null);
		return update > 0 ? true : false;
	}

	/**
	 * 对用户id进行修改
	 * 
	 * @param medicalPojo
	 * @return
	 * @throws SQLException
	 */
	public boolean userIdModify(MedicalPojo medicalPojo) throws SQLException {
		Statement statement = conn.createStatement();
		sql = "update medical set userName = '" + medicalPojo.getUserName() + "'  where petId = '"
				+ medicalPojo.getPetId() + "' ";
		update = statement.executeUpdate(sql);
		JDBCUtils.close(conn, statement, null);
		return update > 0 ? true : false;
	}
}
