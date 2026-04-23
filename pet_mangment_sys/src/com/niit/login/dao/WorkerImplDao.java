package com.niit.login.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.niit.common.util.DaoUtils;
import com.niit.common.util.JDBCUtils;
import com.niit.common.util.StrUtil;
import com.niit.login.pojo.IndividualPojo;
import com.niit.login.pojo.WorkerPojo;
import com.niit.login.pojo.WorkerPojo;

public class WorkerImplDao {
	DaoUtils daoUtils = new DaoUtils();

	public int insert(WorkerPojo worker) {

		String sql = "insert into worker(userId,userPassword,userName,"
				+ "userPhone,userAddress,userEmail,creationTime,type,petId) values(?,?,?,?,?,?,?,?,?);";
		Object[] args = { worker.getUserId(), worker.getUserPassword(), worker.getUserName(), worker.getUserPhone(),
				worker.getUserAddress(), worker.getUserEmail(), worker.getCreationTime(), worker.getType(),worker.getPetId() };
		return daoUtils.method(sql, args);

	}

	public int update(WorkerPojo worker) {

		String sql = "update worker set userPassword=?,userName=?,userPhone=?,"
				+ "userAddress=?,userEmail=?,creationTime=?,type=?,petId=? where userId=?";
		Object[] args = { worker.getUserPassword(), worker.getUserName(), worker.getUserPhone(),
				worker.getUserAddress(), worker.getUserEmail(), worker.getCreationTime(), worker.getType(),worker.getPetId(),
				worker.getUserId() };
		return daoUtils.method(sql, args);

	}
	
	public int update1(WorkerPojo worker) {

		String sql = "update worker set userPassword=?,userName=?,userPhone=?,"
				+ "userAddress=?,userEmail=?,petId=? where userId=?";
		Object[] args = { worker.getUserPassword(), worker.getUserName(), worker.getUserPhone(),
				worker.getUserAddress(), worker.getUserEmail(),worker.getPetId(),worker.getUserId() };
		return daoUtils.method(sql, args);

	}

	public int delete(String userId) {

		String sql = "delete from worker where userId = ?";
		return daoUtils.method(sql, userId);

	}

	public WorkerPojo search(String userId) {
		Connection conn = null;
		PreparedStatement preparedStatement = null;
		ResultSet rs = null;
		WorkerPojo worker = null;
		String sql = "select * from worker where userId =?";
		try {
			conn = JDBCUtils.getConn();
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, userId);
			rs = preparedStatement.executeQuery();
			if (rs.next()) {
				String pid = rs.getString("userId");
				String pwd = rs.getString("userPassword");
				String name = rs.getString("userName");
				String phone = rs.getString("userPhone");
				String address = rs.getString("userAddress");
				String email = rs.getString("userEmail");
				String time = rs.getString("creationTime");
				String type = rs.getString("type");
				String petid = rs.getString("petId");
				worker = new WorkerPojo(pid, pwd, name, phone, address, email, time, type,petid);
			}
			return worker;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			JDBCUtils.close(conn, preparedStatement, rs);
		}
		return null;

	}

	public List<WorkerPojo> searchAll() {
		Connection conn = null;
		PreparedStatement preparedStatement = null;
		ResultSet rs = null;
		WorkerPojo worker = null;
		List<WorkerPojo> list = new ArrayList<>();
		String sql = "select * from worker";
		try {
			conn = JDBCUtils.getConn();
			preparedStatement = conn.prepareStatement(sql);
			rs = preparedStatement.executeQuery();
			while (rs.next()) {
				String pid = rs.getString("userId");
				String pwd = rs.getString("userPassword");
				String name = rs.getString("userName");
				String phone = rs.getString("userPhone");
				String address = rs.getString("userAddress");
				String email = rs.getString("userEmail");
				String time = rs.getString("creationTime");
				String type = rs.getString("type");
				String petid = rs.getString("petId");
				worker = new WorkerPojo(pid, pwd, name, phone, address, email, time, type,petid);
				list.add(worker);
			}
			return list;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			JDBCUtils.close(conn, preparedStatement, rs);
		}
		return null;

	}

	public WorkerPojo search(String userName, String userPassword, String type) {
		Connection conn = null;
		PreparedStatement preparedStatement = null;
		ResultSet rs = null;
		WorkerPojo worker = null;
		String sql = "select * from worker where userName =? and userPassword=? and type=?";
		try {
			conn = JDBCUtils.getConn();
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, userName);
			preparedStatement.setString(2, userPassword);
			preparedStatement.setString(3, type);
			rs = preparedStatement.executeQuery();
			if (rs.next()) {
				String pid = rs.getString("userId");
				String pwd = rs.getString("userPassword");
				String name = rs.getString("userName");
				String phone = rs.getString("userPhone");
				String address = rs.getString("userAddress");
				String email = rs.getString("userEmail");
				String time = rs.getString("creationTime");
				String ptype = rs.getString("type");
				String petid = rs.getString("petId");
				worker = new WorkerPojo(pid, pwd, name, phone, address, email, time, ptype,petid);
			}
			return worker;
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			JDBCUtils.close(conn, preparedStatement, rs);
		}
		return null;

	}
	
	public WorkerPojo search(String userName, String userPassword) {
		Connection conn = null;
		PreparedStatement preparedStatement = null;
		ResultSet rs = null;
		WorkerPojo worker = null;
		String sql = "select * from worker where userName =? and userPassword=?";
		try {
			conn = JDBCUtils.getConn();
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, userName);
			preparedStatement.setString(2, userPassword);
			rs = preparedStatement.executeQuery();
			if (rs.next()) {
				String pid = rs.getString("userId");
				String pwd = rs.getString("userPassword");
				String name = rs.getString("userName");
				String phone = rs.getString("userPhone");
				String address = rs.getString("userAddress");
				String email = rs.getString("userEmail");
				String time = rs.getString("creationTime");
				String ptype = rs.getString("type");
				String petid = rs.getString("petId");
				worker = new WorkerPojo(pid, pwd, name, phone, address, email, time, ptype,petid);
			}
			return worker;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			JDBCUtils.close(conn, preparedStatement, rs);
		}
		return null;

	}
	
	public ResultSet list(WorkerPojo worker) throws SQLException {
		Connection conn = null;
		conn = JDBCUtils.getConn();
		StringBuffer sb = new StringBuffer("select * from worker");
		if(StrUtil.isNotEmpty(worker.getUserId())) {
			sb.append(" and userId like '%"+worker.getUserId()+"%'");
		}
		PreparedStatement preparedStatement = conn.prepareStatement(sb.toString().replaceFirst("and", "where"));
		return preparedStatement.executeQuery();
	}
}
