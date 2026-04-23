package com.niit.common.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DaoUtils {
	public int method(String sql, Object... args) {
		Connection conn = null;
		PreparedStatement preparedStatement = null;
		try {
			conn = JDBCUtils.getConn();
			preparedStatement = conn.prepareStatement(sql);

			for (int i = 0; i < args.length; i++) {
				preparedStatement.setObject(i + 1, args[i]);
			}
			int result = preparedStatement.executeUpdate();
			return result;

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			JDBCUtils.close(conn, preparedStatement, null);
		}
		return 0;

	}
}
