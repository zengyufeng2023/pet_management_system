package com.niit.productmanagement.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

import com.niit.common.util.JDBCUtils;
import com.niit.productmanagement.pojo.ProductPojo;

public class ProductDao {
/****新增数据到数据库中**********/
	public boolean add(ProductPojo pro) {
		/*********增加*****/
		//执行增删改查的sql语句
		//1.连接mysql
		Connection conn = JDBCUtils.getConn();
		//2.预编译sql执行
		String sql = "insert into product values(null,?,?,?,?,now())";
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			//设置参数
			ps.setString(1, pro.getProduct_name());
			ps.setInt(2, pro.getProduct_number());
			ps.setInt(3, pro.getProduct_price());
			ps.setString(4, pro.getProduct_brand());
			//执行操作更改
			/****最后优化***/
			boolean result = ps.executeUpdate() > 0;
			//关闭数据库，释放资源
			JDBCUtils.close(conn, ps, null);
			return result;
			/****最后优化***/
		} catch (SQLException e) {
			e.printStackTrace();
		}
			return false;
	}
	/*******修改方法******/
	public boolean update(ProductPojo pro) {
		//执行增删改查的sql语句
		//1.连接mysql
		Connection conn = JDBCUtils.getConn();
		//2.预编译sql执行
		String sql = "update product set Product_name=?,Product_number=?,Product_price=?,Product_brand=? where Product_id=?";
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			//设置参数
			ps.setString(1, pro.getProduct_name());
			ps.setInt(2, pro.getProduct_number());
			ps.setInt(3, pro.getProduct_price());
			ps.setString(4, pro.getProduct_brand());
			ps.setInt(5, pro.getProduct_id());
			//执行操作更改
			/****最后优化***/
			boolean result = ps.executeUpdate() > 0;
			//关闭数据库，释放资源
			JDBCUtils.close(conn, ps, null);
			return result;
			/****最后优化***/
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	
	/*******删除******/
	public boolean delete(String Product_id) {
		//1.连接mysql
		Connection conn = JDBCUtils.getConn();
		//2.预编译sql执行
		String sql = "delete from product where Product_id=?";
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			//设置参数
			ps.setString(1,Product_id);
			//执行操作更改
			/****最后优化***/
			boolean result = ps.executeUpdate() > 0;
			//关闭数据库，释放资源
			JDBCUtils.close(conn, ps, null);
			return result;
			/****最后优化***/
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	
    //查询
    public ProductPojo query(int product_id) {
        Connection conn = JDBCUtils.getConn();
        //2、预编译sql执行
        String sql = "select * from product where product_id=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1,product_id);
            //执行操作更改
            ResultSet rs = ps.executeQuery();
            //创建一个学生对象返回
            ProductPojo p = new ProductPojo();
            while(rs.next()) {          
            	p.setProduct_id(rs.getInt(1));
				p.setProduct_name(rs.getString(2));
				p.setProduct_number(rs.getInt(3));
				p.setProduct_price(rs.getInt(4));
				p.setProduct_brand(rs.getString(5));
				p.setCreate_time(rs.getDate(6));
            }
            //关闭操作数据库
            JDBCUtils.close(conn, ps, rs);
            return p;
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return null; 
    }
	
	public Vector<Vector<String>> query(String keyword){
		//1.连接mysql
		Connection conn = JDBCUtils.getConn();
		//2.预编译sql执行
		String sql = "select * from product";
		if(keyword!=null) {
			sql +=" where product_name like '%"+keyword+"%'";
		}
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			//执行查询结果集
			ResultSet rs = ps.executeQuery();
			//创建一个产品对象返回
			Vector<Vector<String>> list = new Vector<Vector<String>>();
			while(rs.next()) {
				Vector<String> p = new Vector<String>();
				p.add(rs.getString(1));
				p.add(rs.getString(2));
				p.add(rs.getString(3));
				p.add(rs.getString(4));
				p.add(rs.getString(5));
				p.add(rs.getString(6));
				list.add(p);
			}
			//关闭数据库，释放资源
			JDBCUtils.close(conn, ps, rs);
			return list;
			/****最后优化***/
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
}