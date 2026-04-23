package com.niit.login.action.outerframe;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.niit.community.action.CommunityFrame;
import com.niit.login.action.interframe.AdministratorInterFrm;
import com.niit.login.action.interframe.IndividualInterFrm;
import com.niit.login.action.interframe.UserAddInterFrm;
import com.niit.login.action.interframe.WorkerInterFrm;
import com.niit.login.model.TypeLogin;
import com.niit.medical.action.AdministratorMedicalInterFrame;
import com.niit.petmanagement.action.AddPetInterFrame;
import com.niit.petmanagement.action.DeletePetInterFrame;
import com.niit.petmanagement.action.SearchPetInterFrame;
import com.niit.productmanagement.action.ProductFrame;

import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.BoxLayout;
import java.awt.FlowLayout;
import javax.swing.JDesktopPane;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.Toolkit;

public class AdministratorMainFrame extends JFrame {

	private JPanel contentPane;
	private JDesktopPane table;

	/**
	 * Create the frame.
	 */
	public AdministratorMainFrame(String userName, String type) {
		setIconImage(Toolkit.getDefaultToolkit()
				.getImage(AdministratorMainFrame.class.getResource("/com/niit/images/Administrator.png")));
		setTitle("管理员界面");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 830, 614);
		this.setLocationRelativeTo(null);
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		JMenu mnNewMenu = new JMenu("管理人员");
		mnNewMenu
				.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/Administrator.png")));
		mnNewMenu.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		menuBar.add(mnNewMenu);

		JMenu mnNewMenu_1 = new JMenu("选择操作的表");
		mnNewMenu_1.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/Type.png")));
		mnNewMenu_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu.add(mnNewMenu_1);

		JMenu mnNewMenu_2 = new JMenu("个人用户");
		mnNewMenu_2.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/Individual.png")));
		mnNewMenu_2.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu_1.add(mnNewMenu_2);

