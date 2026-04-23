package com.niit.petmanagement.action;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;

import com.niit.common.util.JDBCUtils;
import com.niit.common.util.StrUtil;
import com.niit.petmanagement.dao.PetDao;
import com.niit.petmanagement.pojo.PetVOPojo;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.ImageIcon;

public class DeletePetInterFrame extends JInternalFrame {
	private JTextField idTxt;

	

	/**
	 * Create the frame.
	 */
	public DeletePetInterFrame() {
		setIconifiable(true);
		setClosable(true);
		setTitle("\u5220\u9664\u5BA0\u7269\u9875\u9762");
		setBounds(100, 100, 509, 299);
		
		JLabel lblNewLabel_1_1 = new JLabel("\u8BF7\u8F93\u5165\u8981\u5220\u9664\u7684\u5BA0\u7269id\uFF1A");
		lblNewLabel_1_1.setFont(new Font("微软雅黑", Font.PLAIN, 19));
		
		idTxt = new JTextField();
		idTxt.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		idTxt.setColumns(10);
		
		JButton btnNewButton_1 = new JButton("\u5220\u9664");
		btnNewButton_1.setIcon(new ImageIcon(DeletePetInterFrame.class.getResource("/com/niit/images/Delete.png")));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent evt) {
				String id = idTxt.getText();
				if(StrUtil.isEmpty(id)) {
					JOptionPane.showMessageDialog(null, "请选择要删除的宠物ID");
					return;
				}
				int n=JOptionPane.showConfirmDialog(null, "确定要删除这条记录吗？");
				if(n==0) {
					Connection conn = null;
					PetDao petDao=new PetDao();
					int deleteNum=petDao.deletePet(id);
					if( deleteNum== 1){
					    JOptionPane.showMessageDialog(null, "宠物删除成功!");
					    dispose();
					}else {
					    JOptionPane.showMessageDialog(null, "宠物删除失败！改宠物id不存在");
					}
					try {
						conn=JDBCUtils.getConn();
					}catch (Exception e) {
						e.printStackTrace();
					} finally {
						JDBCUtils.close(conn, null, null);
					}
				}
			}
		});
		btnNewButton_1.setFont(new Font("微软雅黑", Font.PLAIN, 20));
		
		JButton btnNewButton_1_1 = new JButton("\u5173\u95ED");
		btnNewButton_1_1.setIcon(new ImageIcon(DeletePetInterFrame.class.getResource("/com/niit/images/Fail.png")));
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnNewButton_1_1.setFont(new Font("微软雅黑", Font.PLAIN, 20));
		
		JLabel lblNewLabel_2 = new JLabel("\u5220\u9664\u5BA0\u7269\u4FE1\u606F");
		lblNewLabel_2.setFont(new Font("微软雅黑", Font.BOLD, 20));
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(62)
							.addComponent(lblNewLabel_1_1, GroupLayout.PREFERRED_SIZE, 209, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(idTxt, GroupLayout.PREFERRED_SIZE, 132, GroupLayout.PREFERRED_SIZE))
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(30)
							.addComponent(lblNewLabel_2, GroupLayout.PREFERRED_SIZE, 186, GroupLayout.PREFERRED_SIZE))
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(114)
							.addComponent(btnNewButton_1, GroupLayout.PREFERRED_SIZE, 96, GroupLayout.PREFERRED_SIZE)
							.addGap(71)
							.addComponent(btnNewButton_1_1, GroupLayout.PREFERRED_SIZE, 96, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap(87, Short.MAX_VALUE))
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(24)
					.addComponent(lblNewLabel_2, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_1_1, GroupLayout.PREFERRED_SIZE, 42, GroupLayout.PREFERRED_SIZE)
						.addComponent(idTxt, GroupLayout.PREFERRED_SIZE, 29, GroupLayout.PREFERRED_SIZE))
					.addGap(38)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(btnNewButton_1_1, GroupLayout.PREFERRED_SIZE, 34, GroupLayout.PREFERRED_SIZE)
						.addComponent(btnNewButton_1, GroupLayout.PREFERRED_SIZE, 34, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(214, Short.MAX_VALUE))
		);
		getContentPane().setLayout(groupLayout);

	}
}
