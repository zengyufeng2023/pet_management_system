package com.niit.petmanagement.action;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.BorderLayout;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import java.awt.Font;
import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.niit.common.util.JDBCUtils;
import com.niit.common.util.StrUtil;
import com.niit.petmanagement.dao.PetDao;
import com.niit.petmanagement.pojo.PetVOPojo;
import com.niit.petmanagement.service.PetService;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;
import javax.swing.border.EtchedBorder;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class SearchPetInterFrame extends JInternalFrame {
	private JTextField table;
	private JTextField getSelectedRow;
	private JTextField c_petIdTxt;
	private JTable petTable;
	private List<PetVOPojo> list;
	private JTextField petIdTxt;
	private JTextField petNameTxt;
	private JTextField petAgeTxt;
	private JTextField petGenderTxt;
	private JTextField userIdTxt;
	private JTextField petTypeTxt;
	private JTextField petStateTxt;
	private JTextField birthdayTxt;
	private JTextField admissionTimeTxt;


	/**
	 * Create the frame.
	 */
	public SearchPetInterFrame() {
		setIconifiable(true);
		setClosable(true);
		setTitle("查询/修改宠物页面");
		setBounds(350, 0, 787, 763);
		
		JLabel lblNewLabel_2 = new JLabel("\u67E5\u8BE2\u5BA0\u7269\u4FE1\u606F");
		lblNewLabel_2.setFont(new Font("微软雅黑", Font.BOLD, 17));
		
		JScrollPane scrollPane = new JScrollPane();
		
		JScrollPane table = new JScrollPane();
		
		JLabel lblNewLabel_1_1 = new JLabel("请输入要查询的宠物id:");
		lblNewLabel_1_1.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		
		c_petIdTxt = new JTextField();
		c_petIdTxt.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		c_petIdTxt.setColumns(10);
		
		JButton btnNewButton_1 = new JButton("\u67E5\u8BE2");
		btnNewButton_1.setIcon(new ImageIcon(SearchPetInterFrame.class.getResource("/com/niit/images/Look1.png")));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				petSearchActionPerformed(e);
			}
		});
		btnNewButton_1.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		
		JTextPane textPane = new JTextPane();
		
		petTable = new JTable();
		petTable.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				showPet(e);
			}
		});
		petTable.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"\u5BA0\u7269ID", "\u5BA0\u7269\u59D3\u540D", "\u5BA0\u7269\u5E74\u9F84", "\u5BA0\u7269\u6027\u522B", "\u5BA0\u7269\u79CD\u7C7B", "\u5BA0\u7269\u72B6\u6001", "\u751F\u65E5", "\u5165\u56ED\u65F6\u95F4", "\u6240\u5C5E\u4E3B\u4EBA"
			}
		));
		petTable.getColumnModel().getColumn(0).setPreferredWidth(50);
		petTable.getColumnModel().getColumn(1).setPreferredWidth(59);
		petTable.getColumnModel().getColumn(2).setPreferredWidth(61);
		petTable.getColumnModel().getColumn(3).setPreferredWidth(62);
		table.setViewportView(petTable);
		
		JPanel panel = new JPanel();
		panel.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "\u4FEE\u6539\u5BA0\u7269\u4FE1\u606F", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		
		JButton btnNewButton_1_1 = new JButton("\u5173\u95ED");
		btnNewButton_1_1.setIcon(new ImageIcon(SearchPetInterFrame.class.getResource("/com/niit/images/Fail.png")));
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnNewButton_1_1.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		
		JLabel petId = new JLabel("请输入要修改的宠物ID：");
		petId.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		
		petIdTxt = new JTextField();
		petIdTxt.setEditable(false);
		petIdTxt.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		petIdTxt.setColumns(10);
		
		JLabel petname = new JLabel("宠物姓名:");
		petname.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		
		petNameTxt = new JTextField();
		petNameTxt.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		petNameTxt.setColumns(10);
		
		JLabel petage = new JLabel("宠物年龄:");
		petage.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		
		JLabel petGender = new JLabel("宠物性别:");
		petGender.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		
		JLabel userId = new JLabel("所属用户:");
		userId.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		
		JLabel petType = new JLabel("宠物种类:");
		petType.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		
		petAgeTxt = new JTextField();
		petAgeTxt.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		petAgeTxt.setColumns(10);
		
		petGenderTxt = new JTextField();
		petGenderTxt.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		petGenderTxt.setColumns(10);
		
		userIdTxt = new JTextField();
		userIdTxt.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		userIdTxt.setColumns(10);
		
		petTypeTxt = new JTextField();
		petTypeTxt.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		petTypeTxt.setColumns(10);
		
		JLabel petState = new JLabel("宠物状态:");
		petState.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		
		JLabel birthday = new JLabel("宠物生日:");
		birthday.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		
		JLabel admissionTime = new JLabel("入园时间:");
		admissionTime.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		
		petStateTxt = new JTextField();
		petStateTxt.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		petStateTxt.setColumns(10);
		
		birthdayTxt = new JTextField();
		birthdayTxt.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		birthdayTxt.setColumns(10);
		
	    admissionTimeTxt = new JTextField();
		admissionTimeTxt.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		admissionTimeTxt.setColumns(10);
		
		JButton btnNewButton = new JButton("修改");
		btnNewButton.setIcon(new ImageIcon(SearchPetInterFrame.class.getResource("/com/niit/images/Modify.png")));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 String id = petIdTxt.getText();
				    PetVOPojo petVO = new PetVOPojo();
	                petVO.setId(petIdTxt.getText());
	                petVO.setName(petNameTxt.getText());     
	                petVO.setAge(petAgeTxt.getText());
	                petVO.setGender(petGenderTxt.getText());
	                petVO.setPetType(petTypeTxt.getText());
	                petVO.setPetState(petStateTxt.getText());
	                petVO.setBirthday(birthdayTxt.getText());
	                petVO.setAdmissionTime(admissionTimeTxt.getText());
	                petVO.setUserId(userIdTxt.getText());
	                PetDao s = new PetDao();
						try {
							int result = s.modifyPet(petVO);
							if(StrUtil.isEmpty(id)) {
								JOptionPane.showMessageDialog(null, "请输入要修改的宠物ID");
								return;
							}
							if(result == 1){
							    JOptionPane.showMessageDialog(null, "宠物修改成功!");
							   
							}else {
							    JOptionPane.showMessageDialog(null, "宠物修改失败，该ID不存在！");
							}
						} catch (HeadlessException e1) {
							e1.printStackTrace();
						}
			}
		});
		btnNewButton.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		
		JButton btnNewButton_2 = new JButton("重置");
		btnNewButton_2.setIcon(new ImageIcon(SearchPetInterFrame.class.getResource("/com/niit/images/Reset.png")));
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				resetValueActionPerformed(e);
			}
		});
		btnNewButton_2.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		GroupLayout gl_panel = new GroupLayout(panel);
		gl_panel.setHorizontalGroup(
			gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel.createSequentialGroup()
							.addComponent(petId)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(petIdTxt, GroupLayout.PREFERRED_SIZE, 69, GroupLayout.PREFERRED_SIZE)
							.addContainerGap(473, Short.MAX_VALUE))
						.addGroup(gl_panel.createSequentialGroup()
							.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
								.addGroup(gl_panel.createParallelGroup(Alignment.LEADING, false)
									.addGroup(gl_panel.createSequentialGroup()
										.addComponent(petage, GroupLayout.PREFERRED_SIZE, 79, GroupLayout.PREFERRED_SIZE)
										.addPreferredGap(ComponentPlacement.RELATED)
										.addComponent(petAgeTxt, GroupLayout.PREFERRED_SIZE, 168, GroupLayout.PREFERRED_SIZE))
									.addGroup(gl_panel.createSequentialGroup()
										.addComponent(petname, GroupLayout.PREFERRED_SIZE, 79, GroupLayout.PREFERRED_SIZE)
										.addPreferredGap(ComponentPlacement.RELATED)
										.addComponent(petNameTxt)))
								.addGroup(gl_panel.createSequentialGroup()
									.addComponent(petGender, GroupLayout.PREFERRED_SIZE, 79, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.RELATED)
									.addComponent(petGenderTxt, GroupLayout.PREFERRED_SIZE, 168, GroupLayout.PREFERRED_SIZE))
								.addGroup(gl_panel.createSequentialGroup()
									.addComponent(userId, GroupLayout.PREFERRED_SIZE, 79, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.RELATED)
									.addComponent(userIdTxt, GroupLayout.PREFERRED_SIZE, 168, GroupLayout.PREFERRED_SIZE)))
							.addPreferredGap(ComponentPlacement.RELATED, 104, Short.MAX_VALUE)
							.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
								.addGroup(gl_panel.createSequentialGroup()
									.addComponent(petType, GroupLayout.PREFERRED_SIZE, 79, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.RELATED)
									.addComponent(petTypeTxt, GroupLayout.PREFERRED_SIZE, 168, GroupLayout.PREFERRED_SIZE))
								.addGroup(gl_panel.createSequentialGroup()
									.addComponent(petState, GroupLayout.PREFERRED_SIZE, 79, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.RELATED)
									.addComponent(petStateTxt, GroupLayout.PREFERRED_SIZE, 168, GroupLayout.PREFERRED_SIZE))
								.addGroup(gl_panel.createSequentialGroup()
									.addComponent(birthday, GroupLayout.PREFERRED_SIZE, 79, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.RELATED)
									.addComponent(birthdayTxt, GroupLayout.PREFERRED_SIZE, 168, GroupLayout.PREFERRED_SIZE))
								.addGroup(gl_panel.createSequentialGroup()
									.addComponent(admissionTime, GroupLayout.PREFERRED_SIZE, 79, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.RELATED)
									.addComponent(admissionTimeTxt, GroupLayout.PREFERRED_SIZE, 168, GroupLayout.PREFERRED_SIZE)))
							.addContainerGap(117, Short.MAX_VALUE))))
				.addGroup(gl_panel.createSequentialGroup()
					.addGap(207)
					.addComponent(btnNewButton, GroupLayout.PREFERRED_SIZE, 96, GroupLayout.PREFERRED_SIZE)
					.addGap(74)
					.addComponent(btnNewButton_2, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(238, Short.MAX_VALUE))
		);
		gl_panel.setVerticalGroup(
			gl_panel.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_panel.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
						.addComponent(petId, GroupLayout.PREFERRED_SIZE, 39, GroupLayout.PREFERRED_SIZE)
						.addComponent(petIdTxt, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
						.addComponent(petname, GroupLayout.PREFERRED_SIZE, 29, GroupLayout.PREFERRED_SIZE)
						.addComponent(petNameTxt, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(petType, GroupLayout.PREFERRED_SIZE, 29, GroupLayout.PREFERRED_SIZE)
						.addComponent(petTypeTxt, GroupLayout.PREFERRED_SIZE, 29, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel.createParallelGroup(Alignment.TRAILING)
							.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
								.addComponent(petAgeTxt, GroupLayout.PREFERRED_SIZE, 29, GroupLayout.PREFERRED_SIZE)
								.addComponent(petState, GroupLayout.PREFERRED_SIZE, 29, GroupLayout.PREFERRED_SIZE))
							.addComponent(petage, GroupLayout.PREFERRED_SIZE, 29, GroupLayout.PREFERRED_SIZE))
						.addComponent(petStateTxt, GroupLayout.PREFERRED_SIZE, 29, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel.createSequentialGroup()
							.addComponent(birthdayTxt, GroupLayout.PREFERRED_SIZE, 29, GroupLayout.PREFERRED_SIZE)
							.addGap(18)
							.addComponent(admissionTimeTxt, GroupLayout.PREFERRED_SIZE, 29, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel.createSequentialGroup()
							.addComponent(birthday, GroupLayout.PREFERRED_SIZE, 29, GroupLayout.PREFERRED_SIZE)
							.addGap(18)
							.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
								.addComponent(admissionTime, GroupLayout.PREFERRED_SIZE, 29, GroupLayout.PREFERRED_SIZE)
								.addComponent(userIdTxt, GroupLayout.PREFERRED_SIZE, 29, GroupLayout.PREFERRED_SIZE)
								.addComponent(userId, GroupLayout.PREFERRED_SIZE, 29, GroupLayout.PREFERRED_SIZE)))
						.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
							.addComponent(petGender, GroupLayout.PREFERRED_SIZE, 29, GroupLayout.PREFERRED_SIZE)
							.addComponent(petGenderTxt, GroupLayout.PREFERRED_SIZE, 29, GroupLayout.PREFERRED_SIZE)))
					.addGap(18)
					.addGroup(gl_panel.createParallelGroup(Alignment.LEADING, false)
						.addComponent(btnNewButton_2, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
						.addComponent(btnNewButton, GroupLayout.DEFAULT_SIZE, 39, Short.MAX_VALUE))
					.addContainerGap(34, Short.MAX_VALUE))
		);
		panel.setLayout(gl_panel);
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(10)
					.addComponent(textPane, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(table, GroupLayout.PREFERRED_SIZE, 716, GroupLayout.PREFERRED_SIZE)
					.addGap(787)
					.addComponent(scrollPane, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(23)
					.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING)
						.addComponent(panel, GroupLayout.PREFERRED_SIZE, 716, GroupLayout.PREFERRED_SIZE)
						.addComponent(btnNewButton_1_1)))
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(20)
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addComponent(lblNewLabel_2, GroupLayout.PREFERRED_SIZE, 119, GroupLayout.PREFERRED_SIZE)
						.addGroup(groupLayout.createSequentialGroup()
							.addComponent(lblNewLabel_1_1, GroupLayout.PREFERRED_SIZE, 168, GroupLayout.PREFERRED_SIZE)
							.addGap(18)
							.addComponent(c_petIdTxt, GroupLayout.PREFERRED_SIZE, 132, GroupLayout.PREFERRED_SIZE)
							.addGap(50)
							.addComponent(btnNewButton_1)))
					.addGap(1055))
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(17)
					.addComponent(lblNewLabel_2, GroupLayout.PREFERRED_SIZE, 37, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING)
						.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
							.addComponent(c_petIdTxt, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addComponent(btnNewButton_1))
						.addGroup(groupLayout.createSequentialGroup()
							.addComponent(lblNewLabel_1_1, GroupLayout.PREFERRED_SIZE, 33, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.UNRELATED)))
					.addGap(16)
					.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING)
						.addGroup(groupLayout.createSequentialGroup()
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
								.addGroup(groupLayout.createSequentialGroup()
									.addGap(110)
									.addComponent(textPane, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
								.addGroup(groupLayout.createSequentialGroup()
									.addGap(57)
									.addComponent(scrollPane, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
							.addGap(21))
						.addGroup(groupLayout.createSequentialGroup()
							.addComponent(table, GroupLayout.PREFERRED_SIZE, 248, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.UNRELATED)))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(panel, GroupLayout.PREFERRED_SIZE, 306, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addComponent(btnNewButton_1_1, GroupLayout.PREFERRED_SIZE, 39, GroupLayout.PREFERRED_SIZE)
					.addGap(21))
		);
		getContentPane().setLayout(groupLayout);
		this.fillTable(new PetVOPojo());

	}
	

	


	protected void petSearchActionPerformed(ActionEvent e) {
		String id = this.c_petIdTxt.getText();
		PetVOPojo petVO = new PetVOPojo(id);
		this.fillTable(petVO);		
	}

	private void fillTable(PetVOPojo petVO) {
		DefaultTableModel dtm = (DefaultTableModel) petTable.getModel();
		dtm.setRowCount(0);
		Connection conn = null;
		 PetDao pd = new PetDao();
		try {
			conn = JDBCUtils.getConn();
			ResultSet rs =pd.list(petVO);
			while (rs.next()) {
				Vector v = new Vector();
				v.add(rs.getString("id"));
				v.add(rs.getString("pet_name"));
				v.add(rs.getString("age"));
				v.add(rs.getString("gender"));
				v.add(rs.getString("pet_type"));
				v.add(rs.getString("pet_state"));
				v.add(rs.getString("birthday"));
				v.add(rs.getString("admission_time"));
				v.add(rs.getString("user_id"));
				dtm.addRow(v);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			JDBCUtils.close(conn, null, null);
		}
		
	}
	
	protected void showPet(MouseEvent e) {
		int row = this.petTable.getSelectedRow();
		this.petIdTxt.setText((String) petTable.getValueAt(row, 0));
		this.petNameTxt.setText((String) petTable.getValueAt(row, 1));
		this.petAgeTxt.setText((String) petTable.getValueAt(row, 2));
		this.petGenderTxt.setText((String) petTable.getValueAt(row, 3));
		this.petTypeTxt.setText((String) petTable.getValueAt(row, 4));
		this.petStateTxt.setText((String) petTable.getValueAt(row, 5));
		this.birthdayTxt.setText((String) petTable.getValueAt(row, 6));
		this.admissionTimeTxt.setText((String) petTable.getValueAt(row, 7));
		this.userIdTxt.setText((String) petTable.getValueAt(row, 8));
		
	}
	protected void resetValueActionPerformed(ActionEvent e) {
		 this.petIdTxt.setText("");
		 this.petNameTxt.setText("");
		 this.petAgeTxt.setText(""); 
		 this.petGenderTxt.setText(""); 
		 this.userIdTxt.setText("");
		 this.petTypeTxt.setText(""); 
		 this.petStateTxt.setText(""); 
		 this.birthdayTxt.setText(""); 
		 this.admissionTimeTxt.setText(""); 
	}

}
	



