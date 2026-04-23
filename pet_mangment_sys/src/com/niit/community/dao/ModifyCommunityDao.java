package com.niit.community.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.niit.common.util.JDBCUtils;
import com.niit.community.pojo.CommunityPojo;

public class ModifyCommunityDao {
	private Connection conn = JDBCUtils.getConn();
	private String sql = null;
	private int update = 0;

	public boolean modifyCommunity(CommunityPojo communityPojo) throws SQLException {
		Statement statement = conn.createStatement();
		sql = "update community set shareAddress = '" + communityPojo.getShareAddress() + "',contentType = '"
				+ communityPojo.getContentType() + "',content  = '" + communityPojo.getContent()
				+ "'  where shareId = '" + communityPojo.getShareId() + "' and userName = '"
				+ communityPojo.getUserName() + "'";
		update = statement.executeUpdate(sql);
		JDBCUtils.close(conn, statement, null);
		return update > 0 ? true : false;
	}

	/**
	 * 修改地址精确匹配
	 *
	 * @param communityPojo
	 * @return update
	 */
	public boolean addressModifyCommunity(CommunityPojo communityPojo) throws SQLException {
		Statement statement = conn.createStatement();
		sql = "update community set shareAddress = '" + communityPojo.getShareAddress() + "'  where shareId = '"
				+ communityPojo.getShareId() + "' and userName = '" + communityPojo.getUserName() + "'";
		update = statement.executeUpdate(sql);
		JDBCUtils.close(conn, statement, null);
		return update > 0 ? true : false;
	}

	/**
	 * 修改内容类型精确匹配
	 *
	 * @param communityPojo
	 * @return update
	 */
	public boolean contentTypeModifyCommunity(CommunityPojo communityPojo) throws SQLException {
		Statement statement = conn.createStatement();
		sql = "update community set contentType = '" + communityPojo.getContentType() + "'  where shareId = '"
				+ communityPojo.getShareId() + "' and userName = '" + communityPojo.getUserName() + "'";
		update = statement.executeUpdate(sql);
		JDBCUtils.close(conn, statement, null);
		return update > 0 ? true : false;
	}

	/**
	 * 修改内容精确匹配
	 *
	 * @param communityPojo
	 * @return update
	 */
	public boolean contentModifyCommunity(CommunityPojo communityPojo) throws SQLException {
		Statement statement = conn.createStatement();
		sql = "update community set content = '" + communityPojo.getContent() + "'  where shareId = '"
				+ communityPojo.getShareId() + "' and userName = '" + communityPojo.getUserName() + "'";
		update = statement.executeUpdate(sql);
		JDBCUtils.close(conn, statement, null);
		return update > 0 ? true : false;
	}
}
