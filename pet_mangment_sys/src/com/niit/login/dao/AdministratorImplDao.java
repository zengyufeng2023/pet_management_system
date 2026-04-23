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
import com.niit.login.pojo.AdministratorPojo;
import com.niit.login.pojo.IndividualPojo;
import com.niit.login.pojo.AdministratorPojo;

public class AdministratorImplDao {
	DaoUtils daoUtils = new DaoUtils();

	public int insert(AdministratorPojo administrator) {

		String sql = "insert into administrator(userId,userPassword,userName,"
				+ "userPhone,userAddress,userEmail,creationTime,type,petId) values(?,?,?,?,?,?,?,?,?);";
		Object[] args = { administrator.getUserId(), administrator.getUserPassword(), administrator.getUserName(),
				administrator.getUserPhone(), administrator.getUserAddress(), administrator.getUserEmail(),
				administrator.getCreationTime(), administrator.getType() ,administrator.getPetId()};
		return daoUtils.method(sql, args);

	}

	public int update(AdministratorPojo administrator) {

		String sql = "update administrator set userPassword=?,userName=?,userPhone=?,"
				+ "userAddress=?,userEmail=?,creationTime=?,type=?,petId=? where userId=?";
		Object[] args = { administrator.getUserPassword(), administrator.getUserName(), administrator.getUserPhone(),
				administrator.getUserAddress(), administrator.getUserEmail(), administrator.getCreationTime(),
				administrator.getType(), administrator.getPetId(),administrator.getUserId() };
		return daoUtils.method(sql, args);

	}
	
	public int update1(AdministratorPojo administrator) {

		String sql = "update administrator set userPassword=?,userName=?,userPhone=?,"
				+ "userAddress=?,userEmail=?,petId=? where userId=?";
		Object[] args = { administrator.getUserPassword(), administrator.getUserName(), administrator.getUserPhone(),
				administrator.getUserAddress(), administrator.getUserEmail(), administrator.getPetId(),administrator.getUserId() };
		return daoUtils.method(sql, args);

	}

	public int delete(String userId) {

		String sql = "delete from administrator where userId = ?";
		return daoUtils.method(sql, userId);

	}

	public AdministratorPojo search(String userId) {
		Connection conn = null;
		PreparedStatement preparedStatement = null;
		ResultSet rs = null;
		AdministratorPojo administrator = null;
		String sql = "select * from administrator where userId =?";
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
				administrator = new AdministratorPojo(pid, pwd, name, phone, address, email, time, type,petid);
			}
			return administrator;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			JDBCUtils.close(conn, preparedStatement, rs);
		}
		return null;

	}

	public List<AdministratorPojo> searchAll() {
		Connection conn = null;
		PreparedStatement preparedStatement = null;
		ResultSet rs = null;
		AdministratorPojo administrator = null;
		List<AdministratorPojo> list = new ArrayList<>();
		String sql = "select * from administrator";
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
				administrator = new AdministratorPojo(pid, pwd, name, phone, address, email, time, type,petid);
				list.add(administrator);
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

	public AdministratorPojo search(String userName, String userPassword, String type) {
		Connection conn = null;
		PreparedStatement preparedStatement = null;
		ResultSet rs = null;
		AdministratorPojo administrator = null;
		String sql = "select * from administrator where userName =? and userPassword=? and type=?";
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
				administrator = new AdministratorPojo(pid, pwd, name, phone, address, email, time, ptype,petid);
			}
			return administrator;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			JDBCUtils.close(conn, preparedStatement, rs);
		}
		return null;

	}
	
	public AdministratorPojo search(String userName, String userPassword) {
		Connection conn = null;
		PreparedStatement preparedStatement = null;
		ResultSet rs = null;
		AdministratorPojo administrator = null;
		String sql = "select * from administrator where userName =? and userPassword=?";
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
				administrator = new AdministratorPojo(pid, pwd, name, phone, address, email, time, ptype,petid);
			}
			return administrator;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			JDBCUtils.close(conn, preparedStatement, rs);
		}
		return null;

	}
	
	public ResultSet list(AdministratorPojo administrator) throws SQLException {
		Connection conn = null;
		conn = JDBCUtils.getConn();
		StringBuffer sb = new StringBuffer("select * from administrator");
		if(StrUtil.isNotEmpty(administrator.getUserId())) {
			sb.append(" and userId like '%"+administrator.getUserId()+"%'");
		}
		PreparedStatement preparedStatement = conn.prepareStatement(sb.toString().replaceFirst("and", "where"));
		return preparedStatement.executeQuery();
	}
}
