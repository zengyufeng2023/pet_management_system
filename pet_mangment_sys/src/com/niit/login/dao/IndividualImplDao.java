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
import com.niit.login.pojo.IndividualPojo;

public class IndividualImplDao {

	DaoUtils daoUtils = new DaoUtils();

	public int insert(IndividualPojo individual) {

		String sql = "insert into individual(userId,userPassword,userName,"
				+ "userPhone,userAddress,userEmail,creationTime,type,petId) values(?,?,?,?,?,?,?,?,?);";
		Object[] args = { individual.getUserId(), individual.getUserPassword(), individual.getUserName(),
				individual.getUserPhone(), individual.getUserAddress(), individual.getUserEmail(),
				individual.getCreationTime(), individual.getType(), individual.getPetId()};
		return daoUtils.method(sql, args);

	}

	public int update(IndividualPojo individual) {

		String sql = "update individual set userPassword=?,userName=?,userPhone=?,"
				+ "userAddress=?,userEmail=?,creationTime=?,type=?,petId=? where userId=?;";
		Object[] args = { individual.getUserPassword(), individual.getUserName(), individual.getUserPhone(),
				individual.getUserAddress(), individual.getUserEmail(), individual.getCreationTime(),
				individual.getType(),individual.getPetId(), individual.getUserId() };
		return daoUtils.method(sql, args);

	}
	
	public int update1(IndividualPojo individual) {

		String sql = "update individual set userPassword=?,userName=?,userPhone=?,"
				+ "userAddress=?,userEmail=?,petId=?  where userId=?;";
		Object[] args = { individual.getUserPassword(), individual.getUserName(), individual.getUserPhone(),
				individual.getUserAddress(), individual.getUserEmail(), individual.getPetId(),individual.getUserId() };
		return daoUtils.method(sql, args);

	}

	public int delete(String userId) {

		String sql = "delete from individual where userId = ?;";
		return daoUtils.method(sql, userId);

	}

	public IndividualPojo search(String userId) {
		Connection conn = null;
		PreparedStatement preparedStatement = null;
		ResultSet rs = null;
		IndividualPojo individual = null;
		String sql = "select * from individual where userId =?;";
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
				individual = new IndividualPojo(pid, pwd, name, phone, address, email, time, type,petid);
			}
			return individual;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			JDBCUtils.close(conn, preparedStatement, rs);
		}
		return null;

	}

	public List<IndividualPojo> searchAll() {
		Connection conn = null;
		PreparedStatement preparedStatement = null;
		ResultSet rs = null;
		IndividualPojo individual = null;
		List<IndividualPojo> list = new ArrayList<>();
		String sql = "select * from individual;";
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
				individual = new IndividualPojo(pid, pwd, name, phone, address, email, time, type,petid);
				list.add(individual);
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

	public IndividualPojo search(String userName, String userPassword, String type) {
		Connection conn = null;
		PreparedStatement preparedStatement = null;
		ResultSet rs = null;
		IndividualPojo individual = null;
		String sql = "select * from individual where userName =? and userPassword=? and type=?";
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
				individual = new IndividualPojo(pid, pwd, name, phone, address, email, time, ptype,petid);
			}
			return individual;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			JDBCUtils.close(conn, preparedStatement, rs);
		}
		return null;

	}
	
	public IndividualPojo search(String userName, String userPassword) {
		Connection conn = null;
		PreparedStatement preparedStatement = null;
		ResultSet rs = null;
		IndividualPojo individual = null;
		String sql = "select * from individual where userName =? and userPassword=?";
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
				individual = new IndividualPojo(pid, pwd, name, phone, address, email, time, ptype,petid);
			}
			return individual;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			JDBCUtils.close(conn, preparedStatement, rs);
		}
		return null;

	}
	
	public ResultSet list(IndividualPojo individual) throws SQLException {
		Connection conn = null;
		conn = JDBCUtils.getConn();
		StringBuffer sb = new StringBuffer("select * from individual");
		if(StrUtil.isNotEmpty(individual.getUserId())) {
			sb.append(" and userId like '%"+individual.getUserId()+"%'");
		}
		PreparedStatement preparedStatement = conn.prepareStatement(sb.toString().replaceFirst("and", "where"));
		return preparedStatement.executeQuery();
	}
}
