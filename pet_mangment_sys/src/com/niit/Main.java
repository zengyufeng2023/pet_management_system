package com.niit;

import java.awt.EventQueue;

import com.niit.login.action.LoginFrame;

public class Main {
	/**
	 * 请在这里启动项目
	 * 
	 * @param args
	 */
	public static void main(String[] args) {

		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LoginFrame frame = new LoginFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
}