		JMenuItem mntmNewMenuItem = new JMenuItem("添加用户");
		mntmNewMenuItem
				.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/Addition.png")));
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				UserAddInterFrm addInterFrm = new UserAddInterFrm();
				addInterFrm.setVisible(true);
				table.add(addInterFrm);
			}
		});
		mntmNewMenuItem.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu_2.add(mntmNewMenuItem);

		JMenuItem mntmNewMenuItem_4 = new JMenuItem("个人用户管理");
		mntmNewMenuItem_4
				.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/Individual.png")));
		mntmNewMenuItem_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				IndividualInterFrm userSearch = new IndividualInterFrm();
				userSearch.setVisible(true);
				table.add(userSearch);
			}
		});
		mntmNewMenuItem_4.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu_2.add(mntmNewMenuItem_4);

		JMenu mnNewMenu_3 = new JMenu("工作人员");
		mnNewMenu_3.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/Worker.png")));
		mnNewMenu_3.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu_1.add(mnNewMenu_3);

		JMenuItem mntmNewMenuItem_1 = new JMenuItem("添加工作人员");
		mntmNewMenuItem_1
				.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/Addition.png")));
		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				UserAddInterFrm addInterFrm = new UserAddInterFrm();
				addInterFrm.setVisible(true);
				table.add(addInterFrm);
			}
		});
		mntmNewMenuItem_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu_3.add(mntmNewMenuItem_1);

		JMenuItem mntmNewMenuItem_5 = new JMenuItem("工作人员管理");
		mntmNewMenuItem_5
				.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/Worker.png")));
		mntmNewMenuItem_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				WorkerInterFrm workerSearch = new WorkerInterFrm();
				workerSearch.setVisible(true);
				table.add(workerSearch);
			}
		});
		mntmNewMenuItem_5.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu_3.add(mntmNewMenuItem_5);

		JMenu mnNewMenu_4 = new JMenu("管理员");
		mnNewMenu_4
				.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/Administrator.png")));
		mnNewMenu_4.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu_1.add(mnNewMenu_4);

		JMenuItem mntmNewMenuItem_2 = new JMenuItem("管理员管理");
		mntmNewMenuItem_2
				.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/Administrator.png")));
		mntmNewMenuItem_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AdministratorInterFrm administratordaoInterFrm = new AdministratorInterFrm();
				administratordaoInterFrm.setVisible(true);
				table.add(administratordaoInterFrm);
			}
		});
		mntmNewMenuItem_2.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu_4.add(mntmNewMenuItem_2);

		JMenuItem mntmNewMenuItem_3 = new JMenuItem("退出");
		mntmNewMenuItem_3.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/Exit.png")));
		mntmNewMenuItem_3.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mntmNewMenuItem_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int result = JOptionPane.showConfirmDialog(null, "是否退出系统");
				if (result == 0) {
					dispose();
					System.exit(0);
				}
			}
		});
		mnNewMenu.add(mntmNewMenuItem_3);

		JMenu mnNewMenu_5 = new JMenu("产品管理");
		mnNewMenu_5.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/Product.png")));
		mnNewMenu_5.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		menuBar.add(mnNewMenu_5);
		
		JMenuItem mntmNewMenuItem_11 = new JMenuItem("宠物产品");
		mntmNewMenuItem_11.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				product(e);
			}
		});
		mntmNewMenuItem_11.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/Enter.png")));
		mntmNewMenuItem_11.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu_5.add(mntmNewMenuItem_11);

		JMenu mnNewMenu_5_1 = new JMenu("宠物管理");
		mnNewMenu_5_1.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/Pet.png")));
		mnNewMenu_5_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		menuBar.add(mnNewMenu_5_1);

		JMenuItem mntmNewMenuItem_8 = new JMenuItem("添加信息");
		mntmNewMenuItem_8
				.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/Addition.png")));
		mntmNewMenuItem_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				addPet(e);
			}
		});
		mntmNewMenuItem_8.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu_5_1.add(mntmNewMenuItem_8);

		JMenuItem mntmNewMenuItem_9 = new JMenuItem("删除信息");
		mntmNewMenuItem_9
				.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/Delete.png")));
		mntmNewMenuItem_9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				deletePet(e);
			}
		});
		mntmNewMenuItem_9.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu_5_1.add(mntmNewMenuItem_9);

		JMenuItem mntmNewMenuItem_9_1 = new JMenuItem("修改查看信息");
		mntmNewMenuItem_9_1
				.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/Modify.png")));
		mntmNewMenuItem_9_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				modifyPet(e);
			}
		});
		mntmNewMenuItem_9_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu_5_1.add(mntmNewMenuItem_9_1);

		JMenu mnNewMenu_5_2 = new JMenu("社区");
		mnNewMenu_5_2
				.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/community.png")));
		mnNewMenu_5_2.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		menuBar.add(mnNewMenu_5_2);

		JMenuItem mntmNewMenuItem_6 = new JMenuItem("去社区");
		mntmNewMenuItem_6
				.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/Enter.png")));
		mntmNewMenuItem_6.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mntmNewMenuItem_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				community(e, userName, type);
			}
		});
		mnNewMenu_5_2.add(mntmNewMenuItem_6);

		JMenu mnNewMenu_5_3 = new JMenu("医疗诊疗");
		mnNewMenu_5_3.setIcon(
				new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/MedicalTreatment .png")));
		mnNewMenu_5_3.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		menuBar.add(mnNewMenu_5_3);

		JMenuItem mntmNewMenuItem_7 = new JMenuItem("去医疗");
		mntmNewMenuItem_7
				.setIcon(new ImageIcon(AdministratorMainFrame.class.getResource("/com/niit/images/Enter.png")));
		mntmNewMenuItem_7.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mntmNewMenuItem_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				medical(e);
			}
		});
		mnNewMenu_5_3.add(mntmNewMenuItem_7);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		table = new JDesktopPane();
		table.setBackground(new Color(119, 136, 153));
		table.setBounds(0, 0, 1535, 864);
		contentPane.add(table);
		table.setLayout(null);
		this.setExtendedState(MAXIMIZED_BOTH);
	}

	protected void product(ActionEvent e) {
		ProductFrame productFrame = new ProductFrame();
		productFrame.setVisible(true);
		
	}

	/**
	 * 宠物管理 修改
	 * 
	 * @param e
	 */
	protected void modifyPet(ActionEvent e) {
		SearchPetInterFrame petSearchInterFrame = new SearchPetInterFrame();
		petSearchInterFrame.setVisible(true);
		table.add(petSearchInterFrame);
	}

	/**
	 * 宠物管理 删除
	 * 
	 * @param e
	 */
	protected void deletePet(ActionEvent e) {
		DeletePetInterFrame DeletePetInterFrame = new DeletePetInterFrame();
		DeletePetInterFrame.setVisible(true);
		table.add(DeletePetInterFrame);

	}

	/**
	 * 宠物管理 添加
	 * 
	 * @param e
	 */
	protected void addPet(ActionEvent e) {
		AddPetInterFrame petAddInterFrame = new AddPetInterFrame();
		petAddInterFrame.setVisible(true);
		table.add(petAddInterFrame);
	}

	/**
	 * 管理员，工作人员操作医疗诊疗
	 * 
	 * @param e
	 */
	protected void medical(ActionEvent e) {
		AdministratorMedicalInterFrame administratorMedicalFrame = new AdministratorMedicalInterFrame();
		administratorMedicalFrame.setVisible(true);
		table.add(administratorMedicalFrame);

	}

	/**
	 * 管理员，工作人员操作社区
	 * 
	 * @param e
	 */
	protected void community(ActionEvent e, String userName, String type) {
		CommunityFrame communityFrame = new CommunityFrame(userName, type);
		communityFrame.setVisible(true);
		table.add(communityFrame);

	}
}
