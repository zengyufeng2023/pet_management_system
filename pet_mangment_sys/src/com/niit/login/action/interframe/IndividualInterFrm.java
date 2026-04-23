package com.niit.login.action.interframe;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.niit.common.util.JDBCUtils;
import com.niit.common.util.StrUtil;
import com.niit.login.dao.IndividualImplDao;
import com.niit.login.pojo.IndividualPojo;
import com.niit.login.service.IndividualServiceImpl;

//import javax.swing.JFrame;

import javax.swing.JPanel;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.border.TitledBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.ImageIcon;

public class IndividualInterFrm extends JInternalFrame {
	private JTable userTable;
	private JTextField s_IDTxt;
	private JTextField userIDTxt;
	private JTextField PswTxt;
	private JTextField userNameTxt;
	private JTextField phoneTxt;
	private JTextField adressTxt;
	private JTextField emailTxt;
	private JTextField timeTxt;
	private JTextField petIDTxt;
	private JTextField typeTxt;


	/**
	 * Create the frame.
	 */
	public IndividualInterFrm() {
		setTitle("个人用户管理");
		setIconifiable(true);
		setClosable(true);
		setBounds(100, 100, 851, 664);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(32, 93, 776, 189);
		
		JPanel panel = new JPanel();
		panel.setBounds(32, 10, 776, 73);
		panel.setBorder(new TitledBorder(null, "\u641C\u7D22", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		getContentPane().setLayout(null);
		
		userTable = new JTable();
		userTable.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent met) {
				userTableMousePressed(met);
			}
		});
		userTable.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"\u7528\u6237ID", "\u7528\u6237\u5BC6\u7801", "\u7528\u6237\u59D3\u540D", "\u7528\u6237\u624B\u673A\u53F7", "\u7528\u6237\u4F4F\u5740", "\u7528\u6237\u90AE\u7BB1", "\u521B\u5EFA\u65F6\u95F4", "\u5BA0\u7269ID", "\u7C7B\u578B"
			}
		) {
			boolean[] columnEditables = new boolean[] {
				false, false, false, false, false, false, false, false, false
			};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		scrollPane.setViewportView(userTable);
		getContentPane().add(scrollPane);
		getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("用户ID");
		lblNewLabel.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel.setBounds(123, 23, 46, 20);
		panel.add(lblNewLabel);
		
		s_IDTxt = new JTextField();
		s_IDTxt.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		s_IDTxt.setBounds(179, 23, 150, 21);
		panel.add(s_IDTxt);
		s_IDTxt.setColumns(10);
		
		JButton btnNewButton = new JButton("搜索");
		btnNewButton.setIcon(new ImageIcon(IndividualInterFrm.class.getResource("/com/niit/images/Look1.png")));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				userSearchActionPerformed(e);
			}
		});
		btnNewButton.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton.setBounds(474, 24, 95, 25);
		panel.add(btnNewButton);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new TitledBorder(null, "\u8868\u5355\u64CD\u4F5C", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panel_1.setBounds(32, 292, 776, 318);
		getContentPane().add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("用户ID");
		lblNewLabel_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1.setBounds(101, 47, 56, 20);
		panel_1.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("用户密码");
		lblNewLabel_1_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1_1.setBounds(87, 90, 75, 20);
		panel_1.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("用户姓名");
		lblNewLabel_1_1_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1_1_1.setBounds(87, 133, 70, 20);
		panel_1.add(lblNewLabel_1_1_1);
		
		JLabel lblNewLabel_1_1_2 = new JLabel("用户手机号");
		lblNewLabel_1_1_2.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1_1_2.setBounds(73, 176, 93, 20);
		panel_1.add(lblNewLabel_1_1_2);
		
		JLabel lblNewLabel_1_1_3 = new JLabel("宠物ID");
		lblNewLabel_1_1_3.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1_1_3.setBounds(509, 46, 56, 20);
		panel_1.add(lblNewLabel_1_1_3);
		
		JLabel lblNewLabel_1_1_4 = new JLabel("用户住址");
		lblNewLabel_1_1_4.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1_1_4.setBounds(298, 47, 75, 20);
		panel_1.add(lblNewLabel_1_1_4);
		
		JLabel lblNewLabel_1_1_5 = new JLabel("用户邮箱");
		lblNewLabel_1_1_5.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1_1_5.setBounds(298, 90, 75, 20);
		panel_1.add(lblNewLabel_1_1_5);
		
		JLabel lblNewLabel_1_1_6 = new JLabel("创建时间");
		lblNewLabel_1_1_6.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1_1_6.setBounds(298, 133, 65, 20);
		panel_1.add(lblNewLabel_1_1_6);
		
		JLabel lblNewLabel_1_1_7 = new JLabel("类型");
		lblNewLabel_1_1_7.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1_1_7.setBounds(323, 176, 35, 20);
		panel_1.add(lblNewLabel_1_1_7);
		
		userIDTxt = new JTextField();
		userIDTxt.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		userIDTxt.setEditable(false);
		userIDTxt.setBounds(155, 47, 110, 21);
		panel_1.add(userIDTxt);
		userIDTxt.setColumns(10);
		
		PswTxt = new JTextField();
		PswTxt.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		PswTxt.setColumns(10);
		PswTxt.setBounds(155, 90, 110, 21);
		panel_1.add(PswTxt);
		
		userNameTxt = new JTextField();
		userNameTxt.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		userNameTxt.setColumns(10);
		userNameTxt.setBounds(155, 133, 110, 21);
		panel_1.add(userNameTxt);
		
		phoneTxt = new JTextField();
		phoneTxt.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		phoneTxt.setColumns(10);
		phoneTxt.setBounds(155, 176, 110, 21);
		panel_1.add(phoneTxt);
		
		adressTxt = new JTextField();
		adressTxt.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		adressTxt.setColumns(10);
		adressTxt.setBounds(374, 47, 110, 21);
		panel_1.add(adressTxt);
		
		emailTxt = new JTextField();
		emailTxt.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		emailTxt.setColumns(10);
		emailTxt.setBounds(374, 90, 110, 21);
		panel_1.add(emailTxt);
		
		timeTxt = new JTextField();
		timeTxt.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		timeTxt.setEditable(false);
		timeTxt.setColumns(10);
		timeTxt.setBounds(373, 133, 111, 21);
		panel_1.add(timeTxt);
		
		petIDTxt = new JTextField();
		petIDTxt.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		petIDTxt.setColumns(10);
		petIDTxt.setBounds(567, 46, 110, 21);
		panel_1.add(petIDTxt);
		
		JButton btnNewButton_1 = new JButton("修改");
		btnNewButton_1.setIcon(new ImageIcon(IndividualInterFrm.class.getResource("/com/niit/images/Modify.png")));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent evt) {
				userUpdateActionPerformed(evt);
			}
		});
		btnNewButton_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton_1.setBounds(118, 254, 95, 25);
		panel_1.add(btnNewButton_1);
		
		JButton btnNewButton_1_1 = new JButton("删除");
		btnNewButton_1_1.setIcon(new ImageIcon(IndividualInterFrm.class.getResource("/com/niit/images/Delete.png")));
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent evt) {
				userDeleteActionPerformed(evt);
			}
		});
		btnNewButton_1_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton_1_1.setBounds(550, 254, 95, 25);
		panel_1.add(btnNewButton_1_1);
		
		typeTxt = new JTextField();
		typeTxt.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		typeTxt.setEditable(false);
		typeTxt.setBounds(373, 176, 111, 21);
		panel_1.add(typeTxt);
		typeTxt.setColumns(10);
		
		JButton btnNewButton_1_2 = new JButton("重置");
		btnNewButton_1_2.setIcon(new ImageIcon(IndividualInterFrm.class.getResource("/com/niit/images/Reset.png")));
		btnNewButton_1_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				resetValueActionPerformed(e);
			}
		});
		btnNewButton_1_2.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton_1_2.setBounds(340, 254, 95, 25);
		panel_1.add(btnNewButton_1_2);
		
