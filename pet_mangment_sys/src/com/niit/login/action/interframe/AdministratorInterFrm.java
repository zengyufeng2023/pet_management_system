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
import com.niit.login.dao.AdministratorImplDao;
import com.niit.login.dao.IndividualImplDao;
import com.niit.login.pojo.AdministratorPojo;
import com.niit.login.pojo.IndividualPojo;
import com.niit.login.service.AdministratorServiceImpI;
import com.niit.login.service.IndividualServiceImpl;

import javax.swing.JPanel;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.border.TitledBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
import javax.swing.ImageIcon;

public class AdministratorInterFrm extends JInternalFrame {
	private JTable administratordaotable;
	private JTextField s_IDTxt;
	private JTextField userIDTxt;
	private JTextField PswTxt;
	private JTextField userNameTxt;
	private JTextField phoneTxt;
	private JTextField adressTxt;
	private JTextField emailTxt;
	private JTextField timeTxt;
	private JTextField typeTxt;
	private JTextField petIDTxt;


	/**
	 * Create the frame.
	 */
	public AdministratorInterFrm() {
		setClosable(true);
		setIconifiable(true);
		setTitle("管理员管理");
		setBounds(100, 100, 851, 664);
		
		JScrollPane scrollPane = new JScrollPane();
		
		JPanel panel = new JPanel();
		panel.setBorder(new TitledBorder(null, "\u641C\u7D22", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new TitledBorder(null, "\u8868\u5355\u64CD\u4F5C", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(40)
							.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING, false)
								.addComponent(panel, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(scrollPane, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 773, Short.MAX_VALUE)))
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(41)
							.addComponent(panel_1, GroupLayout.PREFERRED_SIZE, 773, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap(29, Short.MAX_VALUE))
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addContainerGap()
					.addComponent(panel, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addComponent(scrollPane, GroupLayout.PREFERRED_SIZE, 189, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addComponent(panel_1, GroupLayout.PREFERRED_SIZE, 313, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(16, Short.MAX_VALUE))
		);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("用户ID");
		lblNewLabel_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1.setBounds(85, 47, 72, 20);
		panel_1.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("用户密码");
		lblNewLabel_1_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1_1.setBounds(85, 90, 72, 20);
		panel_1.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("用户姓名");
		lblNewLabel_1_2.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1_2.setBounds(85, 133, 72, 20);
		panel_1.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_3 = new JLabel("用户手机号");
		lblNewLabel_1_3.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1_3.setBounds(71, 176, 94, 20);
		panel_1.add(lblNewLabel_1_3);
		
		JLabel lblNewLabel_1_4 = new JLabel("用户住址");
		lblNewLabel_1_4.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1_4.setBounds(289, 47, 72, 20);
		panel_1.add(lblNewLabel_1_4);
		
		JLabel lblNewLabel_1_5 = new JLabel("用户邮箱");
		lblNewLabel_1_5.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1_5.setBounds(289, 90, 72, 20);
		panel_1.add(lblNewLabel_1_5);
		
		JLabel lblNewLabel_1_6 = new JLabel("创建时间");
		lblNewLabel_1_6.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1_6.setBounds(289, 133, 72, 20);
		panel_1.add(lblNewLabel_1_6);
		
		JLabel lblNewLabel_1_7 = new JLabel("类型");
		lblNewLabel_1_7.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1_7.setBounds(289, 176, 72, 20);
		panel_1.add(lblNewLabel_1_7);
		
		JLabel lblNewLabel_1_8 = new JLabel("宠物ID");
		lblNewLabel_1_8.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1_8.setBounds(509, 47, 72, 20);
		panel_1.add(lblNewLabel_1_8);
		
		userIDTxt = new JTextField();
		userIDTxt.setEditable(false);
		userIDTxt.setBounds(158, 47, 66, 21);
		panel_1.add(userIDTxt);
		userIDTxt.setColumns(10);
		
		PswTxt = new JTextField();
		PswTxt.setColumns(10);
		PswTxt.setBounds(158, 90, 66, 21);
		panel_1.add(PswTxt);
		
		userNameTxt = new JTextField();
		userNameTxt.setColumns(10);
		userNameTxt.setBounds(158, 133, 66, 21);
		panel_1.add(userNameTxt);
		
		phoneTxt = new JTextField();
		phoneTxt.setColumns(10);
		phoneTxt.setBounds(158, 176, 66, 21);
		panel_1.add(phoneTxt);
		
		adressTxt = new JTextField();
		adressTxt.setColumns(10);
		adressTxt.setBounds(366, 47, 66, 21);
		panel_1.add(adressTxt);
		
		emailTxt = new JTextField();
		emailTxt.setColumns(10);
		emailTxt.setBounds(366, 90, 66, 21);
		panel_1.add(emailTxt);
		
		timeTxt = new JTextField();
		timeTxt.setEditable(false);
		timeTxt.setColumns(10);
		timeTxt.setBounds(366, 133, 66, 21);
		panel_1.add(timeTxt);
		
		typeTxt = new JTextField();
		typeTxt.setEditable(false);
		typeTxt.setColumns(10);
		typeTxt.setBounds(366, 176, 66, 21);
		panel_1.add(typeTxt);
		
		petIDTxt = new JTextField();
		petIDTxt.setColumns(10);
		petIDTxt.setBounds(588, 47, 66, 21);
		panel_1.add(petIDTxt);
		
		JButton btnNewButton_1 = new JButton("修改");
		btnNewButton_1.setIcon(new ImageIcon(AdministratorInterFrm.class.getResource("/com/niit/images/Modify.png")));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent evt) {
				updateActionPerformed(evt);
			}
		});
		btnNewButton_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton_1.setBounds(71, 250, 95, 25);
		panel_1.add(btnNewButton_1);
		
