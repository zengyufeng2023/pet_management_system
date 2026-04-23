package com.niit.productmanagement.action;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import com.niit.common.util.StrUtil;
import com.niit.productmanagement.dao.ProductDao;
import com.niit.productmanagement.pojo.ProductPojo;
import javax.swing.ImageIcon;

public class AddFrame extends JFrame {

	private JPanel contentPane;
	private JTextField name;
	private JTextField number;
	private JTextField price;
	private JTextField brand;

	/**
	 * Create the frame.
	 */
	public AddFrame() {
		setTitle("添加产品");
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(14, 37, 466, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		
		this.setLocationRelativeTo(null);//窗口在屏幕中间显示
		
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("添加产品");
		lblNewLabel.setBounds(178, 10, 96, 33);
		lblNewLabel.setFont(new Font("微软雅黑", Font.BOLD, 24));
		contentPane.add(lblNewLabel);
		
		JLabel product_name = new JLabel("产品名：");
		product_name.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		product_name.setBounds(53, 77, 79, 15);
		contentPane.add(product_name);
		
		JLabel product_name_1 = new JLabel("产品数目：");
		product_name_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		product_name_1.setBounds(53, 105, 79, 15);
		contentPane.add(product_name_1);
		
		JLabel product_name_2 = new JLabel("产品价格：");
		product_name_2.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		product_name_2.setBounds(53, 137, 79, 15);
		contentPane.add(product_name_2);
		
		JLabel product_name_3 = new JLabel("产品品牌：");
		product_name_3.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		product_name_3.setBounds(53, 165, 79, 15);
		contentPane.add(product_name_3);
		
		name = new JTextField();
		name.setBounds(130, 74, 250, 21);
		contentPane.add(name);
		name.setColumns(10);
		
		number = new JTextField();
		number.setColumns(10);
		number.setBounds(130, 103, 250, 21);
		contentPane.add(number);
		
		price = new JTextField();
		price.setColumns(10);
		price.setBounds(130, 133, 250, 21);
		contentPane.add(price);
		
		brand = new JTextField();
		brand.setColumns(10);
		brand.setBounds(130, 162, 250, 21);
		contentPane.add(brand);
		
		JButton btnNewButton = new JButton("添加产品");
		btnNewButton.setIcon(new ImageIcon(AddFrame.class.getResource("/com/niit/images/Addition.png")));
		btnNewButton.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {//添加事件
				//组装一个对象
				ProductPojo pro = new ProductPojo();				
				pro.setProduct_name(name.getText());
				String  product_name = name.getText();
				if(StrUtil.isEmpty(product_name)) {
					JOptionPane.showMessageDialog(null, "产品名称不能为空");
					return;
				}
				/**类型转换**/
				String  product_number = number.getText();
				if(StrUtil.isEmpty(product_number)) {
					JOptionPane.showMessageDialog(null, "产品数目不能为空");
					return;
				}
								
				int number = Integer.valueOf(product_number);
				String  product_price = price.getText();
				if(StrUtil.isEmpty(product_price)) {
					JOptionPane.showMessageDialog(null, "产品价格不能为空");
					return;
				}
				int price = Integer.valueOf(product_price);
				
				
				/**类型转换**/
				pro.setProduct_number(number);
				pro.setProduct_price(price);
				pro.setProduct_brand(brand.getText());
				String  product_brand = brand.getText();
				if(StrUtil.isEmpty(product_brand)) {
					JOptionPane.showMessageDialog(null, "产品品牌不能为空");
					return;
				}
				
				//执行添加
				ProductDao p = new ProductDao();
				if(p.add(pro)) {
					JOptionPane.showMessageDialog(null, "添加成功！");
				}else {
					JOptionPane.showMessageDialog(null, "添加失败！");				
				}
			}
		});
		btnNewButton.setBounds(120, 214, 115, 25);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("关闭");
		btnNewButton_1.setIcon(new ImageIcon(AddFrame.class.getResource("/com/niit/images/Fail.png")));
		btnNewButton_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {//关闭事件
				dispose();
			}
		});
		btnNewButton_1.setBounds(256, 214, 100, 25);
		contentPane.add(btnNewButton_1);
	}
}
