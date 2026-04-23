package com.niit.login.action;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.mysql.cj.util.StringUtils;
import com.niit.common.util.StrUtil;
import com.niit.login.action.outerframe.AdministratorMainFrame;
import com.niit.login.action.outerframe.IndividualMainFrame;
import com.niit.login.action.outerframe.WorkerMainFrame;
import com.niit.login.dao.AdministratorImplDao;
import com.niit.login.dao.IndividualImplDao;
import com.niit.login.dao.WorkerImplDao;
import com.niit.login.model.TypeLogin;
import com.niit.login.pojo.AdministratorPojo;
import com.niit.login.pojo.IndividualPojo;
import com.niit.login.pojo.WorkerPojo;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JPasswordField;
import java.awt.Toolkit;
import javax.swing.ImageIcon;

public class LoginFrame extends JFrame {

	private JPanel contentPane;
	private JTextField nameLable;
	private JComboBox typeBox ;
	private JPasswordField passwordLable;


	/**
	 * Create the frame.
	 */
	public LoginFrame() {
		setFont(new Font("Dialog", Font.PLAIN, 24));
		setIconImage(Toolkit.getDefaultToolkit().getImage(LoginFrame.class.getResource("/com/niit/images/System.png")));
		setTitle("管理系统");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("宠物管理系统");
		lblNewLabel.setIcon(new ImageIcon(LoginFrame.class.getResource("/com/niit/images/Smile.png")));
		lblNewLabel.setFont(new Font("微软雅黑", Font.PLAIN, 30));
		lblNewLabel.setBounds(109, 10, 218, 51);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("姓名：");
		lblNewLabel_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1.setBounds(119, 72, 54, 20);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("密码：");
		lblNewLabel_1_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1_1.setBounds(119, 110, 54, 20);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("类型：");
		lblNewLabel_1_1_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lblNewLabel_1_1_1.setBounds(119, 146, 54, 20);
		contentPane.add(lblNewLabel_1_1_1);
		
		nameLable = new JTextField();
		nameLable.setFont(new Font("微软雅黑", Font.PLAIN, 12));
		nameLable.setBounds(163, 71, 143, 24);
		contentPane.add(nameLable);
		nameLable.setColumns(10);
		
		typeBox = new JComboBox();
		typeBox.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		typeBox.setModel(new DefaultComboBoxModel(new TypeLogin [] {TypeLogin.ADMIN,TypeLogin.USER,TypeLogin.WORDER}));
		typeBox.setBounds(163, 143, 143, 25);
		contentPane.add(typeBox);
		
		JButton btnNewButton = new JButton("注册");
		btnNewButton.setIcon(new ImageIcon(LoginFrame.class.getResource("/com/niit/images/Register.png")));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				regist(e);
			}
		});
		btnNewButton.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton.setBounds(10, 213, 95, 25);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("登录");
		btnNewButton_1.setIcon(new ImageIcon(LoginFrame.class.getResource("/com/niit/images/Login.png")));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				confirm(e);
			}
		});
		btnNewButton_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton_1.setBounds(115, 213, 95, 25);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_1_1 = new JButton("重置");
		btnNewButton_1_1.setIcon(new ImageIcon(LoginFrame.class.getResource("/com/niit/images/Reset.png")));
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				reset(e);
			}
		});
		btnNewButton_1_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton_1_1.setBounds(223, 213, 95, 25);
		contentPane.add(btnNewButton_1_1);
		
		JButton btnNewButton_1_1_1 = new JButton("取消");
		btnNewButton_1_1_1.setIcon(new ImageIcon(LoginFrame.class.getResource("/com/niit/images/Fail.png")));
		btnNewButton_1_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnNewButton_1_1_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton_1_1_1.setBounds(333, 213, 95, 25);
		contentPane.add(btnNewButton_1_1_1);
		
		passwordLable = new JPasswordField();
		passwordLable.setFont(new Font("微软雅黑", Font.PLAIN, 12));
		passwordLable.setBounds(163, 109, 143, 24);
		contentPane.add(passwordLable);
		setLocationRelativeTo(null);
	}

	private void regist(ActionEvent e) {
		new RegistFrame().setVisible(true);
		
	}

	private void confirm(ActionEvent e) {
		String name = this.nameLable.getText();
		String password = this.passwordLable.getText();
		if(StrUtil.isEmpty(name)) {
			JOptionPane.showMessageDialog(null, "用户名不能为空");
			return;
		}
		if(StrUtil.isEmpty(password)) {
			JOptionPane.showMessageDialog(null, "密码不能为空");
			return;
		}
		
		TypeLogin typeLogin = (TypeLogin)this.typeBox.getSelectedItem();
		String type = typeBox.getSelectedItem().toString();
		if("管理员".equals(typeLogin.getName())) {
			AdministratorImplDao impl = new AdministratorImplDao();
			AdministratorPojo administrator = impl.search(name, password);
			if(administrator == null) {
				JOptionPane.showMessageDialog(this, "用户名或密码错误");
				return;
			}else {
				JOptionPane.showMessageDialog(this, "登录成功");
				this.dispose();//关掉当前窗口
				new AdministratorMainFrame(name,type).setVisible(true);;
				
			}
			}
		if("个人".equals(typeLogin.getName())) {
			IndividualImplDao impl = new IndividualImplDao();
			IndividualPojo Individual = impl.search(name, password);
			if(Individual == null) {
				JOptionPane.showMessageDialog(this, "用户名或密码错误");
				return;
			}else {
				JOptionPane.showMessageDialog(this, "登录成功");
				this.dispose();//关掉当前窗口
				new IndividualMainFrame(name,type).setVisible(true);
			}
			}
		if("工作人员".equals(typeLogin.getName())) {
			WorkerImplDao impl = new WorkerImplDao();
			WorkerPojo worker = impl.search(name, password);
			if(worker == null) {
				JOptionPane.showMessageDialog(this, "用户名或密码错误");
				return;
			}else {
				JOptionPane.showMessageDialog(this, "登录成功");
				this.dispose();//关掉当前窗口
				new WorkerMainFrame(name,type).setVisible(true);
			}
			}

		}

	private void reset(ActionEvent e) {
		this.nameLable.setText("");
		this.passwordLable.setText("");
		this.typeBox.setSelectedIndex(0);
	}

}
