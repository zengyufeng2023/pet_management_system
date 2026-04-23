package com.niit.community.action;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JScrollPane;
import java.awt.BorderLayout;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.niit.common.util.StrUtil;
import com.niit.community.pojo.CommunityPojo;
import com.niit.community.service.AddCommunityService;
import com.niit.community.service.DeleteCommunityService;
import com.niit.community.service.LookCommunityService;
import com.niit.community.service.ModifyCommunityService;
import com.niit.medical.pojo.MedicalPojo;
import com.niit.medical.service.AddMedicalService;
import com.niit.medical.service.DeleteMedicalService;
import com.niit.medical.service.LookMedicalService;
import com.niit.medical.service.ModifyMedicalService;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.border.TitledBorder;
import javax.swing.border.EtchedBorder;
import java.awt.Color;
import java.awt.Container;

import javax.swing.JTabbedPane;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.util.List;
import java.util.Vector;
import java.awt.event.ActionEvent;
import javax.swing.JPanel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.ImageIcon;

public class CommunityFrame extends JInternalFrame {
	private JTable informationList;
	private JTextField inputText;
	private JTextField shareIdText;
	private JTextField contentTypeText;
	private JTextField contentText;
	private JTextField userNameText;
	private JComboBox attributeText;
	private DefaultTableModel dtm = null;
	private JTextField shareAddressText;

