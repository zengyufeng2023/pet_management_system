package com.niit.community.service;

import java.sql.SQLException;
import java.util.List;

import com.niit.common.util.StrUtil;
import com.niit.community.action.CommunityFrame;
import com.niit.community.dao.ModifyCommunityDao;
import com.niit.community.pojo.CommunityPojo;

public class ModifyCommunityService {

	private boolean modify = false;

	/**
	 * 修改社区分享信息
	 * 
	 * @param shareId
	 * @param shareAddress
	 * @param contentType
	 * @param content
	 * @param userName
	 * @param type
	 * @return
	 */
	public List<CommunityPojo> modify(int shareId, String shareAddress, String contentType, String content,
			String userName, String type) {
		CommunityFrame communityFrame = new CommunityFrame(userName, type);
		if (StrUtil.isEmpty(String.valueOf(shareId))) {
			communityFrame.judgmentShareId();
			return null;
		}
		if (StrUtil.isEmpty(shareAddress)) {
			communityFrame.judgementShareAddress();
			return null;
		}

		try {
			ModifyCommunityDao modifyCommunityDao = new ModifyCommunityDao();
			modify = modifyCommunityDao
					.modifyCommunity(new CommunityPojo(shareId, shareAddress, contentType, content, userName));
			if (modify) {
				communityFrame.modifySuccesss();
			} else {

				communityFrame.modifyFail();
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}

		return null;
	}

}