//		IndividualInterFrm individualInterFrm = new IndividualInterFrm();
//		individualInterFrm.setAlwaysOnTop(true);
//		this.setResizable(false);
		
		this.fillTable(new IndividualPojo());
	}

	

	//删除
	private void userDeleteActionPerformed(ActionEvent evt) {
		String id3 = this.userIDTxt.getText();
		if(StrUtil.isEmpty(id3)) {
			JOptionPane.showMessageDialog(null, "请选择要删除的信息");
			return;
		}
		int n = JOptionPane.showConfirmDialog(null, "是否删除");
		if(n == 0) {
			IndividualServiceImpl impl = new IndividualServiceImpl();
			impl.delete(id3);
			this.fillTable(new IndividualPojo());
		}
	}

	private void resetValueActionPerformed(ActionEvent e) {
		this.userIDTxt.setText("");
		this.PswTxt.setText("");
		this.userNameTxt.setText("");
		this.phoneTxt.setText("");
		this.adressTxt.setText("");
		this.emailTxt.setText("");
		this.timeTxt.setText("");
		this.typeTxt.setText("");
		this.petIDTxt.setText("");
		
	}

	//修改
	private void userUpdateActionPerformed(ActionEvent evt) {
		String id1 = this.userIDTxt.getText();
		if(StrUtil.isEmpty(id1)) {
			JOptionPane.showMessageDialog(null, "请选择要修改的信息");
			return;
		}
		String id2 =  this.userIDTxt.getText();
		String psw = this.PswTxt.getText();
		String name = this.userNameTxt.getText();
		String phone = this.phoneTxt.getText();
		String adress = this.adressTxt.getText();
		String email = this.emailTxt.getText();
		String time = this.timeTxt.getText();
		String type = this.typeTxt.getText();
		String petid = this.petIDTxt.getText();
		
		if(StrUtil.isEmpty(id2)) {
			JOptionPane.showMessageDialog(null, "用户ID不能为空");
			return;
		}
		
		if(StrUtil.isEmpty(psw)) {
			JOptionPane.showMessageDialog(null, "用户密码不能为空");
			return;
		}
		
		if(StrUtil.isEmpty(name)) {
			JOptionPane.showMessageDialog(null, "用户名不能为空");
			return;
		}
		
		if(StrUtil.isEmpty(phone)) {
			JOptionPane.showMessageDialog(null, "用户手机号不能为空");
			return;
		}
		
		if(StrUtil.isEmpty(adress)) {
			JOptionPane.showMessageDialog(null, "用户住址不能为空");
			return;
		}
		
		if(StrUtil.isEmpty(type)) {
			JOptionPane.showMessageDialog(null, "用户类型不能为空");
			return;
		}
		
		IndividualPojo individual = new IndividualPojo(id2,psw,name,phone,adress,email,time,type,petid);
		IndividualServiceImpl impl = new IndividualServiceImpl();
		impl.revise(individual);
		//刷新
		this.fillTable(new IndividualPojo());
	}

	//表格行点击处理
	private void userTableMousePressed(MouseEvent met) {
		int row = this.userTable.getSelectedRow();
		this.userIDTxt.setText((String) userTable.getValueAt(row, 0));
		this.PswTxt.setText((String) userTable.getValueAt(row, 1));
		this.userNameTxt.setText((String) userTable.getValueAt(row, 2));
		this.phoneTxt.setText((String) userTable.getValueAt(row, 3));
		this.adressTxt.setText((String) userTable.getValueAt(row, 4));
		this.emailTxt.setText((String) userTable.getValueAt(row, 5));
		this.timeTxt.setText((String) userTable.getValueAt(row, 6));
		this.typeTxt.setText((String) userTable.getValueAt(row, 8));
		this.petIDTxt.setText((String) userTable.getValueAt(row, 7));
	}

	//搜索方法
	private void userSearchActionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		String id = this.s_IDTxt.getText();
		IndividualPojo individual = new IndividualPojo(id);
		this.fillTable(individual);
	}

	//表单初始化
	private void fillTable(IndividualPojo individual) {
		DefaultTableModel dtm = (DefaultTableModel) userTable.getModel();
		dtm.setRowCount(0);
		Connection conn = null;
		IndividualImplDao impl = new IndividualImplDao();
		String sql = "select * from individual;";
		try {
			conn = JDBCUtils.getConn();
			ResultSet rs =impl.list(individual);
			while (rs.next()) {
				Vector v = new Vector();
				v.add(rs.getString("userId"));
				v.add(rs.getString("userPassword"));
				v.add(rs.getString("userName"));
				v.add(rs.getString("userPhone"));
				v.add(rs.getString("userAddress"));
				v.add(rs.getString("userEmail"));
				v.add(rs.getString("creationTime"));
				v.add(rs.getString("petId"));
				v.add(rs.getString("type"));
				dtm.addRow(v);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			JDBCUtils.close(conn, null, null);
		}
		
	}
	
	
//	public void userRegistExist() {
//		JOptionPane.showConfirmDialog(this, "该用户已存在");
//	}
	
	public int userDele() {
		JOptionPane.showConfirmDialog(null, "删除成功");
		
		return 0;
	}
	
	public int userDeleNot() {
		JOptionPane.showConfirmDialog(null, "该用户不存在");
		
		return 0;
	}
	
	public int userDeleFail() {
		JOptionPane.showConfirmDialog(null, "删除失败");
		return 0;
	}
	
	public void userUpdate() {
		JOptionPane.showConfirmDialog(this, "修改成功");
	}
	
	public void userUpdateFail() {
		JOptionPane.showConfirmDialog(this, "修改失败");
	}
}
