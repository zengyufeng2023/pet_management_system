package com.niit.login.action.outerframe;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.niit.community.action.CommunityFrame;
import com.niit.login.action.interframe.IndividualInterFrm;
import com.niit.login.action.interframe.UserAddInterFrm;
import com.niit.login.action.interframe.WorkerInterFrm;
import com.niit.medical.action.AdministratorMedicalInterFrame;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import java.awt.Font;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

import java.awt.Color;
import javax.swing.UIManager;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.BoxLayout;
import java.awt.BorderLayout;
import javax.swing.JDesktopPane;
import javax.swing.ImageIcon;
import java.awt.Toolkit;

public class WorkerMainFrame extends JFrame {

	private JPanel contentPane;
	private JDesktopPane table;



	/**
	 * Create the frame.
	 */
	public WorkerMainFrame(String userName, String type) {
		setIconImage(Toolkit.getDefaultToolkit().getImage(WorkerMainFrame.class.getResource("/com/niit/images/Worker.png")));
		setTitle("工作人员");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 830, 614);
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu mnNewMenu = new JMenu("工作人员");
		mnNewMenu.setIcon(new ImageIcon(WorkerMainFrame.class.getResource("/com/niit/images/Worker.png")));
		mnNewMenu.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		menuBar.add(mnNewMenu);
		
		JMenu mnNewMenu_1 = new JMenu("选择操作的表");
		mnNewMenu_1.setIcon(new ImageIcon(WorkerMainFrame.class.getResource("/com/niit/images/Type.png")));
		mnNewMenu_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu.add(mnNewMenu_1);
		
		JMenu mnNewMenu_2 = new JMenu("个人用户");
		mnNewMenu_2.setIcon(new ImageIcon(WorkerMainFrame.class.getResource("/com/niit/images/Individual.png")));
		mnNewMenu_2.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu_1.add(mnNewMenu_2);
		
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("添加用户");
		mntmNewMenuItem_1.setIcon(new ImageIcon(WorkerMainFrame.class.getResource("/com/niit/images/Addition.png")));
		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				UserAddInterFrm addInterFrm = new UserAddInterFrm();
				addInterFrm.setVisible(true);
				table.add(addInterFrm);
			}
		});
		mntmNewMenuItem_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu_2.add(mntmNewMenuItem_1);
		
		JMenuItem mntmNewMenuItem_1_1 = new JMenuItem("个人用户管理");
		mntmNewMenuItem_1_1.setIcon(new ImageIcon(WorkerMainFrame.class.getResource("/com/niit/images/Management.png")));
		mntmNewMenuItem_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				IndividualInterFrm userSearch = new IndividualInterFrm();
				userSearch.setVisible(true);
				table.add(userSearch);
			}
		});
		mntmNewMenuItem_1_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu_2.add(mntmNewMenuItem_1_1);
		
		JMenu mnNewMenu_2_1 = new JMenu("工作人员");
		mnNewMenu_2_1.setIcon(new ImageIcon(WorkerMainFrame.class.getResource("/com/niit/images/Worker.png")));
		mnNewMenu_2_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu_1.add(mnNewMenu_2_1);
		
		JMenuItem mntmNewMenuItem_2 = new JMenuItem("工作人员管理");
		mntmNewMenuItem_2.setIcon(new ImageIcon(WorkerMainFrame.class.getResource("/com/niit/images/Management.png")));
		mntmNewMenuItem_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				WorkerInterFrm workerSearch = new WorkerInterFrm();
				workerSearch.setVisible(true);
				table.add(workerSearch);
			}
		});
		mntmNewMenuItem_2.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu_2_1.add(mntmNewMenuItem_2);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("退出");
		mntmNewMenuItem.setIcon(new ImageIcon(WorkerMainFrame.class.getResource("/com/niit/images/Exit.png")));
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int result = JOptionPane.showConfirmDialog(null, "是否退出系统");
				if(result == 0) {
					dispose();
					System.exit(0);
				}
			}
		});
		mntmNewMenuItem.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu.add(mntmNewMenuItem);
		
		JMenu mnNewMenu_3 = new JMenu("社区");
		mnNewMenu_3.setIcon(new ImageIcon(WorkerMainFrame.class.getResource("/com/niit/images/Community.png")));
		mnNewMenu_3.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		menuBar.add(mnNewMenu_3);
		
		JMenuItem mntmNewMenuItem_3 = new JMenuItem("去社区");
		mntmNewMenuItem_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				community(e, userName, type);
			}
		});
		mntmNewMenuItem_3.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mntmNewMenuItem_3.setIcon(new ImageIcon(WorkerMainFrame.class.getResource("/com/niit/images/Enter.png")));
		mnNewMenu_3.add(mntmNewMenuItem_3);
		
		JMenu mnNewMenu_4 = new JMenu("医疗诊疗");
		mnNewMenu_4.setIcon(new ImageIcon(WorkerMainFrame.class.getResource("/com/niit/images/MedicalTreatment .png")));
		mnNewMenu_4.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		menuBar.add(mnNewMenu_4);
		
		JMenuItem mntmNewMenuItem_4 = new JMenuItem("去医疗");
		mntmNewMenuItem_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				medical(e, userName, type);
			}
		});
		mntmNewMenuItem_4.setIcon(new ImageIcon(WorkerMainFrame.class.getResource("/com/niit/images/Enter.png")));
		mntmNewMenuItem_4.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu_4.add(mntmNewMenuItem_4);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		table = new JDesktopPane();
		table.setBackground(new Color(128, 128, 128));
		contentPane.add(table, BorderLayout.CENTER);
		
		this.setExtendedState(JFrame.MAXIMIZED_BOTH);
	}



	protected void medical(ActionEvent e, String userName, String type) {
		AdministratorMedicalInterFrame administratorMedicalFrame = new AdministratorMedicalInterFrame();
		administratorMedicalFrame.setVisible(true);
		table.add(administratorMedicalFrame);
		
	}



	protected void community(ActionEvent e, String userName, String type) {
		CommunityFrame communityFrame = new CommunityFrame(userName, type);
		communityFrame.setVisible(true);
		table.add(communityFrame);
		
	}

	
}
