package com.niit.login.action.outerframe;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.niit.community.action.CommunityFrame;
import com.niit.login.action.interframe.IndividualInterFrm;
import com.niit.medical.action.IndividualMedicalInterFrame;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import java.awt.Font;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

import java.awt.BorderLayout;
import javax.swing.JDesktopPane;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Toolkit;
import javax.swing.ImageIcon;

public class IndividualMainFrame extends JFrame {

	private JPanel contentPane;
	private JDesktopPane table;

	/**
	 * Create the frame.
	 * 
	 * @param type
	 * @param name
	 */
	public IndividualMainFrame(String userId, String type) {
		setIconImage(Toolkit.getDefaultToolkit().getImage(IndividualMainFrame.class.getResource("/com/niit/images/Individual.png")));
		setTitle("个人用户");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 830, 614);

		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		JMenu mnNewMenu = new JMenu("个人用户");
		mnNewMenu.setIcon(new ImageIcon(IndividualMainFrame.class.getResource("/com/niit/images/Individual.png")));
		mnNewMenu.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		menuBar.add(mnNewMenu);

		JMenuItem mntmNewMenuItem = new JMenuItem("个人用户管理");
		mntmNewMenuItem.setIcon(new ImageIcon(IndividualMainFrame.class.getResource("/com/niit/images/Individual.png")));
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				IndividualInterFrm userSearch = new IndividualInterFrm();
				userSearch.setVisible(true);
				table.add(userSearch);
			}
		});
		mntmNewMenuItem.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu.add(mntmNewMenuItem);

		JMenuItem mntmNewMenuItem_1 = new JMenuItem("退出");
		mntmNewMenuItem_1.setIcon(new ImageIcon(IndividualMainFrame.class.getResource("/com/niit/images/Exit.png")));
		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int result = JOptionPane.showConfirmDialog(null, "是否退出系统");
				if (result == 0) {
					dispose();
					System.exit(0);
				}
			}
		});
		mntmNewMenuItem_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu.add(mntmNewMenuItem_1);

		JMenu mnNewMenu_1 = new JMenu("社区");
		mnNewMenu_1.setIcon(new ImageIcon(IndividualMainFrame.class.getResource("/com/niit/images/Community.png")));
		mnNewMenu_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		menuBar.add(mnNewMenu_1);

		JMenuItem mntmNewMenuItem_2 = new JMenuItem("去社区");
		mntmNewMenuItem_2.setIcon(new ImageIcon(IndividualMainFrame.class.getResource("/com/niit/images/Enter.png")));
		mntmNewMenuItem_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				lookCommunity(e, userId, type);
			}
		});
		mntmNewMenuItem_2.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mnNewMenu_1.add(mntmNewMenuItem_2);

		JMenu mnNewMenu_2 = new JMenu("医疗诊疗");
		mnNewMenu_2.setIcon(new ImageIcon(IndividualMainFrame.class.getResource("/com/niit/images/MedicalTreatment .png")));
		mnNewMenu_2.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		menuBar.add(mnNewMenu_2);

		JMenuItem mntmNewMenuItem_3 = new JMenuItem("查看医疗信息");
		mntmNewMenuItem_3.setIcon(new ImageIcon(IndividualMainFrame.class.getResource("/com/niit/images/Enter.png")));
		mntmNewMenuItem_3.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		mntmNewMenuItem_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				lookMedical(e, userId, type);
			}
		});
		mnNewMenu_2.add(mntmNewMenuItem_3);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		table = new JDesktopPane();
		table.setBackground(new Color(64, 128, 128));
		contentPane.add(table, BorderLayout.CENTER);

		this.setExtendedState(JFrame.MAXIMIZED_BOTH);
	}

	protected void lookCommunity(ActionEvent e, String userId, String type) {
		CommunityFrame communityFrame = new CommunityFrame(userId, type);
		communityFrame.setVisible(true);
		table.add(communityFrame);
		
	}

	protected void lookMedical(ActionEvent e, String userId, String type) {
		IndividualMedicalInterFrame individualMedicalFrame = new IndividualMedicalInterFrame(userId, type);
		individualMedicalFrame.setVisible(true);
		table.add(individualMedicalFrame);

	}

}
