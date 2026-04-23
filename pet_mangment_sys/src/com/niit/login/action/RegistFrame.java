package com.niit.login.action;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.niit.common.util.StrUtil;
import com.niit.login.model.TypeLogin;
import com.niit.login.pojo.AdministratorPojo;
import com.niit.login.pojo.IndividualPojo;
import com.niit.login.pojo.WorkerPojo;
import com.niit.login.service.AdministratorServiceImpI;
import com.niit.login.service.IndividualServiceImpl;
import com.niit.login.service.WorkerServiceImpl;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.JPasswordField;
import java.awt.Toolkit;
import javax.swing.ImageIcon;

public class RegistFrame extends JFrame {

	private JPanel contentPane;
	private JTextField idTxt;
	private JTextField nameTxt;
	private JTextField phoneTxt;
	private JTextField adressTxt;
	private JTextField emailTxt;
	private JTextField timeTxt;
	private JTextField petIdTxt;
	private JComboBox typeJcb;
	private JPasswordField pswTxt;


	/**
	 * Create the frame.
	 */
	public RegistFrame() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(RegistFrame.class.getResource("/com/niit/images/Register.png")));
		setTitle("注册");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 409, 541);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("用户ID");
		lblNewLabel.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel.setBounds(83, 44, 71, 20);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("用户密码");
		lblNewLabel_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1.setBounds(83, 85, 71, 20);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("用户姓名");
		lblNewLabel_2.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_2.setBounds(83, 124, 71, 20);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("用户手机号");
		lblNewLabel_3.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_3.setBounds(83, 164, 89, 20);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("用户住址");
		lblNewLabel_4.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_4.setBounds(83, 204, 71, 20);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("用户邮箱");
		lblNewLabel_5.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_5.setBounds(83, 244, 71, 20);
		contentPane.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("创建时间");
		lblNewLabel_6.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_6.setBounds(83, 284, 71, 20);
		contentPane.add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("类型");
		lblNewLabel_7.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_7.setBounds(83, 325, 71, 20);
		contentPane.add(lblNewLabel_7);
		
		JLabel lblNewLabel_8 = new JLabel("宠物ID");
		lblNewLabel_8.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_8.setBounds(83, 364, 71, 20);
		contentPane.add(lblNewLabel_8);
		
		idTxt = new JTextField();
		idTxt.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		idTxt.setBounds(182, 43, 110, 24);
		contentPane.add(idTxt);
		idTxt.setColumns(10);
		
		nameTxt = new JTextField();
		nameTxt.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		nameTxt.setColumns(10);
		nameTxt.setBounds(182, 123, 110, 24);
		contentPane.add(nameTxt);
		
		phoneTxt = new JTextField();
		phoneTxt.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		phoneTxt.setColumns(10);
		phoneTxt.setBounds(182, 163, 112, 24);
		contentPane.add(phoneTxt);
		
		adressTxt = new JTextField();
		adressTxt.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		adressTxt.setColumns(10);
		adressTxt.setBounds(182, 203, 150, 24);
		contentPane.add(adressTxt);
		
		emailTxt = new JTextField();
		emailTxt.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		emailTxt.setColumns(10);
		emailTxt.setBounds(182, 243, 112, 24);
		contentPane.add(emailTxt);
		
		timeTxt = new JTextField();
		timeTxt.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		timeTxt.setColumns(10);
		timeTxt.setBounds(182, 283, 110, 24);
		contentPane.add(timeTxt);
		
		petIdTxt = new JTextField();
		petIdTxt.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		petIdTxt.setColumns(10);
		petIdTxt.setBounds(182, 363, 110, 24);
		contentPane.add(petIdTxt);
		
		JButton btnNewButton = new JButton("注册");
		btnNewButton.setIcon(new ImageIcon(RegistFrame.class.getResource("/com/niit/images/Register.png")));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				registActionPerformed(e);
			}
		});
		btnNewButton.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton.setBounds(78, 431, 95, 25);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("重置");
		btnNewButton_1.setIcon(new ImageIcon(RegistFrame.class.getResource("/com/niit/images/Reset.png")));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				resetValueActionPerformed(e);
			}
		});
		btnNewButton_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton_1.setBounds(224, 431, 95, 25);
		contentPane.add(btnNewButton_1);
		
		typeJcb = new JComboBox();
		typeJcb.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		typeJcb.setModel(new DefaultComboBoxModel(new TypeLogin [] {TypeLogin.ADMIN,TypeLogin.USER,TypeLogin.WORDER}));
		typeJcb.setBounds(182, 324, 110, 25);
		contentPane.add(typeJcb);
		
		pswTxt = new JPasswordField();
		pswTxt.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		pswTxt.setBounds(182, 84, 110, 24);
		contentPane.add(pswTxt);
		
	}

	protected void resetValueActionPerformed(ActionEvent e) {
		
			// TODO Auto-generated method stub
			this.idTxt.setText("");
			this.pswTxt.setText("");
			this.nameTxt.setText("");
			this.phoneTxt.setText("");
			this.adressTxt.setText("");
			this.emailTxt.setText("");
			this.timeTxt.setText("");
			this.typeJcb.setSelectedIndex(0);
//			this.typeTxt.setText("");
			this.petIdTxt.setText("");
		}

	private void registActionPerformed(ActionEvent e) {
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
			
//			if(Utils.isEmpty(type)) {
//				JOptionPane.showMessageDialog(null, "用户类型不能为空");
//				return;
//			}
			
			IndividualPojo individual = new IndividualPojo(id,psw,name,phone,adress,email,time,type,petid);
			IndividualServiceImpl impl = new IndividualServiceImpl();
			impl.add(individual);
			this.dispose();//关掉当前窗口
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
			
//			if(Utils.isEmpty(type1)) {
//				JOptionPane.showMessageDialog(null, "用户类型不能为空");
//				return;
//			}
			
			WorkerPojo worker = new WorkerPojo(id1,psw1,name1,phone1,adress1,email1,time1,type1,petid1);
			WorkerServiceImpl impl1 = new WorkerServiceImpl();
			impl1.add(worker);
			this.dispose();//关掉当前窗口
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
			
//			if(Utils.isEmpty(type)) {
//				JOptionPane.showMessageDialog(null, "用户类型不能为空");
//				return;
//			}
//			
			AdministratorPojo administrator = new AdministratorPojo(id,psw,name,phone,adress,email,time,type,petid);
			AdministratorServiceImpI impI = new AdministratorServiceImpI();
			impI.add(administrator);
			this.dispose();//关掉当前窗口
		}
		
	}
	public void userRegistExist() {
		JOptionPane.showConfirmDialog(this, "该用户已存在");
	}
	
	public void userRegistAdd() {
		JOptionPane.showConfirmDialog(this, "增加成功");
	}
	
	public void userRegistFail() {
		JOptionPane.showConfirmDialog(this, "增加成功");
	}
}
