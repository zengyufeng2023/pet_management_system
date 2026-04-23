package com.niit.community.service;

import java.util.List;

import com.niit.community.dao.LookCommunityDao;
import com.niit.community.pojo.CommunityPojo;
import com.niit.medical.pojo.MedicalPojo;

public class LookCommunityService {

	/**
	 * 使用分享地址进行查找
	 *
	 * @param shareAddress
	 * @param userId
	 * @param type
	 * @return
	 */
	public List<CommunityPojo> shareAddressLook(String shareAddress,  String type) {
		LookCommunityDao lookCommunityDao = new LookCommunityDao();
//          进行匹配
		List<CommunityPojo> look = lookCommunityDao.addressLookCommunity(shareAddress);
		return look;
	}

	/**
	 * 使用内容类型进行查找
	 *
	 * @param contentType
	 * @param userId
	 * @param type
	 * @return
	 */
	public List<CommunityPojo> contentTypeLook(String contentType, String type) {
		LookCommunityDao lookCommunityDao = new LookCommunityDao();
//          进行匹配
		List<CommunityPojo> look = lookCommunityDao.contentTypeLookCommunity(contentType);
//           否添加成功
		return look;
	}

	/**
	 * 使用序号进行查找
	 *
	 * @param content
	 * @param userId
	 * @param type
	 * @return
	 */
	public List<CommunityPojo> shareIdLook(String shareId, String type) {

		LookCommunityDao lookCommunityDao = new LookCommunityDao();
//          进行匹配
		List<CommunityPojo> look = lookCommunityDao.shareIdLookCommunity(shareId);
//           否添加成功
		return look;
	}
}
