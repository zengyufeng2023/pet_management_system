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

import com.niit.productmanagement.dao.ProductDao;
import com.niit.productmanagement.pojo.ProductPojo;
import javax.swing.ImageIcon;

public class UpdateFrame extends JFrame {

	private JPanel contentPane;
	private JTextField name;
	private JTextField number;
	private JTextField price;
	private JTextField brand;


	/**
	 * Create the frame.
	 */
	public UpdateFrame(int id) {
		//查询产品信息回来
		ProductDao p = new ProductDao(); 
		ProductPojo pro = p.query(id);
		setTitle("修改产品");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(-14, -37, 466, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		this.setLocationRelativeTo(null);//窗口在屏幕中间显示
		
		JLabel lblNewLabel = new JLabel("修改产品");
		lblNewLabel.setBounds(178, 10, 96, 33);
		lblNewLabel.setFont(new Font("微软雅黑", Font.BOLD, 24));
		contentPane.add(lblNewLabel);
		
		JLabel product_name = new JLabel("产品名：");
		product_name.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		product_name.setBounds(49, 76, 86, 15);
		contentPane.add(product_name);
		
		JLabel product_name_1 = new JLabel("产品数目：");
		product_name_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		product_name_1.setBounds(49, 106, 86, 15);
		contentPane.add(product_name_1);
		
		JLabel product_name_2 = new JLabel("产品价格：");
		product_name_2.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		product_name_2.setBounds(49, 138, 86, 15);
		contentPane.add(product_name_2);
		
		JLabel product_name_3 = new JLabel("产品品牌：");
		product_name_3.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		product_name_3.setBounds(49, 170, 86, 15);
		contentPane.add(product_name_3);
		
		//表框获取姓名
		name = new JTextField(pro.getProduct_name());
		name.setBounds(120, 73, 250, 21);
		contentPane.add(name);
		name.setColumns(10);
		
		String num = String.valueOf(pro.getProduct_number());
		number = new JTextField(num);
		number.setColumns(10);
		number.setBounds(120, 103, 250, 21);
		contentPane.add(number);
		
		String pri = String.valueOf(pro.getProduct_price());
		price = new JTextField(pri);
		price.setColumns(10);
		price.setBounds(120, 135, 250, 21);
		contentPane.add(price);
		
		brand = new JTextField(pro.getProduct_brand());
		brand.setColumns(10);
		brand.setBounds(120, 167, 250, 21);
		contentPane.add(brand);
		
		JButton btnNewButton = new JButton("修改产品");
		btnNewButton.setIcon(new ImageIcon(UpdateFrame.class.getResource("/com/niit/images/Modify.png")));
		btnNewButton.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {//添加事件
				//组装一个对象
				ProductPojo pro = new ProductPojo();
				pro.setProduct_id(id);//修改时需要获取修改人的id
				pro.setProduct_name(name.getText());
				/**类型转换**/
				String  product_number = number.getText();
				int number = Integer.valueOf(product_number);
				String  product_price = price.getText();
				int price = Integer.valueOf(product_price);
				/**类型转换**/
				pro.setProduct_number(number);
				pro.setProduct_price(price);
				pro.setProduct_brand(brand.getText());	
				//执行添加
				ProductDao p = new ProductDao();
				if(p.update(pro)) {
					JOptionPane.showMessageDialog(null, "修改成功！");
				}else {
					JOptionPane.showMessageDialog(null, "修改失败！");				
				}
			}
		});
		btnNewButton.setBounds(120, 214, 119, 25);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("关闭");
		btnNewButton_1.setIcon(new ImageIcon(UpdateFrame.class.getResource("/com/niit/images/Fail.png")));
		btnNewButton_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {//关闭事件
				dispose();
			}
		});
		btnNewButton_1.setBounds(256, 214, 119, 25);
		contentPane.add(btnNewButton_1);
	}
}