		JButton btnNewButton_1_1 = new JButton("重置");
		btnNewButton_1_1.setIcon(new ImageIcon(AdministratorInterFrm.class.getResource("/com/niit/images/Reset.png")));
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				resetValueActionPerformed(e);
			}
		});
		btnNewButton_1_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton_1_1.setBounds(315, 250, 95, 25);
		panel_1.add(btnNewButton_1_1);
		
		JButton btnNewButton_1_2 = new JButton("删除");
		btnNewButton_1_2.setIcon(new ImageIcon(AdministratorInterFrm.class.getResource("/com/niit/images/Delete.png")));
		btnNewButton_1_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent evt) {
				deleteActionPerformed(evt);
			}
		});
		btnNewButton_1_2.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton_1_2.setBounds(559, 252, 95, 25);
		panel_1.add(btnNewButton_1_2);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("用户ID");
		lblNewLabel.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel.setBounds(162, 34, 56, 15);
		panel.add(lblNewLabel);
		
		s_IDTxt = new JTextField();
		s_IDTxt.setBounds(218, 32, 126, 21);
		panel.add(s_IDTxt);
		s_IDTxt.setColumns(10);
		
		JButton btnNewButton = new JButton("搜索");
		btnNewButton.setIcon(new ImageIcon(AdministratorInterFrm.class.getResource("/com/niit/images/Look1.png")));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				administratorSearchActionPerformed(e);
			}
		});
		btnNewButton.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton.setBounds(449, 32, 95, 25);
		panel.add(btnNewButton);
		
		administratordaotable = new JTable();
		administratordaotable.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent emt) {
				AdministratorTableMousePressed(emt);
			}
		});
		administratordaotable.setModel(new DefaultTableModel(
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
		scrollPane.setViewportView(administratordaotable);
		getContentPane().setLayout(groupLayout);

		this.fillTable(new AdministratorPojo());
	}
	
	private void deleteActionPerformed(ActionEvent evt) {
		String id3 = this.userIDTxt.getText();
		if(StrUtil.isEmpty(id3)) {
			JOptionPane.showMessageDialog(null, "请选择要删除的信息");
			return;
		}
		int n = JOptionPane.showConfirmDialog(null, "是否删除");
		if(n == 0) {
			AdministratorServiceImpI impI = new AdministratorServiceImpI();
			impI.delete(id3);
			this.fillTable(new AdministratorPojo());
		}
		
	}

	private void updateActionPerformed(ActionEvent evt) {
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
			
			AdministratorPojo administrator = new AdministratorPojo(id2,psw,name,phone,adress,email,time,type,petid);
			AdministratorServiceImpI impI = new AdministratorServiceImpI();
			impI.revise(administrator);
			//刷新
			this.fillTable(new AdministratorPojo());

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

	//表格行点击处理
	private void AdministratorTableMousePressed(MouseEvent met) {
		int row = this.administratordaotable.getSelectedRow();
		this.userIDTxt.setText((String) administratordaotable.getValueAt(row, 0));
		this.PswTxt.setText((String) administratordaotable.getValueAt(row, 1));
		this.userNameTxt.setText((String) administratordaotable.getValueAt(row, 2));
		this.phoneTxt.setText((String) administratordaotable.getValueAt(row, 3));
		this.adressTxt.setText((String) administratordaotable.getValueAt(row, 4));
		this.emailTxt.setText((String) administratordaotable.getValueAt(row, 5));
		this.timeTxt.setText((String) administratordaotable.getValueAt(row, 6));
		this.typeTxt.setText((String) administratordaotable.getValueAt(row, 8));
		this.petIDTxt.setText((String) administratordaotable.getValueAt(row, 7));
	}
	
	//搜索方法
	private void administratorSearchActionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		String id = this.s_IDTxt.getText();
		AdministratorPojo administrator = new AdministratorPojo(id);
		this.fillTable(administrator);
	}
	
	//表单初始化
	private void fillTable(AdministratorPojo administrator) {
		DefaultTableModel dtm = (DefaultTableModel) administratordaotable.getModel();
		dtm.setRowCount(0);
		Connection conn = null;
		AdministratorImplDao impl = new AdministratorImplDao();
//		String sql = "select * from individual;";
		try {
			conn = JDBCUtils.getConn();
			ResultSet rs =impl.list(administrator);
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
	
	public void administratorDele() {
		JOptionPane.showConfirmDialog(this, "删除成功");
	}
	
	public void administratorDeleNot() {
		JOptionPane.showConfirmDialog(this, "该用户不存在");
	}
	
	public void administratorDeleFail() {
		JOptionPane.showConfirmDialog(this, "删除失败");
	}
	
	public void administratorUpdate() {
		JOptionPane.showConfirmDialog(this, "修改成功");
	}
	
	public void administratorUpdateFail() {
		JOptionPane.showConfirmDialog(this, "修改失败");
	}
}
