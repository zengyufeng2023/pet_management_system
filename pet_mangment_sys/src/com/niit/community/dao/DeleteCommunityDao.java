package com.niit.community.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.niit.common.util.JDBCUtils;
import com.niit.community.pojo.CommunityPojo;

public class DeleteCommunityDao {
    private Connection conn = JDBCUtils.getConn();
    private String sql = null;
    private int update = 0;

    /**
     * 个人用户
     * 使用地址进行删除精确匹配
     *
     * @param communityPojo
     * @return update
     */
    public boolean addressDeleteCommunity(CommunityPojo communityPojo) throws SQLException {
        Statement statement = conn.createStatement();
        sql = "delete from community where shareAddress = '" + communityPojo.getShareAddress() + "'and userName='"
                + communityPojo.getUserName() + "'";
        update = statement.executeUpdate(sql);
        JDBCUtils.close(conn, statement, null);
        return update > 0 ? true : false;
    }

    /**
     * 管理员，工作人员
     * 使用地址进行删除精确匹配
     *
     * @param communityPojo
     * @return update
     */
    public boolean addressDeleteCommunity1(CommunityPojo communityPojo) throws SQLException {
        Statement statement = conn.createStatement();
        sql = "delete from community where shareAddress = '" + communityPojo.getShareAddress() + "'";
        update = statement.executeUpdate(sql);
        JDBCUtils.close(conn, statement, null);
        return update > 0 ? true : false;
    }

    /**
     * 个人用户
     * 使用内容类型进行删除精确匹配
     *
     * @param communityPojo
     * @return update
     */
    public boolean contentTypeDeleteCommunity(CommunityPojo communityPojo) throws SQLException {
        Statement statement = conn.createStatement();
        sql = "delete from community where contentType = '" + communityPojo.getContentType() + "'and userName='"
                + communityPojo.getUserName() + "'";
        update = statement.executeUpdate(sql);
        JDBCUtils.close(conn, statement, null);
        return update > 0 ? true : false;
    }

    /**
     * 管理员，工作人员
     * 使用内容类型进行删除精确匹配
     *
     * @param communityPojo
     * @return update
     */
    public boolean contentTypeDeleteCommunity1(CommunityPojo communityPojo) throws SQLException {
        Statement statement = conn.createStatement();
        sql = "delete from community where contentType = '" + communityPojo.getContentType() + "'";
        update = statement.executeUpdate(sql);
        JDBCUtils.close(conn, statement, null);
        return update > 0 ? true : false;
    }

    /**
     * 个人用户
     * 使用使用分享id进行删除精确匹配
     *
     * @param communityPojo
     * @return update
     */
    public boolean shareIdDeleteCommunity(CommunityPojo communityPojo) throws SQLException {
        Statement statement = conn.createStatement();
        sql = "delete from community where shareId = '" + communityPojo.getShareId() + "'and userName='"
                + communityPojo.getUserName() + "'";
        update = statement.executeUpdate(sql);
        JDBCUtils.close(conn, statement, null);
        return update > 0 ? true : false;
    }

    /**
     * 管理员，工作人员
     * 使用分享id进行删除精确匹配
     *
     * @param communityPojo
     * @return update
     */
    public boolean shareIdDeleteCommunity1(CommunityPojo communityPojo) throws SQLException {
        Statement statement = conn.createStatement();
        sql = "delete from community where shareId = '" + communityPojo.getShareId() + "'";
        update = statement.executeUpdate(sql);
        JDBCUtils.close(conn, statement, null);
        return update > 0 ? true : false;
    }

}