	/**
	 * Create the frame.
	 */
	public CommunityFrame(String userName, String type) {
		setTitle("操作社区");
		setIconifiable(true);
		setClosable(true);
		setBounds(300, 50, 900, 600);
		getContentPane().setLayout(null);

		JScrollPane medicalInformation = new JScrollPane();
		medicalInformation.setBounds(22, 110, 845, 221);
		getContentPane().add(medicalInformation);

		informationList = new JTable();
		informationList.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				showMousePressed(e);
			}
		});
		informationList.setModel(
				new DefaultTableModel(new Object[][] {}, new String[] { "\u5E8F\u53F7", "\u5206\u4EAB\u5730\u5740",
						"\u5185\u5BB9\u7C7B\u578B", "\u5185\u5BB9\u63CF\u8FF0", "\u7528\u6237\u540D" }) {
					boolean[] columnEditables = new boolean[] { false, false, false, false, false };

					public boolean isCellEditable(int row, int column) {
						return columnEditables[column];
					}
				});
		medicalInformation.setViewportView(informationList);

		attributeText = new JComboBox();
		attributeText.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		attributeText.addItem("-按哪个属性查找-");
		attributeText.addItem("地址");
		attributeText.addItem("序号");
		attributeText.addItem("内容类型");
		attributeText.setBounds(50, 30, 185, 25);
		getContentPane().add(attributeText);

		inputText = new JTextField();
		inputText.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		inputText.setBounds(271, 30, 208, 24);
		getContentPane().add(inputText);
		inputText.setColumns(10);

		JButton deleteButton = new JButton("删除");
		deleteButton.setIcon(new ImageIcon(CommunityFrame.class.getResource("/com/niit/images/Delete.png")));
		deleteButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				delete(e, userName, type);
			}
		});
		deleteButton.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		deleteButton.setBounds(621, 30, 97, 25);
		getContentPane().add(deleteButton);

		JButton resetButton = new JButton("重置");
		resetButton.setIcon(new ImageIcon(CommunityFrame.class.getResource("/com/niit/images/Reset.png")));
		resetButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				resetButton();
			}
		});
		resetButton.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		resetButton.setBounds(729, 30, 97, 25);
		getContentPane().add(resetButton);

		JButton lookButton = new JButton("查询");
		lookButton.setIcon(new ImageIcon(CommunityFrame.class.getResource("/com/niit/images/Look1.png")));
		lookButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				look(e, userName, type);
			}
		});
		lookButton.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lookButton.setBounds(514, 30, 97, 25);
		getContentPane().add(lookButton);

		JLabel shareId = new JLabel("序号");
		shareId.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		shareId.setBounds(32, 391, 58, 15);
		getContentPane().add(shareId);

		shareIdText = new JTextField();
		shareIdText.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		shareIdText.setEditable(false);
		shareIdText.setBounds(109, 389, 85, 24);
		getContentPane().add(shareIdText);
		shareIdText.setColumns(10);

		JLabel shareAddress = new JLabel("分享地址");
		shareAddress.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		shareAddress.setBounds(305, 391, 71, 15);
		getContentPane().add(shareAddress);

		JLabel contentType = new JLabel("内容类型");
		contentType.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		contentType.setBounds(579, 391, 71, 15);
		getContentPane().add(contentType);

		contentTypeText = new JTextField();
		contentTypeText.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		contentTypeText.setColumns(10);
		contentTypeText.setBounds(660, 386, 134, 24);
		getContentPane().add(contentTypeText);

		JLabel content = new JLabel("内容描述");
		content.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		content.setBounds(32, 448, 97, 15);
		getContentPane().add(content);

		contentText = new JTextField();
		contentText.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		contentText.setColumns(10);
		contentText.setBounds(116, 443, 153, 24);
		getContentPane().add(contentText);

		JLabel userName_1 = new JLabel("用户名");
		userName_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		userName_1.setBounds(305, 450, 58, 15);
		getContentPane().add(userName_1);

		userNameText = new JTextField();
		userNameText.setEditable(false);
		userNameText.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		userNameText.setColumns(10);
		userNameText.setBounds(385, 446, 158, 24);
		getContentPane().add(userNameText);

		JButton modifyButton = new JButton("修改");
		modifyButton.setIcon(new ImageIcon(CommunityFrame.class.getResource("/com/niit/images/Modify.png")));
		modifyButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				modify(e, userName, type);
			}
		});
		modifyButton.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		modifyButton.setBounds(514, 508, 97, 25);
		getContentPane().add(modifyButton);

		JButton addButton = new JButton("增加");
		addButton.setIcon(new ImageIcon(CommunityFrame.class.getResource("/com/niit/images/Addition.png")));
		addButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				add(e, userName, type);
			}
		});
		addButton.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		addButton.setBounds(621, 508, 97, 25);
		getContentPane().add(addButton);

		JButton resetButton_1 = new JButton("重置");
		resetButton_1.setIcon(new ImageIcon(CommunityFrame.class.getResource("/com/niit/images/Reset.png")));
		resetButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				resetButton1(e);
			}
		});
		resetButton_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		resetButton_1.setBounds(729, 508, 97, 25);
		getContentPane().add(resetButton_1);

		JPanel subzone_1 = new JPanel();
		subzone_1.setBorder(
				new TitledBorder(null, "\u663E\u793A\u4FE1\u606F", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		subzone_1.setBounds(10, 85, 868, 260);
		getContentPane().add(subzone_1);

		shareAddressText = new JTextField();
		shareAddressText.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		shareAddressText.setColumns(10);
		shareAddressText.setBounds(385, 388, 158, 24);
		getContentPane().add(shareAddressText);

		JPanel subzone_2 = new JPanel();
		subzone_2.setBorder(
				new TitledBorder(null, "\u589E\u52A0\u4FEE\u6539", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		subzone_2.setBounds(10, 355, 868, 193);
		getContentPane().add(subzone_2);

		JButton refreshButton = new JButton("");
		refreshButton.setBackground(new Color(255, 255, 255));
		refreshButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				refresh(e, type);
			}
		});
		refreshButton.setIcon(new ImageIcon(CommunityFrame.class.getResource("/com/niit/images/Refresh.png")));
		refreshButton.setBounds(836, 28, 28, 28);
		getContentPane().add(refreshButton);

		JPanel subzone = new JPanel();
		subzone.setBorder(
				new TitledBorder(null, "\u5220\u9664\u67E5\u770B", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		subzone.setBounds(10, 10, 868, 64);
		getContentPane().add(subzone);
		this.dtm = (DefaultTableModel) informationList.getModel();
		queryAllCommunity(type);
	}

	protected void refresh(ActionEvent e, String type) {
		dtm.setRowCount(0);
		LookCommunityService lookCommunityService = new LookCommunityService();
		String input = "";
		List<CommunityPojo> lookCommunity = lookCommunityService.contentTypeLook(input, type);
		for (CommunityPojo look : lookCommunity) {
			String shareId = String.valueOf(look.getShareId());
			Vector v = new Vector();
			v.add(shareId);
			v.add(look.getShareAddress());
			v.add(look.getContentType());
			v.add(look.getContent());
			v.add(look.getUserName());
			dtm.addRow(v);
		}

	}

	/**
	 * 增加
	 * 
	 * @param e
	 * @param userId
	 * @param type
	 */
	protected void add(ActionEvent e, String userName, String type) {
		String shareAddress = this.shareAddressText.getText();
		String contentType = this.contentTypeText.getText();
		String description = this.contentText.getText();
		AddCommunityService addCommunityService = new AddCommunityService();
		addCommunityService.addCommunity(shareAddress, contentType, contentType, userName, type);
		queryAllCommunity(type);
	}

	/**
	 * 删除
	 * 
	 * @param e
	 * @param userId
	 * @param type
	 */
	protected void delete(ActionEvent e, String userName, String type) {
		String attribute = attributeText.getSelectedItem().toString();
		String input = this.inputText.getText();
		if (attribute.equals("-按哪个属性删除-")) {
			JOptionPane.showConfirmDialog(this, "重新选择");
			return;
		}
		if (StrUtil.isEmpty(input)) {
			JOptionPane.showConfirmDialog(this, "请输入");
			return;
		}
		DeleteCommunityService deleteService = new DeleteCommunityService();
		if (attribute.equals("地址")) {
			deleteService.shareAddressDelete(input, userName, type);
		}
		if (attribute.equals("内容类型")) {
			deleteService.contentTypeDelete(input, userName, type);

		}
		if (attribute.equals("序号")) {
			Integer shareId = Integer.parseInt(input);
			deleteService.shareIdDelete(shareId, userName, type);
		}
		queryAllCommunity(type);
	}

	/**
	 * 修改
	 * 
	 * @param e
	 */
	protected void modify(ActionEvent e, String userName, String type) {
		String share = this.shareIdText.getText();
		int shareId = Integer.parseInt(share);
		String shareAddress = this.shareAddressText.getText();
		String contentType = this.contentTypeText.getText();
		String content = this.contentText.getText();
		ModifyCommunityService modifyService = new ModifyCommunityService();
		modifyService.modify(shareId, shareAddress, contentType, content, userName, type);
		queryAllCommunity(type);
	}

	/**
	 * 查看
	 * 
	 * @param e
	 * @param userId
	 * @param type
	 */

	public void queryAllCommunity(String type) {
		dtm.setRowCount(0);
		LookCommunityService lookCommunityService = new LookCommunityService();
		String input = "";
		List<CommunityPojo> lookCommunity = lookCommunityService.contentTypeLook(input, type);
		for (CommunityPojo look : lookCommunity) {
			String shareId = String.valueOf(look.getShareId());
			Vector v = new Vector();
			v.add(shareId);
			v.add(look.getShareAddress());
			v.add(look.getContentType());
			v.add(look.getContent());
			v.add(look.getUserName());
			dtm.addRow(v);
		}
	}

	protected void look(ActionEvent e, String userName, String type) {
		String attribute = attributeText.getSelectedItem().toString();
		String input = this.inputText.getText();
		dtm.setRowCount(0);
		LookCommunityService lookCommunityService = new LookCommunityService();
		if (StrUtil.isEmpty(input)) {
			List<CommunityPojo> lookCommunity = lookCommunityService.contentTypeLook(input, type);
			for (CommunityPojo look : lookCommunity) {
				String shareId = String.valueOf(look.getShareId());
				Vector v = new Vector();
				v.add(shareId);
				v.add(look.getShareAddress());
				v.add(look.getContentType());
				v.add(look.getContent());
				v.add(look.getUserName());
				dtm.addRow(v);
			}
		} else {
			if (attribute.equals("-按哪个属性删除-")) {
				JOptionPane.showConfirmDialog(this, "重新选择");
				return;
			}
			if (attribute.equals("地址")) {
				List<CommunityPojo> lookCommunity = lookCommunityService.shareAddressLook(input, type);
				for (CommunityPojo look : lookCommunity) {
					Vector v = new Vector();
					String shareId = String.valueOf(look.getShareId());
					v.add(shareId);
					v.add(look.getShareAddress());
					v.add(look.getContentType());
					v.add(look.getContent());
					v.add(look.getUserName());
					dtm.addRow(v);
				}
			}
			if (attribute.equals("序号")) {
				List<CommunityPojo> lookCommunity2 = lookCommunityService.shareIdLook(input, type);
				for (CommunityPojo look : lookCommunity2) {
					Vector v = new Vector();
					String shareId = String.valueOf(look.getShareId());
					v.add(shareId);
					v.add(look.getShareAddress());
					v.add(look.getContentType());
					v.add(look.getContent());
					v.add(look.getUserName());
					dtm.addRow(v);

				}
			}
			if (attribute.equals("内容类型")) {
				List<CommunityPojo> lookCommunity1 = lookCommunityService.contentTypeLook(input, type);
				for (CommunityPojo look : lookCommunity1) {
					Vector v = new Vector();
					String shareId = String.valueOf(look.getShareId());
					v.add(shareId);
					v.add(look.getShareAddress());
					v.add(look.getContentType());
					v.add(look.getContent());
					v.add(look.getUserName());
					dtm.addRow(v);
				}
			}

		}

	}

	protected void showMousePressed(MouseEvent e) {
		int row = this.informationList.getSelectedRow();
		this.shareIdText.setText((String) informationList.getValueAt(row, 0));
		this.shareAddressText.setText((String) informationList.getValueAt(row, 1));
		this.contentTypeText.setText((String) informationList.getValueAt(row, 2));
		this.contentText.setText((String) informationList.getValueAt(row, 3));
		this.userNameText.setText((String) informationList.getValueAt(row, 4));

	}

	/**
	 * 判断是否为空提示词
	 * 
	 * @return
	 */
	public int judgmentShareId() {
		JOptionPane.showConfirmDialog(this, "请输入序号");
		return 0;

	}

	public int judgmentContentType() {
		JOptionPane.showConfirmDialog(this, "请输入内容类型");
		return 0;

	}

	public int judgmentContent() {
		JOptionPane.showConfirmDialog(this, "请输入内容描述");
		return 0;

	}

	public int judgmentUserName() {
		JOptionPane.showConfirmDialog(this, "请输入用户id");
		return 0;

	}

	public int judgmentShareAddres() {
		JOptionPane.showConfirmDialog(this, "请输入分享地址");
		return 0;

	}

	/**
	 * 操作是否成功的提示词
	 * 
	 * @return
	 */
	public int addFail() {
		JOptionPane.showConfirmDialog(this, "添加失败");
		return 0;

	}

	public int addSuccesss() {
		JOptionPane.showConfirmDialog(this, "添加成功");
		return 0;

	}

	public int deleteFail() {
		JOptionPane.showConfirmDialog(this, "删除失败");
		return 0;

	}

	public int deleteSuccesss() {
		JOptionPane.showConfirmDialog(this, "删除成功");
		return 0;

	}

	public int modifySuccesss() {
		JOptionPane.showConfirmDialog(this, "修改成功");
		return 0;

	}

	public int modifyFail() {
		JOptionPane.showConfirmDialog(this, "修改失败");
		return 0;

	}

	/**
	 * 输入是否为空判断
	 */

	public void judgementShareAddress() {
		JOptionPane.showConfirmDialog(this, "请输入分享地址");
	}

	public void judgementContentType() {
		JOptionPane.showConfirmDialog(this, "请输入内容类型");
	}

	public void judgementContent() {
		JOptionPane.showConfirmDialog(this, "请输入内容描述");
	}

	/**
	 * 重置按钮
	 */
	protected void resetButton() {
		this.attributeText.setSelectedIndex(0);
		this.inputText.setText("");

	}

	protected void resetButton1(ActionEvent e) {
		this.shareIdText.setText("");
		this.shareAddressText.setText("");
		this.contentTypeText.setText("");
		this.contentText.setText("");
		this.userNameText.setText("");

	}

}