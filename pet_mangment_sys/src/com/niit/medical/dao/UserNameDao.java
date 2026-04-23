package com.niit.medical.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.niit.common.util.JDBCUtils;
import com.niit.login.pojo.AdministratorPojo;
import com.niit.login.pojo.IndividualPojo;
import com.niit.login.pojo.WorkerPojo;
import com.niit.medical.pojo.MedicalPojo;

public class UserNameDao {
	private Connection conn = JDBCUtils.getConn();
	private PreparedStatement ps = null;

	/**
	 * 判断是否存在改用户 管理员
	 *
	 * @param userName
	 * @return
	 */
	public List<AdministratorPojo> adminLook(String userName) {
		ArrayList<AdministratorPojo> list = new ArrayList<>();
		try {
			ps = conn.prepareStatement("select * from administrator where userName = ?");
			ps.setString(1, userName);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				list.add(new AdministratorPojo(rs.getString("userId"), rs.getString("userPassword"),
						rs.getString("userName"), rs.getString("userPhone"), rs.getString("userAddress"),
						rs.getString("userEmail"), rs.getString("creationTime"), rs.getString("type"),
						rs.getString("petId")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} 
//		finally {
//			JDBCUtils.close(conn, ps, null);
//		}
		return list;

	}

	/**
	 * 工作人员
	 * 
	 * @param userName
	 * @return
	 */
	public List<WorkerPojo> workerLook(String userName) {

		ArrayList<WorkerPojo> list = new ArrayList<>();
		try {
			ps = conn.prepareStatement("select * from worker where userName = ?");
			ps.setString(1, userName);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				list.add(new WorkerPojo(rs.getString("userId"), rs.getString("userPassword"), rs.getString("userName"),
						rs.getString("userPhone"), rs.getString("userAddress"), rs.getString("userEmail"),
						rs.getString("creationTime"), rs.getString("type"), rs.getString("petId")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} 
//		finally {
//			JDBCUtils.close(conn, ps, null);
//		}
		return list;
	}

	/**
	 * 个人
	 * 
	 * @param userName
	 * @return
	 */
	public List<IndividualPojo> individualLook(String userName) {

		ArrayList<IndividualPojo> list = new ArrayList<>();
		try {
			ps = conn.prepareStatement("select * from individual where userName = ?");
			ps.setString(1, userName);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				list.add(new IndividualPojo(rs.getString("userId"), rs.getString("userPassword"), rs.getString("userName"),
						rs.getString("userPhone"), rs.getString("userAddress"), rs.getString("userEmail"),
						rs.getString("creationTime"), rs.getString("type"), rs.getString("petId")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			JDBCUtils.close(conn, ps, null);
		}
		return list;

	}

}
