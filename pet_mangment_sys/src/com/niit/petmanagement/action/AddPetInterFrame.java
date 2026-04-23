package com.niit.petmanagement.action;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.HeadlessException;

import javax.swing.LayoutStyle.ComponentPlacement;

import com.niit.common.util.StrUtil;
import com.niit.petmanagement.dao.PetDao;
import com.niit.petmanagement.pojo.PetVOPojo;

import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import java.awt.Color;

public class AddPetInterFrame extends JInternalFrame {
	private JTextField nameTxt;
	private JTextField idTxt;
	private JTextField ageTxt;
	private JTextField petStateTxt;
	private JTextField genderTxt;
	private JTextField birthdayTxt;
	private JTextField petTypeTxt;
	private JTextField admissionTimeTxt;
	private JTextField userIdTxt;

	
	/**
	 * Create the frame.
	 */
	public AddPetInterFrame() {
		setIconifiable(true);
		setClosable(true);
		setTitle("\u6DFB\u52A0\u5BA0\u7269\u9875\u9762");
		setBounds(100, 100, 842, 592);
		
		JLabel lblNewLabel = new JLabel("添加宠物");
		lblNewLabel.setFont(new Font("微软雅黑", Font.BOLD, 24));
		
		JLabel petname = new JLabel("宠物姓名：");
		petname.setFont(new Font("微软雅黑", Font.PLAIN, 20));
		
		nameTxt = new JTextField();
		nameTxt.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		nameTxt.setColumns(10);
		
		JLabel petId = new JLabel("宠物ID：");
		petId.setFont(new Font("微软雅黑", Font.PLAIN, 20));
		
		idTxt = new JTextField();
		idTxt.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		idTxt.setColumns(10);
		
		JLabel petage = new JLabel("宠物年龄：");
		petage.setFont(new Font("微软雅黑", Font.PLAIN, 20));
		
		ageTxt = new JTextField();
		ageTxt.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		ageTxt.setColumns(10);
		
		JLabel petState = new JLabel("宠物状态：");
		petState.setFont(new Font("微软雅黑", Font.PLAIN, 20));
		
		petStateTxt = new JTextField();
		petStateTxt.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		petStateTxt.setColumns(10);
		
		JLabel petGender = new JLabel("宠物性别：");
		petGender.setFont(new Font("微软雅黑", Font.PLAIN, 20));
		
		genderTxt = new JTextField();
		genderTxt.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		genderTxt.setColumns(10);
		
		JLabel birthday = new JLabel("宠物生日：");
		birthday.setFont(new Font("微软雅黑", Font.PLAIN, 20));
		
		birthdayTxt = new JTextField();
		birthdayTxt.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		birthdayTxt.setColumns(10);
		
		JLabel petType = new JLabel("宠物种类：");
		petType.setFont(new Font("微软雅黑", Font.PLAIN, 20));
		
		petTypeTxt = new JTextField();
		petTypeTxt.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		petTypeTxt.setColumns(10);
		
		JLabel admissionTime = new JLabel("入园时间：");
		admissionTime.setFont(new Font("微软雅黑", Font.PLAIN, 20));
		
		admissionTimeTxt = new JTextField();
		admissionTimeTxt.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		admissionTimeTxt.setColumns(10);
		
		JLabel userId = new JLabel("所属主人：");
		userId.setFont(new Font("微软雅黑", Font.PLAIN, 20));
		
		userIdTxt = new JTextField();
		userIdTxt.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		userIdTxt.setColumns(10);
		
		JButton btnNewButton = new JButton("添加");
		btnNewButton.setBackground(new Color(255, 255, 255));
		btnNewButton.setIcon(new ImageIcon(AddPetInterFrame.class.getResource("/com/niit/images/Addition.png")));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			     String id = idTxt.getText();
			     String name = nameTxt.getText();
	                PetVOPojo petVO = new PetVOPojo();
	                petVO.setId(idTxt.getText());
	                petVO.setName(nameTxt.getText());     
	                petVO.setAge(ageTxt.getText());
	                petVO.setGender(genderTxt.getText());
	                petVO.setPetType(petTypeTxt.getText());
	                petVO.setPetState(petStateTxt.getText());
	                petVO.setBirthday(birthdayTxt.getText());
	                petVO.setAdmissionTime(admissionTimeTxt.getText());
	                petVO.setUserId(userIdTxt.getText());
	                //ִ执行添加
	                PetDao s = new PetDao();
						try {
							if(StrUtil.isEmpty(id)) {
								JOptionPane.showMessageDialog(null, "宠物ID不能为空");
								return;
								
							}
							if(StrUtil.isEmpty(name)) {
								JOptionPane.showMessageDialog(null, "宠物姓名不能为空");
								return;
								
							}
							if(s.add(petVO)){
							    JOptionPane.showMessageDialog(null, "宠物添加成功!");
							    dispose();
							}else {
							    JOptionPane.showMessageDialog(null, "宠物添加失败,宠物ID已存在！");
							}
							
						} catch (HeadlessException e1) {
							e1.printStackTrace();
						}
			}
		});
		btnNewButton.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		
		JButton btnNewButton_1 = new JButton("关闭");
		btnNewButton_1.setBackground(new Color(255, 255, 255));
		btnNewButton_1.setIcon(new ImageIcon(AddPetInterFrame.class.getResource("/com/niit/images/Fail.png")));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnNewButton_1.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		
		JButton btnNewButton_2 = new JButton("重置");
		btnNewButton_2.setBackground(new Color(255, 255, 255));
		btnNewButton_2.setIcon(new ImageIcon(AddPetInterFrame.class.getResource("/com/niit/images/Reset.png")));
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				resetValueActionPerformed(e);
			}
		});
		btnNewButton_2.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(51)
					.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING)
						.addGroup(groupLayout.createSequentialGroup()
							.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING, false)
								.addComponent(userId, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(petage, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(petGender, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(petType, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
							.addGap(10))
						.addGroup(groupLayout.createSequentialGroup()
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
								.addComponent(petId)
								.addComponent(lblNewLabel, GroupLayout.PREFERRED_SIZE, 107, GroupLayout.PREFERRED_SIZE))
							.addGap(4)))
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addGroup(groupLayout.createSequentialGroup()
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING, false)
								.addComponent(ageTxt)
								.addComponent(userIdTxt)
								.addComponent(petTypeTxt)
								.addComponent(genderTxt, Alignment.TRAILING)
								.addComponent(idTxt, GroupLayout.PREFERRED_SIZE, 222, GroupLayout.PREFERRED_SIZE))
							.addGap(58)
							.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING, false)
								.addComponent(petname, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(petState, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(birthday, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(admissionTime, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(35)
							.addComponent(btnNewButton, GroupLayout.PREFERRED_SIZE, 109, GroupLayout.PREFERRED_SIZE)
							.addGap(82)
							.addComponent(btnNewButton_2, GroupLayout.PREFERRED_SIZE, 106, GroupLayout.PREFERRED_SIZE)))
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(18)
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING, false)
								.addComponent(admissionTimeTxt)
								.addComponent(birthdayTxt)
								.addComponent(petStateTxt)
								.addComponent(nameTxt, GroupLayout.DEFAULT_SIZE, 218, Short.MAX_VALUE)))
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(46)
							.addComponent(btnNewButton_1, GroupLayout.PREFERRED_SIZE, 109, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap(52, Short.MAX_VALUE))
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(14)
					.addComponent(lblNewLabel, GroupLayout.PREFERRED_SIZE, 57, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING)
						.addGroup(groupLayout.createSequentialGroup()
							.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
								.addComponent(idTxt, GroupLayout.PREFERRED_SIZE, 38, GroupLayout.PREFERRED_SIZE)
								.addComponent(nameTxt, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE)
								.addComponent(petname, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE)
								.addComponent(petId, GroupLayout.PREFERRED_SIZE, 38, GroupLayout.PREFERRED_SIZE))
							.addGap(28)
							.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
								.addComponent(ageTxt, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE)
								.addComponent(petStateTxt, GroupLayout.PREFERRED_SIZE, 37, GroupLayout.PREFERRED_SIZE)
								.addComponent(petage, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE)
								.addComponent(petState, GroupLayout.PREFERRED_SIZE, 38, GroupLayout.PREFERRED_SIZE))
							.addGap(33)
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
								.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
									.addComponent(genderTxt, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE)
									.addComponent(petGender, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE))
								.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
									.addComponent(birthdayTxt, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
									.addComponent(birthday, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE)))
							.addGap(36)
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
								.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
									.addComponent(admissionTime, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE)
									.addComponent(admissionTimeTxt, GroupLayout.PREFERRED_SIZE, 38, GroupLayout.PREFERRED_SIZE))
								.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
									.addComponent(petTypeTxt, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE)
									.addComponent(petType, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE)))
							.addGap(36)
							.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
								.addComponent(userIdTxt, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE)
								.addComponent(userId, GroupLayout.PREFERRED_SIZE, 50, GroupLayout.PREFERRED_SIZE))
							.addContainerGap(135, Short.MAX_VALUE))
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(388)
							.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
								.addComponent(btnNewButton_2, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE)
								.addComponent(btnNewButton_1, GroupLayout.PREFERRED_SIZE, 45, GroupLayout.PREFERRED_SIZE)
								.addComponent(btnNewButton, GroupLayout.PREFERRED_SIZE, 48, GroupLayout.PREFERRED_SIZE))
							.addGap(52))))
		);
		getContentPane().setLayout(groupLayout);

	}
	protected void resetValueActionPerformed(ActionEvent e) {
		 this.idTxt.setText("");
		 this.nameTxt.setText("");
		 this.ageTxt.setText(""); 
		 this.genderTxt.setText(""); 
		 this.userIdTxt.setText("");
		 this.petTypeTxt.setText(""); 
		 this.petStateTxt.setText(""); 
		 this.birthdayTxt.setText(""); 
		 this.admissionTimeTxt.setText(""); 
	}

}
