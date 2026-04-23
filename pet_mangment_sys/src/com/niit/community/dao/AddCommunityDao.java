package com.niit.community.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.niit.common.util.JDBCUtils;
import com.niit.community.pojo.CommunityPojo;

public class AddCommunityDao {
    private Connection conn = JDBCUtils.getConn();
    private String sql = null;
    private int update = 0;

    /**
     * 添加社区信息
     *
     * @param communityPojo
     * @return
     * @throws SQLException
     */
    public boolean addCommunity(CommunityPojo communityPojo) throws SQLException {
        Statement statement = conn.createStatement();
        sql = "insert into community(shareAddress,contentType,content,userName)values" + "('"
                + communityPojo.getShareAddress() + "','" + communityPojo.getContentType() + "','"
                + communityPojo.getContent() + "','" + communityPojo.getUserName() + "')";
        update = statement.executeUpdate(sql);
        JDBCUtils.close(conn, statement, null);
        return update > 0 ? true : false;
    }

}
