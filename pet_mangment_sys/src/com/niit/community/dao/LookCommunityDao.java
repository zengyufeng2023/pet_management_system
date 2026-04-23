package com.niit.community.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.niit.common.util.JDBCUtils;
import com.niit.community.pojo.CommunityPojo;

public class LookCommunityDao {
    private Connection conn = JDBCUtils.getConn();
    private ArrayList<CommunityPojo> list = new ArrayList<>();
    private PreparedStatement ps = null;

    /**
     * 按地址查找模糊匹配
     *
     * @param shareAddress
     * @return
     */
    public List<CommunityPojo> addressLookCommunity(String shareAddress) {
        try {
            ps = conn.prepareStatement("select * from community where shareAddress like ?");
            ps.setString(1, "%" + shareAddress + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new CommunityPojo(rs.getInt("shareId"),
                        rs.getString("shareAddress"),
                        rs.getString("contentType"),
                        rs.getString("content"),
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
     * 按内容类型查找模糊匹配
     *
     * @param shareAddress
     * @return
     */
    public List<CommunityPojo> contentTypeLookCommunity(String shareAddress) {
        try {
            ps = conn.prepareStatement("select * from community where contentType like ?");
            ps.setString(1, "%" + shareAddress + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new CommunityPojo(rs.getInt("shareId"),
                        rs.getString("shareAddress"),
                        rs.getString("contentType"),
                        rs.getString("content"),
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
     * 按序号查找模糊匹配
     *
     * @param shareAddress
     * @return
     */
    public List<CommunityPojo> shareIdLookCommunity(String shareId) {
        try {
            ps = conn.prepareStatement("select * from community where shareId like ?");
            ps.setString(1, "%" + shareId + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new CommunityPojo(rs.getInt("shareId"),
                        rs.getString("shareAddress"),
                        rs.getString("contentType"),
                        rs.getString("content"),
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
