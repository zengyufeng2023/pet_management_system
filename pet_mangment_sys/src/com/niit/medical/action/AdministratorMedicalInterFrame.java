package com.niit.medical.action;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JScrollPane;
import java.awt.BorderLayout;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.niit.common.util.StrUtil;
import com.niit.medical.pojo.MedicalPojo;
import com.niit.medical.service.AddMedicalService;
import com.niit.medical.service.DeleteMedicalService;
import com.niit.medical.service.LookMedicalService;
import com.niit.medical.service.ModifyMedicalService;
import com.niit.petmanagement.action.AddPetInterFrame;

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

public class AdministratorMedicalInterFrame extends JInternalFrame {
	private JTable informationList;
	private JTextField inputText;
	private JTextField medicalIdText;
	private JTextField petIdText;
	private JTextField clinicTimeText;
	private JTextField symptomText;
	private JTextField prescribeText;
	private JTextField defraymentText;
	private JTextField userNameText;
	private JComboBox attributeText;
	private DefaultTableModel dtm = null;

	/**
	 * Create the frame.
	 */
	public AdministratorMedicalInterFrame() {
		setTitle("管理员工作人员操作医疗诊疗");
		setIconifiable(true);
		setClosable(true);
		setBounds(300, 50, 900, 600);
		getContentPane().setLayout(null);

		JScrollPane medicalInformation = new JScrollPane();
		medicalInformation.setBounds(22, 90, 845, 221);
		getContentPane().add(medicalInformation);

		informationList = new JTable();
		informationList.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				showMousePressed(e);
			}
		});
		informationList.setModel(new DefaultTableModel(new Object[][] {},
				new String[] { "\u5E8F\u53F7", "\u5BA0\u7269id", "\u5C31\u8BCA\u65F6\u95F4", "\u75C7\u72B6",
						"\u5904\u65B9", "\u652F\u4ED8\uFF08\u5143\uFF09", "\u7528\u6237id" }) {
			boolean[] columnEditables = new boolean[] { false, false, false, false, false, false, false };

			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		medicalInformation.setViewportView(informationList);

		attributeText = new JComboBox();
		attributeText.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		attributeText.addItem("-按哪个属性查找-");
		attributeText.addItem("宠物id");
		attributeText.addItem("序号");
		attributeText.addItem("就诊时间");
		attributeText.setBounds(40, 30, 185, 25);
		getContentPane().add(attributeText);

		inputText = new JTextField();
		inputText.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		inputText.setBounds(255, 30, 208, 24);
		getContentPane().add(inputText);
		inputText.setColumns(10);

		JButton deleteButton = new JButton("删除");
		deleteButton.setIcon(
				new ImageIcon(AdministratorMedicalInterFrame.class.getResource("/com/niit/images/Delete.png")));
		deleteButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				delete(e);
			}
		});
		deleteButton.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		deleteButton.setBounds(600, 30, 97, 25);
		getContentPane().add(deleteButton);

		JButton resetButton = new JButton("重置");
		resetButton
				.setIcon(new ImageIcon(AdministratorMedicalInterFrame.class.getResource("/com/niit/images/Reset.png")));
		resetButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				resetButton();
			}
		});
		resetButton.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		resetButton.setBounds(710, 30, 97, 25);
		getContentPane().add(resetButton);

		JButton lookButton = new JButton("查询");
		lookButton
				.setIcon(new ImageIcon(AdministratorMedicalInterFrame.class.getResource("/com/niit/images/Look1.png")));
		lookButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				look(e);
			}
		});
		lookButton.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		lookButton.setBounds(490, 30, 97, 25);
		getContentPane().add(lookButton);

		JLabel medicalId = new JLabel("序号");
		medicalId.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		medicalId.setBounds(40, 380, 58, 15);
		getContentPane().add(medicalId);

		medicalIdText = new JTextField();
		medicalIdText.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		medicalIdText.setEditable(false);
		medicalIdText.setBounds(108, 378, 85, 24);
		getContentPane().add(medicalIdText);
		medicalIdText.setColumns(10);

		JLabel petId = new JLabel("宠物id");
		petId.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		petId.setBounds(301, 380, 58, 15);
		getContentPane().add(petId);

		petIdText = new JTextField();
		petIdText.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		petIdText.setColumns(10);
		petIdText.setBounds(369, 378, 85, 24);
		getContentPane().add(petIdText);

		JLabel clinicTime = new JLabel("就诊时间");
		clinicTime.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		clinicTime.setBounds(582, 380, 71, 15);
		getContentPane().add(clinicTime);

		clinicTimeText = new JTextField();
		clinicTimeText.setEditable(false);
		clinicTimeText.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		clinicTimeText.setColumns(10);
		clinicTimeText.setBounds(664, 378, 174, 24);
		getContentPane().add(clinicTimeText);

		JLabel symptom = new JLabel("症状");
		symptom.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		symptom.setBounds(40, 437, 58, 15);
		getContentPane().add(symptom);

		symptomText = new JTextField();
		symptomText.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		symptomText.setColumns(10);
		symptomText.setBounds(108, 435, 153, 24);
		getContentPane().add(symptomText);

		JLabel prescribe = new JLabel("处方");
		prescribe.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		prescribe.setBounds(301, 439, 58, 15);
		getContentPane().add(prescribe);

		prescribeText = new JTextField();
		prescribeText.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		prescribeText.setColumns(10);
		prescribeText.setBounds(369, 437, 158, 24);
		getContentPane().add(prescribeText);

		JLabel defrayment = new JLabel("支付(元)");
		defrayment.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		defrayment.setBounds(582, 439, 58, 15);
		getContentPane().add(defrayment);

		defraymentText = new JTextField();
		defraymentText.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		defraymentText.setColumns(10);
		defraymentText.setBounds(664, 435, 104, 24);
		getContentPane().add(defraymentText);

		JLabel userName = new JLabel("用户名");
		userName.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		userName.setBounds(40, 498, 58, 15);
		getContentPane().add(userName);

		userNameText = new JTextField();
		userNameText.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		userNameText.setColumns(10);
		userNameText.setBounds(108, 496, 85, 24);
		getContentPane().add(userNameText);

		JButton modifyButton = new JButton("修改");
		modifyButton.setIcon(
				new ImageIcon(AdministratorMedicalInterFrame.class.getResource("/com/niit/images/Modify.png")));
		modifyButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				modify(e);
			}
		});
		modifyButton.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		modifyButton.setBounds(514, 514, 97, 25);
		getContentPane().add(modifyButton);

		JButton addButton = new JButton("增加");
		addButton.setIcon(
				new ImageIcon(AdministratorMedicalInterFrame.class.getResource("/com/niit/images/Addition.png")));
		addButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				add(e);
			}
		});
		addButton.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		addButton.setBounds(621, 514, 97, 25);
		getContentPane().add(addButton);

		JButton resetButton_1 = new JButton("重置");
		resetButton_1
				.setIcon(new ImageIcon(AdministratorMedicalInterFrame.class.getResource("/com/niit/images/Reset.png")));
		resetButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				resetButton1(e);
			}
		});
		resetButton_1.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		resetButton_1.setBounds(729, 514, 97, 25);
		getContentPane().add(resetButton_1);

		JPanel subzone_1 = new JPanel();
		subzone_1.setBorder(
				new TitledBorder(null, "\u663E\u793A\u4FE1\u606F", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		subzone_1.setBounds(10, 74, 868, 250);
		getContentPane().add(subzone_1);

		JLabel lblNewLabel = new JLabel("New label");
		subzone_1.add(lblNewLabel);

		JLabel tips = new JLabel("(修改时用于定位)");
		tips.setForeground(new Color(255, 128, 128));
		tips.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		tips.setBounds(460, 380, 127, 19);
		getContentPane().add(tips);

		JPanel subzone_2 = new JPanel();
		subzone_2.setBorder(
				new TitledBorder(null, "\u589E\u52A0\u4FEE\u6539", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		subzone_2.setBounds(10, 334, 868, 227);
		getContentPane().add(subzone_2);

		JButton resetButton_2 = new JButton("");
		resetButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				refresh(e);
			}
		});
		resetButton_2.setIcon(
				new ImageIcon(AdministratorMedicalInterFrame.class.getResource("/com/niit/images/Refresh.png")));
		resetButton_2.setFont(new Font("微软雅黑", Font.PLAIN, 15));
		resetButton_2.setBounds(818, 28, 28, 28);
		getContentPane().add(resetButton_2);

		JPanel subzone = new JPanel();
		subzone.setBorder(
				new TitledBorder(null, "\u5220\u9664\u67E5\u627E", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		subzone.setBounds(10, 10, 868, 60);
		getContentPane().add(subzone);
		this.dtm = (DefaultTableModel) informationList.getModel();
		queryAllMedical();

	}

	/**
	 * 刷新
	 * 
	 * @param e
	 */
	protected void refresh(ActionEvent e) {
		dtm.setRowCount(0);
		String input = "";
		LookMedicalService lookMedicalService = new LookMedicalService();
		List<MedicalPojo> lookMedical = lookMedicalService.clinicTimeLook(input);
		for (MedicalPojo look : lookMedical) {
			Vector v = new Vector();
			String MedicalId = String.valueOf(look.getMedicalId());
			v.add(MedicalId);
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
	 * 添加
	 * 
	 * @param e
	 */
	protected void add(ActionEvent e) {
		String petId = this.petIdText.getText();
		String prescribe = this.prescribeText.getText();
		String symptom = this.symptomText.getText();
		String defrayment = this.defraymentText.getText();
		String userName = this.userNameText.getText();
		String format = "YYYY-MM-dd HH:mm:ss";
		String clinicTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern(format));
		AddMedicalService addMedicalService = new AddMedicalService();
		addMedicalService.add(petId, clinicTime, symptom, prescribe, defrayment, userName);
		queryAllMedical();

	}

	/**
	 * 删除
	 * 
	 * @param e
	 */
	protected void delete(ActionEvent e) {
		String attribute = attributeText.getSelectedItem().toString();
		String input = this.inputText.getText();
		if (attribute.equals("-按哪个属性删除-")) {
			JOptionPane.showConfirmDialog(this, "重新选择");
			return;
		}
		DeleteMedicalService deleteService = new DeleteMedicalService();
		if (attribute.equals("宠物id")) {
			deleteService.petIdDelete(input);
		}
		if (attribute.equals("序号")) {
			int medicalId = Integer.parseInt(input);
			deleteService.medicalIdDelete(medicalId);
		}
		if (attribute.equals("就诊时间")) {
			deleteService.clinicTimeDelete(input);
		}
		queryAllMedical();
	}

	/**
	 * 修改
	 * 
	 * @param e
	 */
	protected void modify(ActionEvent e) {
		String petId = this.petIdText.getText();
		String userName = this.userNameText.getText();
		String symptom = this.symptomText.getText();
		String prescribe = this.prescribeText.getText();
		String defrayment = this.defraymentText.getText();
		ModifyMedicalService modifyService = new ModifyMedicalService();
		modifyService.modify(petId, symptom, prescribe, defrayment, userName);
		queryAllMedical();

	}

	/**
	 * 查看
	 * 
	 * @param e
	 */
	public void queryAllMedical() {
		dtm.setRowCount(0);
		String input = "";
		LookMedicalService lookMedicalService = new LookMedicalService();
		List<MedicalPojo> lookMedical = lookMedicalService.clinicTimeLook(input);
		for (MedicalPojo look : lookMedical) {
			Vector v = new Vector();
			String MedicalId = String.valueOf(look.getMedicalId());
			v.add(MedicalId);
			v.add(look.getPetId());
			v.add(look.getClinicTime());
			v.add(look.getSymptom());
			v.add(look.getPrescribe());
			v.add(look.getDefrayment());
			v.add(look.getUserName());
			dtm.addRow(v);
		}

	}

	protected void look(ActionEvent e) {
		String attribute = attributeText.getSelectedItem().toString();
		String input = this.inputText.getText();
		LookMedicalService lookMedicalService = new LookMedicalService();
		dtm.setRowCount(0);
		if (StrUtil.isEmpty(input)) {
			List<MedicalPojo> lookMedical = lookMedicalService.clinicTimeLook(input);
			for (MedicalPojo look : lookMedical) {
				Vector v = new Vector();
				String MedicalId = String.valueOf(look.getMedicalId());
				v.add(MedicalId);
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
				List<MedicalPojo> petIdLook = lookMedicalService.petIdLook(input);
				for (MedicalPojo look : petIdLook) {
					Vector v = new Vector();
					String MedicalId = String.valueOf(look.getMedicalId());
					v.add(MedicalId);
					v.add(look.getPetId());
					v.add(look.getClinicTime());
					v.add(look.getSymptom());
					v.add(look.getPrescribe());
					v.add(look.getDefrayment());
					v.add(look.getUserName());
					dtm.addRow(v);
				}
			}
			if (attribute.equals("序号")) {
				List<MedicalPojo> medicalId = lookMedicalService.medicalIdLook(input);
				for (MedicalPojo look : medicalId) {
					Vector v = new Vector();
					String MedicalId = String.valueOf(look.getMedicalId());
					v.add(MedicalId);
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
				List<MedicalPojo> clinicTimelook = lookMedicalService.clinicTimeLook(input);
				for (MedicalPojo look : clinicTimelook) {
					Vector v = new Vector();
					String MedicalId = String.valueOf(look.getMedicalId());
					v.add(MedicalId);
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

	protected void showMousePressed(MouseEvent e) {
		int row = this.informationList.getSelectedRow();
		this.medicalIdText.setText((String) informationList.getValueAt(row, 0));
		this.petIdText.setText((String) informationList.getValueAt(row, 1));
		this.clinicTimeText.setText((String) informationList.getValueAt(row, 2));
		this.symptomText.setText((String) informationList.getValueAt(row, 3));
		this.prescribeText.setText((String) informationList.getValueAt(row, 4));
		this.defraymentText.setText((String) informationList.getValueAt(row, 5));
		this.userNameText.setText((String) informationList.getValueAt(row, 6));

	}

	/**
	 * 重置按钮
	 */
	protected void resetButton() {
		this.attributeText.setSelectedIndex(0);
		this.inputText.setText("");

	}

	protected void resetButton1(ActionEvent e) {
		this.medicalIdText.setText("");
		this.petIdText.setText("");
		this.clinicTimeText.setText("");
		this.symptomText.setText("");
		this.prescribeText.setText("");
		this.defraymentText.setText("");
		this.userNameText.setText("");

	}

	/**
	 * 判断是否为空提示词
	 * 
	 * @return
	 */
	public int judgmentMedicalId() {
		JOptionPane.showConfirmDialog(this, "请输入序号");
		return 0;

	}

	public int judgmentPetId() {
		JOptionPane.showConfirmDialog(this, "请输入宠物id");
		return 0;
	}

	public int judgmentClinicTime() {
		JOptionPane.showConfirmDialog(this, "请输入就诊时间");
		return 0;

	}

	public int judgmentPrescribe() {
		JOptionPane.showConfirmDialog(this, "请输入处方");
		return 0;

	}

	public int judgmentSymptom() {
		JOptionPane.showConfirmDialog(this, "请输入症状");
		return 0;

	}

	public int judgmentDefrayment() {
		JOptionPane.showConfirmDialog(this, "支付（元）");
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

	public int modifyFail() {
		JOptionPane.showConfirmDialog(this, "修改失败");
		return 0;

	}

	public int modifySuccesss() {
		JOptionPane.showConfirmDialog(this, "修改成功");
		return 0;

	}

	public int judgmentUserId() {
		JOptionPane.showConfirmDialog(this, "请输入用户id");
		return 0;

	}

	public int petIdExist() {
		JOptionPane.showConfirmDialog(this, "改宠物不在系统中！请去宠物管理添加该宠物！");
		return 0;

	}

	public int userNameExist() {
		JOptionPane.showConfirmDialog(this, "改用户不在系统中！请去注册！");
		return 0;

	}
}