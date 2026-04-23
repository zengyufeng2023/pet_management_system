package com.niit.productmanagement.action;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import com.niit.productmanagement.dao.ProductDao;
import javax.swing.ImageIcon;

public class ProductFrame extends JFrame {

	private JPanel contentPane;
	private JTextField textField;
	private JTable table;
	
	/**
	 * Create the frame.
	 */
	public ProductFrame() {
		setResizable(false);
		setTitle("产品管理");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 1120, 631);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("产品管理");
		lblNewLabel.setBounds(478, 10, 149, 46);
		lblNewLabel.setFont(new Font("微软雅黑", Font.BOLD, 26));
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("产品名：");
		lblNewLabel_1.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		lblNewLabel_1.setBounds(60, 73, 77, 29);
		contentPane.add(lblNewLabel_1);
		
		textField = new JTextField();
		textField.setBounds(137, 73, 239, 29);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 132, 1086, 452);
		contentPane.add(scrollPane);
		//表格
		//1.获取数据过来
		ProductDao p = new ProductDao();
		Vector<Vector<String>> list = p.query(null);
		//2.设置表头
		Vector<String> head = new Vector<String>();
		head.add("序号");
		head.add("名称");
		head.add("数目");
		head.add("价格");
		head.add("品牌");
		head.add("创建时间");
		
		//设置值
		table = new JTable(list,head);
		scrollPane.setViewportView(table);
		
		JButton btnNewButton = new JButton("查询");
		btnNewButton.setIcon(new ImageIcon(ProductFrame.class.getResource("/com/niit/images/Look1.png")));
		btnNewButton.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {//查询产品，如果有关键字就直接搜索关键字的产品，如果没有关键字就获取全部
				String keyword = textField.getText();			
				ProductDao p = new ProductDao();
				p.query(keyword);//调用查询方法
				Vector<Vector<String>> list = p.query(keyword);
				//2.设置表头
				Vector<String> head = new Vector<String>();
				head.add("序号");
				head.add("名称");
				head.add("数目");
				head.add("价格");
				head.add("品牌");
				head.add("创建时间");
				
				//设置值
				table = new JTable(list,head);
				scrollPane.setViewportView(table);
			}
		});
		btnNewButton.setBounds(440, 70, 120, 36);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_4 = new JButton("添加产品");
		btnNewButton_4.setIcon(new ImageIcon(ProductFrame.class.getResource("/com/niit/images/Addition.png")));
		btnNewButton_4.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {//执行添加事件
				AddFrame frame = new AddFrame();
				frame.setVisible(true);
			}
		});
		btnNewButton_4.setBounds(593, 69, 125, 36);
		contentPane.add(btnNewButton_4);
		
		JButton btnNewButton_4_1 = new JButton("删除产品");
		btnNewButton_4_1.setIcon(new ImageIcon(ProductFrame.class.getResource("/com/niit/images/Delete.png")));
		btnNewButton_4_1.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		btnNewButton_4_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {//添加删除产品
				int rows = table.getSelectedRow();//选择行
				if(rows == -1) {
					JOptionPane.showMessageDialog(null, "请选择行！");
					return;//没有选择行时返回的是-1
				}
				//根据行和列获取对应的值
				String val = (String)table.getValueAt(rows, 0);
				//去ProductDao中执行删除
				ProductDao p = new ProductDao();
				boolean result = p.delete(val);
				if(result) {
					JOptionPane.showMessageDialog(null, "删除成功！");
				}else {
					JOptionPane.showMessageDialog(null, "删除失败！");
				}
			}
		});
		btnNewButton_4_1.setBounds(751, 69, 125, 36);
		contentPane.add(btnNewButton_4_1);
		
		JButton btnNewButton_4_1_1 = new JButton("修改产品");
		btnNewButton_4_1_1.setIcon(new ImageIcon(ProductFrame.class.getResource("/com/niit/images/Modify.png")));
		btnNewButton_4_1_1.setFont(new Font("微软雅黑", Font.PLAIN, 17));
		btnNewButton_4_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {//修改产品
				int rows = table.getSelectedRow();//选择行
				if(rows == -1) {
					JOptionPane.showMessageDialog(null, "请选择行！");
					return;//没有选择行时返回的是-1
				}
				int val = Integer.valueOf((String)table.getValueAt(rows, 0));
				UpdateFrame frame = new UpdateFrame(val);
				frame.setVisible(true);
			}
		});
		btnNewButton_4_1_1.setBounds(906, 70, 125, 36);
		contentPane.add(btnNewButton_4_1_1);
	}
	private static class __Tmp {
		private static void __tmp() {
			  javax.swing.JPanel __wbp_panel = new javax.swing.JPanel();
		}
	}
}
