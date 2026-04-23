package com.niit.community.pojo;

public class CommunityPojo {
    private Integer shareId;
    private String shareAddress;
    private String contentType;
    private String content;
    private String userName;

    public CommunityPojo(Integer shareId, String shareAddress, String contentType, String content, String userName) {
        this.shareId = shareId;
        this.shareAddress = shareAddress;
        this.contentType = contentType;
        this.content = content;
        this.userName = userName;
    }
    public CommunityPojo(String shareAddress, String contentType, String content, String userName) {
        this.shareAddress = shareAddress;
        this.contentType = contentType;
        this.content = content;
        this.userName = userName;
    }

    public Integer getShareId() {
        return shareId;
    }

    public void setShareId(Integer shareId) {
        this.shareId = shareId;
    }

    public String getShareAddress() {
        return shareAddress;
    }

    public void setShareAddress(String shareAddress) {
        this.shareAddress = shareAddress;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

}
