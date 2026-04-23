package com.niit.login.action.interframe;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.DefaultComboBoxModel;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;

import com.niit.common.util.StrUtil;
import com.niit.login.model.TypeLogin;
import com.niit.login.pojo.AdministratorPojo;
import com.niit.login.pojo.IndividualPojo;
import com.niit.login.pojo.WorkerPojo;
import com.niit.login.service.AdministratorServiceImpI;
import com.niit.login.service.IndividualServiceImpl;
import com.niit.login.service.WorkerServiceImpl;

import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JPasswordField;
import javax.swing.ImageIcon;

public class UserAddInterFrm extends JInternalFrame {
	private JTextField idTxt;
	private JTextField nameTxt;
	private JTextField phoneTxt;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JTextField adressTxt;
	private JTextField emailTxt;
	private JTextField timeTxt;
	private JLabel lblNewLabel_4;
	private JLabel lblNewLabel_5;
	private JLabel lblNewLabel_6;
	private JLabel lblNewLabel_7;
	private JLabel lblNewLabel_8;
	private JTextField petIdTxt;
	private JComboBox typeJcb;
	private JPasswordField pswTxt;

	/**
	 * Create the frame.
	 */
	public UserAddInterFrm() {
		setClosable(true);
		setIconifiable(true);
		setTitle("用户添加");
		setBounds(100, 100, 396, 541);
		
		JLabel lblNewLabel = new JLabel("用户ID：");
		lblNewLabel.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel.setBounds(98, 42, 66, 16);
		
		idTxt = new JTextField();
		idTxt.setBounds(174, 37, 110, 21);
		idTxt.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("用户密码：");
		lblNewLabel_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1.setBounds(88, 82, 76, 20);
		getContentPane().setLayout(null);
		getContentPane().add(lblNewLabel_1);
		getContentPane().add(lblNewLabel);
		getContentPane().add(idTxt);
		
		nameTxt = new JTextField();
		nameTxt.setText("");
		nameTxt.setColumns(10);
		nameTxt.setBounds(174, 118, 110, 21);
		getContentPane().add(nameTxt);
		
		phoneTxt = new JTextField();
		phoneTxt.setText("");
		phoneTxt.setColumns(10);
		phoneTxt.setBounds(174, 160, 110, 20);
		getContentPane().add(phoneTxt);
		
		lblNewLabel_2 = new JLabel("用户姓名：");
		lblNewLabel_2.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_2.setBounds(88, 122, 76, 20);
		getContentPane().add(lblNewLabel_2);
		
		lblNewLabel_3 = new JLabel("用户手机号：");
		lblNewLabel_3.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_3.setBounds(73, 164, 91, 20);
		getContentPane().add(lblNewLabel_3);
		
		adressTxt = new JTextField();
		adressTxt.setText("");
		adressTxt.setColumns(10);
		adressTxt.setBounds(174, 201, 150, 21);
		getContentPane().add(adressTxt);
		
		emailTxt = new JTextField();
		emailTxt.setText("");
		emailTxt.setColumns(10);
		emailTxt.setBounds(174, 242, 110, 21);
		getContentPane().add(emailTxt);
		
		timeTxt = new JTextField();
		timeTxt.setText("");
		timeTxt.setColumns(10);
		timeTxt.setBounds(174, 283, 110, 21);
		getContentPane().add(timeTxt);
		
		lblNewLabel_4 = new JLabel("用户住址：");
		lblNewLabel_4.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_4.setBounds(88, 205, 76, 20);
		getContentPane().add(lblNewLabel_4);
		
		lblNewLabel_5 = new JLabel("用户邮箱：");
		lblNewLabel_5.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_5.setBounds(88, 246, 76, 20);
		getContentPane().add(lblNewLabel_5);
		
		lblNewLabel_6 = new JLabel("创建时间：");
		lblNewLabel_6.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_6.setBounds(88, 287, 76, 20);
		getContentPane().add(lblNewLabel_6);
		
		lblNewLabel_7 = new JLabel("用户类型：");
		lblNewLabel_7.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_7.setBounds(88, 328, 76, 20);
		getContentPane().add(lblNewLabel_7);
		
		JButton btnNewButton = new JButton("添加");
		btnNewButton.setIcon(new ImageIcon(UserAddInterFrm.class.getResource("/com/niit/images/Addition.png")));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				userAddActionPerformed(e);
			}
		});
		btnNewButton.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton.setBounds(73, 443, 95, 25);
		getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("重置");
		btnNewButton_1.setIcon(new ImageIcon(UserAddInterFrm.class.getResource("/com/niit/images/Reset.png")));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				resetValueActionPerformed(e);
			}
		});
		btnNewButton_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton_1.setBounds(210, 443, 95, 25);
		getContentPane().add(btnNewButton_1);
		
		lblNewLabel_8 = new JLabel("宠物ID：");
		lblNewLabel_8.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_8.setBounds(103, 369, 76, 20);
		getContentPane().add(lblNewLabel_8);
		
		petIdTxt = new JTextField();
		petIdTxt.setText("");
		petIdTxt.setColumns(10);
		petIdTxt.setBounds(174, 368, 110, 21);
		getContentPane().add(petIdTxt);
		
		typeJcb = new JComboBox();
		typeJcb.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		typeJcb.setModel(new DefaultComboBoxModel(new TypeLogin [] {TypeLogin.ADMIN,TypeLogin.USER,TypeLogin.WORDER}));
		typeJcb.setBounds(174, 323, 110, 25);
		getContentPane().add(typeJcb);
		
		pswTxt = new JPasswordField();
		pswTxt.setBounds(174, 79, 110, 21);
		getContentPane().add(pswTxt);

	}

	//重置
	private void resetValueActionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		this.idTxt.setText("");
		this.pswTxt.setText("");
		this.nameTxt.setText("");
		this.phoneTxt.setText("");
		this.adressTxt.setText("");
		this.emailTxt.setText("");
		this.timeTxt.setText("");
		this.typeJcb.setSelectedIndex(0);
		this.petIdTxt.setText("");
	}

	//用户添加处理
	private void userAddActionPerformed(ActionEvent evt) {
		if("个人".equals(typeJcb.getSelectedItem().toString())) {
		// TODO Auto-generated method stub
		String id =  this.idTxt.getText();
		String psw = this.pswTxt.getText();
		String name = this.nameTxt.getText();
		String phone = this.phoneTxt.getText();
		String adress = this.adressTxt.getText();
		String email = this.emailTxt.getText();
		String time = this.timeTxt.getText();
		String type = this.typeJcb.getSelectedItem().toString();
		String petid = this.petIdTxt.getText();
		if(StrUtil.isEmpty(id)) {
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
		
//		if(Utils.isEmpty(type)) {
//			JOptionPane.showMessageDialog(null, "用户类型不能为空");
//			return;
//		}
		
		IndividualPojo individual = new IndividualPojo(id,psw,name,phone,adress,email,time,type,petid);
		IndividualServiceImpl impl = new IndividualServiceImpl();
		impl.add(individual);
	}
		
	if("工作人员".equals(typeJcb.getSelectedItem().toString())) {
		// TODO Auto-generated method stub
		String id1 =  this.idTxt.getText();
		String psw1 = this.pswTxt.getText();
		String name1 = this.nameTxt.getText();
		String phone1 = this.phoneTxt.getText();
		String adress1 = this.adressTxt.getText();
		String email1 = this.emailTxt.getText();
		String time1 = this.timeTxt.getText();
		String type1 = this.typeJcb.getSelectedItem().toString();
		String petid1 = this.petIdTxt.getText();
		if(StrUtil.isEmpty(id1)) {
			JOptionPane.showMessageDialog(null, "用户ID不能为空");
			return;
		}
		
		if(StrUtil.isEmpty(psw1)) {
			JOptionPane.showMessageDialog(null, "用户密码不能为空");
			return;
		}
		
		if(StrUtil.isEmpty(name1)) {
			JOptionPane.showMessageDialog(null, "用户名不能为空");
			return;
		}
		
		if(StrUtil.isEmpty(phone1)) {
			JOptionPane.showMessageDialog(null, "用户手机号不能为空");
			return;
		}
		
		if(StrUtil.isEmpty(adress1)) {
			JOptionPane.showMessageDialog(null, "用户住址不能为空");
			return;
		}
		
//		if(Utils.isEmpty(type1)) {
//			JOptionPane.showMessageDialog(null, "用户类型不能为空");
//			return;
//		}
		
		WorkerPojo worker = new WorkerPojo(id1,psw1,name1,phone1,adress1,email1,time1,type1,petid1);
		WorkerServiceImpl impl1 = new WorkerServiceImpl();
		impl1.add(worker);
	}
	
	if("管理员".equals(typeJcb.getSelectedItem().toString())) {
		// TODO Auto-generated method stub
		String id =  this.idTxt.getText();
		String psw = this.pswTxt.getText();
		String name = this.nameTxt.getText();
		String phone = this.phoneTxt.getText();
		String adress = this.adressTxt.getText();
		String email = this.emailTxt.getText();
		String time = this.timeTxt.getText();
		String type = this.typeJcb.getSelectedItem().toString();
		String petid = this.petIdTxt.getText();
		if(StrUtil.isEmpty(id)) {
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
		
//		if(Utils.isEmpty(type)) {
//			JOptionPane.showMessageDialog(null, "用户类型不能为空");
//			return;
//		}
		
		AdministratorPojo administrator = new AdministratorPojo(id,psw,name,phone,adress,email,time,type,petid);
		AdministratorServiceImpI impI = new AdministratorServiceImpI();
		impI.add(administrator);
	}
	}
	
	public void addExist() {
		JOptionPane.showConfirmDialog(this, "该用户已存在");
	}
	
	public void add() {
		JOptionPane.showConfirmDialog(this, "增加成功");
	}
	
	public void addFail() {
		JOptionPane.showConfirmDialog(this, "增加成功");
	}
}
