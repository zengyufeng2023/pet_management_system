package com.niit.community.service;

import java.sql.SQLException;
import java.util.List;

import com.niit.community.action.CommunityFrame;
import com.niit.community.dao.DeleteCommunityDao;
import com.niit.community.pojo.CommunityPojo;

public class DeleteCommunityService {

	private boolean delete = false;

	/**
	 * 按地址进行删除
	 *
	 * @param shareAddress
	 * @param userId
	 * @param type
	 * @return
	 */
	public List<CommunityPojo> shareAddressDelete(String shareAddress, String userId, String type) {
		DeleteCommunityDao deleteCommunityDao = new DeleteCommunityDao();
		CommunityFrame communityFrame = new CommunityFrame(userId, type);
		if (type.equals("个人")) {
			try {
				delete = deleteCommunityDao.addressDeleteCommunity(new CommunityPojo(shareAddress, null, null, userId));
				if (delete) {
					communityFrame.deleteSuccesss();
				} else {
					communityFrame.deleteFail();
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
		} else {
			try {
				delete = deleteCommunityDao.addressDeleteCommunity1(new CommunityPojo(shareAddress, null, null, null));
				if (delete) {
					communityFrame.deleteSuccesss();
				} else {
					communityFrame.deleteFail();
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
		}

		return null;
	}

	/**
	 * 按内容类型进行删除
	 *
	 * @param contentType
	 * @param userId
	 * @param type
	 * @return
	 */
	public List<CommunityPojo> contentTypeDelete(String contentType, String userId, String type) {
		DeleteCommunityDao deleteCommunityDao = new DeleteCommunityDao();
		CommunityFrame communityFrame = new CommunityFrame(userId, type);
		if (type.equals("个人")) {
			try {
				delete = deleteCommunityDao
						.contentTypeDeleteCommunity(new CommunityPojo(null, contentType, null, userId));
				if (delete) {
					communityFrame.deleteSuccesss();
				} else {
					communityFrame.deleteFail();
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
		} else {
			try {
				delete = deleteCommunityDao
						.contentTypeDeleteCommunity1(new CommunityPojo(null, contentType, null, null));
				if (delete) {
					communityFrame.deleteSuccesss();
				} else {
					communityFrame.deleteFail();
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
		}

		return null;
	}

	/**
	 * 按分享id删除
	 *
	 * @param content
	 * @param userId
	 * @param type
	 * @return
	 */
	public List<CommunityPojo> shareIdDelete(Integer shareId, String userId, String type) {
		DeleteCommunityDao deleteCommunityDao = new DeleteCommunityDao();
		CommunityFrame communityFrame = new CommunityFrame(userId, type);
		if (type.equals("个人")) {
			try {
				delete = deleteCommunityDao
						.shareIdDeleteCommunity(new CommunityPojo(shareId, null, null, null, userId));
				if (delete) {
					communityFrame.deleteSuccesss();
				} else {
					communityFrame.deleteFail();
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}

		} else {
			try {
				delete = deleteCommunityDao.shareIdDeleteCommunity1(new CommunityPojo(shareId, null, null, null, null));
				if (delete) {
					communityFrame.deleteSuccesss();
				} else {
					communityFrame.deleteFail();
				}
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
		}

		return null;
	}

}
