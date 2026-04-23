package com.niit.medical.action;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Vector;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import com.niit.common.util.StrUtil;
import com.niit.medical.pojo.MedicalPojo;
import com.niit.medical.service.LookMedicalService;

public class IndividualMedicalInterFrame extends JInternalFrame {
	private JPanel contentPane;
	private JTextField inputText;
	private JTable medicalTable;
	private JComboBox attributeText;
	private DefaultTableModel dtm = null;

	/**
	 * Create the frame.
	 */
	public IndividualMedicalInterFrame(String userName, String type) {
		setClosable(true);
		setIconifiable(true);

		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setTitle("个人查找医疗信息");
		setBounds(300, 50, 900, 500);

		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel subtitle = new JLabel("现在可以对医疗信息进行查找啦");
		subtitle.setIcon(new ImageIcon(IndividualMedicalInterFrame.class.getResource("/com/niit/images/Smile.png")));

		subtitle.setFont(new Font("微软雅黑", Font.PLAIN, 20));
		subtitle.setBounds(288, 21, 322, 28);
		contentPane.add(subtitle);

		attributeText = new JComboBox();
		attributeText.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		attributeText.addItem("-按哪个属性查找-");
		attributeText.addItem("宠物id");
		attributeText.addItem("症状");
		attributeText.addItem("就诊时间");
		attributeText.setBounds(89, 85, 174, 25);
		contentPane.add(attributeText);

		inputText = new JTextField();
		inputText.setBounds(333, 88, 186, 24);
		contentPane.add(inputText);
		inputText.setColumns(10);

		JButton comfirmButton = new JButton("查询");
		comfirmButton
				.setIcon(new ImageIcon(IndividualMedicalInterFrame.class.getResource("/com/niit/images/Look1.png")));
		comfirmButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				look(e, userName, type);
			}
		});
		comfirmButton.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		comfirmButton.setBounds(553, 88, 97, 25);
		contentPane.add(comfirmButton);

		JButton resetButton = new JButton("重置");
		resetButton.setIcon(new ImageIcon(IndividualMedicalInterFrame.class.getResource("/com/niit/images/Reset.png")));
		resetButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				resetButton();
			}
		});
		resetButton.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		resetButton.setBounds(670, 88, 97, 25);
		contentPane.add(resetButton);

		JScrollPane medicalInformation = new JScrollPane();
		medicalInformation.setBounds(874, 551, 2, 2);
		contentPane.add(medicalInformation);

		JScrollPane medicalListTable = new JScrollPane();
		medicalListTable.setBounds(10, 169, 866, 268);
		contentPane.add(medicalListTable);

		medicalTable = new JTable();
		medicalTable.setModel(new DefaultTableModel(new Object[][] {},
				new String[] { "\u5E8F\u53F7", "\u5BA0\u7269id", "\u5C31\u8BCA\u65F6\u95F4", "\u75C7\u72B6",
						"\u5904\u65B9", "\u652F\u4ED8\uFF08\u5143\uFF09", "\u7528\u6237id" }) {
			boolean[] columnEditables = new boolean[] { false, false, false, false, false, false, false };

			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		medicalListTable.setViewportView(medicalTable);

		JButton refreshButton = new JButton("");
		refreshButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				refresh(e, userName, type);
			}
		});
		refreshButton
				.setIcon(new ImageIcon(IndividualMedicalInterFrame.class.getResource("/com/niit/images/Refresh.png")));
		refreshButton.setBounds(790, 88, 28, 28);
		contentPane.add(refreshButton);
		this.dtm = (DefaultTableModel) medicalTable.getModel();
		queryAllMedical(userName, type);
	}

	protected void refresh(ActionEvent e, String userName, String type) {
		dtm.setRowCount(0);
		String input = "";
		LookMedicalService lookMedicalService = new LookMedicalService();
		List<MedicalPojo> lookMedical1 = lookMedicalService.clinicTimeLook1(input, userName, type);
		for (MedicalPojo look : lookMedical1) {
			Vector v = new Vector();
			v.add(look.getMedicalId());
			v.add(look.getPetId());
			v.add(look.getClinicTime());
			v.add(look.getSymptom());
			v.add(look.getPrescribe());
			v.add(look.getDefrayment());
			v.add(look.getUserName());
			dtm.addRow(v);
		}

	}

	/**
	 * 点击确认按钮触发的事件
	 * 
	 * @param e
	 * @param userId
	 * @param type
	 */

	public void queryAllMedical(String userName, String type) {
		dtm.setRowCount(0);
		String input = "";
		LookMedicalService lookMedicalService = new LookMedicalService();
		List<MedicalPojo> lookMedical1 = lookMedicalService.clinicTimeLook1(input, userName, type);
		for (MedicalPojo look : lookMedical1) {
			Vector v = new Vector();
			v.add(look.getMedicalId());
			v.add(look.getPetId());
			v.add(look.getClinicTime());
			v.add(look.getSymptom());
			v.add(look.getPrescribe());
			v.add(look.getDefrayment());
			v.add(look.getUserName());
			dtm.addRow(v);
		}
	}

	protected void look(ActionEvent e, String userName, String type) {
		String attribute = attributeText.getSelectedItem().toString();
		String input = this.inputText.getText();
		dtm.setRowCount(0);
		LookMedicalService lookMedicalService = new LookMedicalService();
		if (StrUtil.isEmpty(input)) {
			List<MedicalPojo> lookMedical1 = lookMedicalService.clinicTimeLook1(input, userName, type);
			for (MedicalPojo look : lookMedical1) {
				Vector v = new Vector();
				v.add(look.getMedicalId());
				v.add(look.getPetId());
				v.add(look.getClinicTime());
				v.add(look.getSymptom());
				v.add(look.getPrescribe());
				v.add(look.getDefrayment());
				v.add(look.getUserName());
				dtm.addRow(v);
			}

		} else {
			if (attribute.equals("-按哪个属性删除-")) {
				JOptionPane.showConfirmDialog(this, "重新选择");
				return;
			}
			if (attribute.equals("宠物id")) {
				List<MedicalPojo> petIdLook1 = lookMedicalService.petIdLook1(input, userName, type);
				for (MedicalPojo look : petIdLook1) {
					Vector v = new Vector();
					v.add(look.getMedicalId());
					v.add(look.getPetId());
					v.add(look.getClinicTime());
					v.add(look.getSymptom());
					v.add(look.getPrescribe());
					v.add(look.getDefrayment());
					v.add(look.getUserName());
					dtm.addRow(v);
				}
			}
			if (attribute.equals("症状")) {
				List<MedicalPojo> symptomLook1 = lookMedicalService.symptomLook1(input, userName, type);
				for (MedicalPojo look : symptomLook1) {
					Vector v = new Vector();
					v.add(look.getMedicalId());
					v.add(look.getPetId());
					v.add(look.getClinicTime());
					v.add(look.getSymptom());
					v.add(look.getPrescribe());
					v.add(look.getDefrayment());
					v.add(look.getUserName());
					dtm.addRow(v);
				}

			}
			if (attribute.equals("就诊时间")) {
				List<MedicalPojo> clinicTimelook1 = lookMedicalService.clinicTimeLook1(input, userName, type);
				for (MedicalPojo look : clinicTimelook1) {
					Vector v = new Vector();
					v.add(look.getMedicalId());
					v.add(look.getPetId());
					v.add(look.getClinicTime());
					v.add(look.getSymptom());
					v.add(look.getPrescribe());
					v.add(look.getDefrayment());
					v.add(look.getUserName());
					dtm.addRow(v);
				}
			}

		}
	}

	/**
	 * 重置按钮
	 */
	protected void resetButton() {
		this.attributeText.setSelectedIndex(0);
		this.inputText.setText("");

	}

}
