package com.niit.community.service;

import java.sql.SQLException;
import java.util.List;

import javax.swing.JOptionPane;

import com.niit.common.util.StrUtil;
import com.niit.community.action.CommunityFrame;
import com.niit.community.dao.AddCommunityDao;
import com.niit.community.pojo.CommunityPojo;

public class AddCommunityService {

	private boolean add = false;

	/**
	 * 添加信息
	 * 
	 * @param shareAddress
	 * @param contentType
	 * @param content
	 * @param userId
	 * @param type
	 * @return
	 */
	public List<CommunityPojo> addCommunity(String shareAddress, String contentType, String content, String userName,
			String type) {
		CommunityFrame communityFrame = new CommunityFrame(userName, type);
		if (StrUtil.isEmpty(shareAddress)) {
			communityFrame.judgementShareAddress();
			return null;
		}
		if (StrUtil.isEmpty(contentType)) {
			communityFrame.judgementContentType();
			return null;
		}
		if (StrUtil.isEmpty(content)) {
			communityFrame.judgementContent();
			return null;
		}
		try {
			AddCommunityDao addCommunityDao = new AddCommunityDao();
			add = addCommunityDao.addCommunity(new CommunityPojo(shareAddress, contentType, content, userName));
			AddCommunityService addJudgment = new AddCommunityService();
			if (add) {
				communityFrame.addSuccesss();
			} else {
				communityFrame.addFail();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);

		}
		return null;
	}

}
