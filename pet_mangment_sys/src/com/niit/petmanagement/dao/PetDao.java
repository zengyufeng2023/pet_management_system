package com.niit.petmanagement.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.mysql.cj.xdevapi.PreparableStatement;
import com.niit.common.util.JDBCUtils;
import com.niit.common.util.StrUtil;
import com.niit.petmanagement.pojo.PetVOPojo;

public class PetDao {
	/**
	 * 添加
	 * 
	 * @param petVO
	 * @return
	 * @throws SQLException
	 */
	public boolean addpet(PetVOPojo petVO) throws SQLException {
		Connection conn = JDBCUtils.getConn();
		Statement statement = conn.createStatement();
		String sql = "insert into pet value('" + petVO.getId() + "','" + petVO.getName() + "','" + petVO.getAge()
				+ "','" + petVO.getGender() + "','" + petVO.getPetType() + "','" + petVO.getPetState() + "','"
				+ petVO.getBirthday() + "','" + petVO.getAdmissionTime() + "','" + petVO.getUserId() + "')";
		System.out.println(sql);
		int update = statement.executeUpdate(sql);
		JDBCUtils.close(conn, statement, null);
		return update > 0 ? true : false;
	}

	/**
	 * 查询
	 * 
	 * @param petVO
	 * @return
	 */
	public List<PetVOPojo> listPet(String petVO) {
		List<PetVOPojo> list = new ArrayList<PetVOPojo>();
		Connection conn = null;
		Statement statement = null;
		ResultSet rs = null;
		try {
			conn = JDBCUtils.getConn();
			statement = conn.createStatement();
			rs = statement.executeQuery("select * from pet where id='" + petVO + "'");

			while (rs.next()) {
				list.add(new PetVOPojo(rs.getString("id"), rs.getString("pet_name"), rs.getString("age"),
						rs.getString("gender"), rs.getString("pet_type"), rs.getString("pet_state"),
						rs.getString("birthday"), rs.getString("admission_time"), rs.getString("user_id")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			JDBCUtils.close(conn, statement, rs);
		}
		return list;

	}

	/**
	 * 修改
	 * 
	 * @param petVO
	 * @return
	 */
	public int modifyPet(PetVOPojo petVO) {
		Connection conn = JDBCUtils.getConn();
		PreparedStatement ps = null;
		String sql = "UPDATE pet SET pet_name=?, age=?, gender=?,pet_type=?,pet_state=?,"
				+ " birthday=?,admission_time=?,user_id=? WHERE id=?";
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, petVO.getName());
			ps.setString(2, petVO.getAge());
			ps.setString(3, petVO.getGender());
			ps.setString(4, petVO.getPetType());
			ps.setString(5, petVO.getPetState());
			ps.setString(6, petVO.getBirthday());
			ps.setString(7, petVO.getAdmissionTime());
			ps.setString(8, petVO.getUserId());
			ps.setString(9, petVO.getId());
			int result = ps.executeUpdate();
			return result;
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			JDBCUtils.close(conn, ps, null);
		}
		return 0;
	}

	/**
	 * 删除
	 * 
	 * @param id
	 * @return
	 */
	public int deletePet(String id) {
		Connection conn = JDBCUtils.getConn();
		PreparedStatement ps = null;
		String sql = "delete from pet WHERE id=?";
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, id);
			int result = ps.executeUpdate();
			return result;
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			JDBCUtils.close(conn, ps, null);
		}
		return 0;
	}

	/**
	 * 查询一条
	 * 
	 * @return
	 */
	public List<PetVOPojo> listPet1() {
		List<PetVOPojo> list = new ArrayList<PetVOPojo>();
		Connection conn = null;
		Statement statement = null;
		ResultSet rs = null;
		try {
			conn = JDBCUtils.getConn();
			statement = conn.createStatement();
			rs = statement.executeQuery("select * from pet");

			while (rs.next()) {
				list.add(new PetVOPojo(rs.getString("id"), rs.getString("pet_name"), rs.getString("age"),
						rs.getString("gender"), rs.getString("pet_type"), rs.getString("pet_state"),
						rs.getString("birthday"), rs.getString("admission_time"), rs.getString("user_id")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			JDBCUtils.close(conn, statement, rs);
		}
		return list;

	}

	/**
	 * 页面--添加
	 * 
	 * @param petVO
	 * @return
	 */
	public boolean add(PetVOPojo petVO) {
		Connection conn = JDBCUtils.getConn();
		PreparedStatement ps = null;
		String sql = "insert ignore into pet values(?,?,?,?,?,?,?,?,?)";
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, petVO.getId());
			ps.setString(2, petVO.getName());
			ps.setString(3, petVO.getAge());
			ps.setString(4, petVO.getGender());
			ps.setString(5, petVO.getPetType());
			ps.setString(6, petVO.getPetState());
			ps.setString(7, petVO.getBirthday());
			ps.setString(8, petVO.getAdmissionTime());
			ps.setString(9, petVO.getUserId());

			boolean result = ps.executeUpdate() > 0;
			return result;
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			JDBCUtils.close(conn, ps, null);
		}
		return false;
	}

	/**
	 * 页面--查询全部
	 * 
	 * @param individual
	 * @return
	 * @throws SQLException
	 */
	public ResultSet list(PetVOPojo petVO) throws SQLException {
		Connection conn = null;
		conn = JDBCUtils.getConn();
		StringBuffer sb = new StringBuffer("select * from pet");
		if (StrUtil.isNotEmpty(petVO.getId())) {
			sb.append(" and Id like '%" + petVO.getId() + "%'");
		}
		PreparedStatement preparedStatement = conn.prepareStatement(sb.toString().replaceFirst("and", "where"));
		return preparedStatement.executeQuery();
	}

}